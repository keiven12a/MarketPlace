# MarketPlace – Project Requirements Document

## 1. Project Information

**Project Name:** MarketPlace

**Project Title:** Design and Development of an Android-Based Online Marketplace Application

**Project Type:** University Mobile Application Development Project

**Platform:** Android

**Programming Language:** Kotlin

**User Interface:** Jetpack Compose

**Backend:** Firebase

**Database:** Cloud Firestore

**Version:** 1.0

**Development Phase:** Day 2 – Requirements Analysis and Project Planning

---

## 2. Introduction

MarketPlace is an Android-based online buying and selling application designed to connect buyers and sellers through a single digital platform.

The application allows users to create accounts, publish products, browse available products, search for items, view product information, and contact sellers directly.

A user can participate in both buying and selling activities. The application will also provide basic administrative functionality to help manage inappropriate product listings and reported products.

The project will be developed using Kotlin and Jetpack Compose in Android Studio, with Firebase services for authentication, database management, and product image storage.

## 3. Problem Statement

Many people use informal communication channels, social media platforms, and physical marketplaces to buy and sell products.

These approaches can make it difficult for users to find available products, compare product information, discover sellers, and communicate with potential buyers or sellers.

There is a need for a centralized mobile application that provides an organized platform where users can advertise products, discover available items, and contact one another.

MarketPlace aims to address this problem by providing an Android application that brings basic buying and selling activities together in one platform.

## 4. Main Objective

The main objective of this project is to design and develop an Android-based online marketplace application that allows users to buy and sell products through a simple, accessible, and organized mobile platform.

## 5. Specific Objectives

The specific objectives are:

1. Develop a user registration and login system.
2. Allow users to participate as buyers and sellers.
3. Allow sellers to publish products with descriptions, prices, categories, and images.
4. Allow buyers to browse available products.
5. Provide product searching and category filtering.
6. Display detailed information about products.
7. Allow sellers to update and manage their own product listings.
8. Provide a direct contact option between buyers and sellers.
9. Allow users to manage their profiles.
10. Provide basic administration for reported and inappropriate product listings.

## 6. Project Scope

### 6.1 Included Features

The first version of MarketPlace will include:

- User registration and login.
- User profiles.
- Buyer and seller functionality.
- Product creation and publishing.
- Product image uploading.
- Product editing and deletion by the listing owner.
- Product browsing.
- Product searching.
- Category filtering.
- Product price sorting.
- Product detail pages.
- Direct buyer–seller contact.
- Basic product reporting and administration.

### 6.2 User Role Decisions

MarketPlace will support both buyers and sellers.

A registered user can participate in buying and selling activities. The application will provide the appropriate functionality for each activity.

**Buyer activities:**

- Browse available products.
- Search for products.
- Filter products by category.
- View product details.
- View seller information.
- Contact sellers directly.
- Save favorite products.

**Seller activities:**

- Publish new products.
- Upload product images.
- Add product descriptions and prices.
- Edit their own product listings.
- Delete their own product listings.
- Respond to interested buyers through direct contact.

### 6.3 Buyer–Seller Communication

The first version will use direct seller contact rather than requiring a built-in real-time messaging system.

Buyers will be able to view available seller contact information and use the provided contact option.

Real-time chat and push notifications are not core requirements for the first version.

### 6.4 Basic Administrator Functionality

The administrator will have limited management responsibilities:

- View reported products.
- Review inappropriate product listings.
- Remove inappropriate listings when necessary.

Advanced administration and extensive user-management features are outside the initial project scope.

### 6.5 Excluded or Optional Features

The following features are not essential to the first version:

- Real-time messaging.
- Push notifications.
- Advanced analytics.
- Online payment processing.
- Advanced administration dashboard.

These may be considered future improvements if development time allows.

## 7. Functional Requirements

The application must satisfy the following functional requirements:

| ID   | Requirement                        |
| ---- | ---------------------------------- |
| FR01 | Users can register and log in.     |
| FR02 | Sellers can publish products.      |
| FR03 | Buyers can browse products.        |
| FR04 | Users can search for products.     |
| FR05 | Buyers can view product details.   |
| FR06 | Sellers can update their listings. |
| FR07 | Buyers can contact sellers.        |
| FR08 | Users can manage their profiles.   |

Additional supporting functionality includes product image uploading, product deletion by the listing owner, category filtering, price sorting, and basic product reporting.

## 8. Non-Functional Requirements

The application should satisfy the following quality requirements:

### 8.1 Usability

- The application should have a simple and understandable interface.
- Navigation should be easy for users.
- Forms should provide clear instructions and validation messages.

### 8.2 Performance

- The application should load product information efficiently.
- Searching and browsing should respond within a reasonable time under normal network conditions.
- Product images should be displayed efficiently.

### 8.3 Security

- User authentication should be handled securely.
- Users should only be able to update or delete their own product listings.
- Database access should be protected using appropriate Firebase security rules.
- Private user information should not be exposed unnecessarily.

### 8.4 Reliability

- The application should handle common errors without crashing.
- Network failures should be handled appropriately.
- Saved product and profile information should remain available after restarting the application, subject to network and service availability.

### 8.5 Compatibility

- The application should run on supported Android devices.
- The interface should adapt to different Android screen sizes.

### 8.6 Maintainability

- The source code should be organized into logical packages and components.
- The application should separate user interface, data, and business logic.
- Documentation should be maintained throughout development.

## 9. Main Application Screens

The planned application screens are:

1. Splash Screen
2. Login Screen
3. Registration Screen
4. Home Screen
5. Product Details Screen
6. Add Product Screen
7. Edit Product Screen
8. Search and Filter Screen
9. Favorites Screen
10. User Profile Screen
11. Contact Seller Screen
12. Basic Admin Management Screen

The final screen design and navigation will be developed during the UI/UX design phase.

## 10. Technology Stack

| Technology              | Purpose                          |
| ----------------------- | -------------------------------- |
| Kotlin                  | Application programming language |
| Android Studio          | Development environment          |
| Jetpack Compose         | User interface development       |
| Firebase Authentication | User registration and login      |
| Cloud Firestore         | Database management              |
| Firebase Storage        | Product image storage            |
| Git                     | Version control                  |
| GitHub                  | Source code hosting              |
| Figma                   | UI/UX design                     |

## 11. Project Constraints

- The project will be developed within the planned four-week schedule.
- The application will initially target the Android platform.
- Firebase will be used as the backend service.
- Advanced features will be limited to protect the development schedule.
- Real-time chat and online payments are not required for the first version.

## 12. Expected Outcome

At the end of the project, MarketPlace should provide a working Android application that allows users to register, browse products, publish product listings, search for items, view product details, contact sellers directly, and manage their profiles.

The application should also provide basic administrative functionality for reviewing and managing reported product listings.

## 13. Day 2 Deliverables

The requirements and planning phase will produce:

- [ ] Project problem statement.
- [ ] Main and specific objectives.
- [ ] User role definitions.
- [ ] Initial project scope.
- [ ] Functional requirements.
- [ ] Non-functional requirements.
- [ ] Initial application screen list.
- [ ] Use-case diagram.
- [ ] Initial database design.

---

**Document:** MarketPlace Project Requirements

**Version:** 1.0

**Status:** Initial Requirements Draft – Day 2
