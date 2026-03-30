#Soumya_Ecommerce_Order_Engine_Hackathon

## Project Overview

This project is a console-based Java application that simulates a backend engine for an e-commerce platform. It demonstrates how real-world systems manage products, carts, orders, payments, and inventory while handling failures and maintaining consistency.

The application is menu-driven and built using a modular architecture to ensure clarity and scalability.

---

## Features Implemented

- Product management (add, view, prevent duplicate IDs)
- Cart system (add items, remove items, view cart)
- Stock reservation and release mechanism
- Order placement system
- Payment simulation (success and failure handling)
- Transaction rollback on failure
- Order cancellation and return handling
- Coupon and discount support
- Low stock alert system
- Basic concurrency simulation
- Logging system
- Failure mode simulation

---

## Design Approach

The application follows a layered and modular design:

- Models: Represent data structures such as Product, CartItem, and Order
- Services: Contain business logic for product management, cart operations, order processing, and payment handling
- Utils: Provide helper functionalities like logging
- Main: Acts as the entry point and provides the command-line interface

Key principles used:
- Separation of concerns
- Loose coupling between components
- Basic synchronization for handling shared resources
- Simple and maintainable code structure

---

## Assumptions

- Data is stored in memory (no database used)
- Single system simulation through command-line interface
- Payment success or failure is randomly generated
- Concurrency is simulated using threads
- No external frameworks are used

---

## How to Run the Project

1. Clone the repository:
   git clone https://github.com/YOUR-USERNAME/Praveen_Ecommerce_Order_Engine_Hackathon.git

2. Open the project in Eclipse or any Java IDE

3. Compile and run the Main.java file

4. Use the CLI menu to interact with the system

---

## Author

Soumya
