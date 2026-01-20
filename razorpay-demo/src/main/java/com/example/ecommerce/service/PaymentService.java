package com.example.ecommerce.service;

import com.example.ecommerce.model.Order;
import com.example.ecommerce.model.Payment;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.PaymentRepository;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PaymentService {

    private static final String KEY_ID = "rzp_test_S66UKhzTakfaUa";
    private static final String KEY_SECRET = "4IuV9z63yqBMgFl0vOXz8G7z";

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    public Payment createPayment(String orderId, double amount) throws RazorpayException {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Order not found"));

        if (!"CREATED".equals(order.getStatus())) {
            throw new RuntimeException("Order is not in CREATED state");
        }

        RazorpayClient razorpay = new RazorpayClient(KEY_ID, KEY_SECRET);
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", (int) (order.getTotalAmount() * 100));
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "txn_" + orderId);

        com.razorpay.Order razorpayOrder = razorpay.orders.create(orderRequest);
        String rzpOrderId = razorpayOrder.get("id");

        Payment payment = new Payment(orderId, order.getTotalAmount(), "PENDING", rzpOrderId, Instant.now());
        return paymentRepository.save(payment);
    }

    public void processWebhook(String payload, String signature) throws RazorpayException {
        if (!Utils.verifyWebhookSignature(payload, signature, KEY_SECRET)) {
            throw new RuntimeException("Invalid signature");
        }

        JSONObject json = new JSONObject(payload);
        String event = json.getString("event");

        if ("payment.captured".equals(event)) {
            JSONObject paymentEntity = json.getJSONObject("payload").getJSONObject("payment").getJSONObject("entity");
            String rzpOrderId = paymentEntity.getString("order_id");

            Payment payment = paymentRepository.findByPaymentId(rzpOrderId);
            if (payment != null) {
                payment.setStatus("SUCCESS");
                paymentRepository.save(payment);

                Order order = orderRepository.findById(payment.getOrderId()).orElse(null);
                if (order != null) {
                    order.setStatus("PAID");
                    orderRepository.save(order);
                }
            }
        }
    }
}
