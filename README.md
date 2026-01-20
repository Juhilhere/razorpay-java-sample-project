# E-Commerce Backend API

A robust RESTful backend service designed for a simple e-commerce platform. This system manages the entire shopping lifecycle, including product inventory, shopping cart management, order processing, and secure payment integration using Razorpay.

To ensure simplicity and ease of testing (student-friendly), this application uses **In-Memory Storage** for data persistence, removing the need for external database setup.

## Technology Stack
- **Language**: Java 17+
- **Framework**: Spring Boot
- **Database**: In-Memory Storage (ConcurrentHashMap)
- **Payment Gateway**: Razorpay
- **Build Tool**: Maven

## Key Features
- **Product Management**: Create, List, and **Search** products.
- **Shopping Cart**: Add items, View user cart, and Clear cart.
- **Order Processing**: Convert cart to order, Validation, stock management.
- **Bonus Features**: 
  - **Order History**: View all past orders for a user.
  - **Order Cancellation**: Cancel unpaid orders and restore stock.
- **Payment Integration**: Razorpay Order creation and Webhook handling.

## API Endpoints

### Products
- `POST /api/products` - Create a new product.
- `GET /api/products` - Retrieve all products.
- `GET /api/products/search?q=query` - Search products by name.

### Cart
- `POST /api/cart/add` - Add item (Params: userId, productId, quantity).
- `GET /api/cart/{userId}` - View user's cart.
- `DELETE /api/cart/{userId}/clear` - Empty the cart.

### Orders
- `POST /api/orders` - Create order from cart (Param: userId).
- `GET /api/orders/{orderId}` - Get order details.
- `GET /api/orders/user/{userId}` - **(Bonus)** Get user order history.
- `POST /api/orders/{orderId}/cancel` - **(Bonus)** Cancel order.

### Payments
- `POST /api/payments/create` - Initiate payment (Params: orderId, amount).
- `POST /api/webhooks/payment` - Handle Razorpay payment status updates.

## Configuration & Setup

### Prerequisites
- Java JDK 17 or higher.
- No database installation required (In-Memory).

### Running the Application
Use the included Maven wrapper to start the server:
```bash
./mvnw.cmd spring-boot:run
```
*Note: Since data is stored in-memory, restarting the server will reset all data. The application comes with a `DataSeeder` that automatically creates dummy products (`Laptop`, `Mouse`, `Keyboard`) on startup for convenience.*

## Testing with Postman
1.  **Get Products**: `GET /api/products`
2.  **Add to Cart**: `POST /api/cart/add`
3.  **Place Order**: `POST /api/orders` (**Copy the ID**)
4.  **Pay**: `POST /api/payments/create`
