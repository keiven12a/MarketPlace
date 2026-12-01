# MarketPlace – Online Buying and Selling Application

## Complete 28-Day Development Roadmap

**Project Title:** Design and Development of an Android-Based Online Marketplace Application  
**Project Name:** MarketPlace  
**Project Duration:** 4 Weeks (28 Days)  
**Project Type:** University Mobile Application Development Project  
**Platform:** Android  
**Programming Language:** Kotlin

---

# 1. Project Overview

MarketPlace is an Android-based online buying and selling application that allows users to advertise products, browse available products, search for items, and communicate with sellers.

The application will provide two primary user roles:

- **Buyer:** Browses products, searches for items, views product details, saves favorites, and contacts sellers.
- **Seller:** Creates product listings, uploads product images, manages listings, and responds to buyers.

An administrator may also manage users and reported product listings as an additional feature.

## 1.1 Main Project Objective

The main objective is to design and develop a complete Android marketplace application that provides a convenient digital platform where buyers and sellers can interact.

## 1.2 Technology Stack

| Technology | Purpose |
|---|---|
| Kotlin | Programming language |
| Android Studio | Development environment |
| Jetpack Compose | User interface development |
| Firebase Authentication | User registration and login |
| Cloud Firestore | Cloud database |
| Firebase Storage | Product image storage |
| Git | Version control |
| GitHub | Source code hosting |
| Figma | UI/UX design |

## 1.3 Main Application Features

### User Authentication
- User registration.
- User login and logout.
- Forgot password.
- User profile management.
- Buyer and seller roles.

### Product Management
- Add new products.
- Upload product images.
- Enter product names and descriptions.
- Set prices and categories.
- Edit existing products.
- Delete own products.

### Product Browsing and Searching
- Display available products.
- Search by product name.
- Filter products by category.
- Sort products by price.
- View product details.

### Buyer and Seller Communication
- View seller information.
- Contact sellers.
- Basic messaging if time allows.
- Save favorite products.

### Additional Features
- Product reporting.
- Basic administrator management.
- Notifications if feasible.

---

# 2. Complete 28-Day Development Roadmap

# WEEK 1 – PLANNING, PROJECT SETUP AND UI DESIGN

## Day 1 – Project Creation and Initial Home Screen

**Status: COMPLETED**

### Objectives
- Create the Android Studio project.
- Configure the development environment.
- Initialize Git and GitHub.
- Build the initial MarketPlace home screen.

### Completed Tasks
- Created the MarketPlace Android Studio project.
- Configured Kotlin and Jetpack Compose.
- Configured Gradle and project dependencies.
- Created the GitHub repository.
- Initialized Git and connected the remote repository.
- Created the project README documentation.
- Implemented the initial MarketPlace home screen.
- Added sample product data.
- Implemented product search.
- Implemented category filtering.
- Added product cards and scrolling.
- Tested the application using the Pixel 8 API 34 emulator.
- Committed and pushed the project files to GitHub.

### Expected Results
- Android Studio project runs successfully.
- MarketPlace home screen displays correctly.
- Search and category filtering work.
- GitHub repository contains the initial project.

### Deliverables
- Android Studio project.
- Initial MarketPlace home screen.
- GitHub repository.
- README.md.
- Initial Git commits.

---

## Day 2 – Requirements Analysis and Project Planning

### Objectives
Define exactly what the MarketPlace application must accomplish.

### Tasks
1. Identify the problem the application solves.
2. Define the primary users: buyers and sellers.
3. Identify the administrator's responsibilities.
4. Define functional requirements.
5. Define non-functional requirements.
6. Identify all required application screens.
7. Prepare the project use-case diagram.
8. Review the complete 28-day development plan.

### Functional Requirements

| ID | Requirement |
|---|---|
| FR01 | Users can register and log in. |
| FR02 | Sellers can publish products. |
| FR03 | Buyers can browse products. |
| FR04 | Users can search for products. |
| FR05 | Buyers can view product details. |
| FR06 | Sellers can update their listings. |
| FR07 | Buyers can contact sellers. |
| FR08 | Users can manage their profiles. |

### Expected Results
A clear understanding of the application requirements and development scope.

### Deliverables
- Requirements document.
- Use-case diagram.
- Application screen list.

---

## Day 3 – UI/UX Design and Application Structure

### Objectives
Plan the application interface and organize the project architecture.

### Tasks
1. Review the current MarketPlace home screen.
2. Establish the application color scheme and typography.
3. Design the login screen.
4. Design the registration screen.
5. Design the product details screen.
6. Design the Add Product screen.
7. Design the user profile screen.
8. Plan the navigation structure.
9. Plan the project folder structure.

### Screens to Design
- Splash screen.
- Login screen.
- Registration screen.
- Home screen.
- Product details screen.
- Add Product screen.
- Favorites screen.
- User profile screen.

### Expected Results
A consistent UI/UX design for the application.

### Deliverables
- UI prototypes.
- Screen designs.
- Navigation plan.
- Project architecture plan.

---

## Day 4 – Firebase Project Creation and Configuration

### Objectives
Prepare Firebase services for the application.

### Tasks
1. Create a Firebase project.
2. Register the Android application in Firebase.
3. Connect Firebase with Android Studio.
4. Configure the Google Services plugin.
5. Add the required Firebase dependencies.
6. Enable Firebase Authentication.
7. Create a Cloud Firestore database.
8. Configure Firebase Storage.
9. Verify the Firebase connection.

### Expected Results
The Android application is connected to Firebase successfully.

### Deliverables
- Firebase project.
- Firebase Android configuration.
- Authentication service.
- Firestore database.
- Storage configuration.

---

## Day 5 – Project Architecture and Navigation Foundation

### Objectives
Prepare the application architecture for future features.

### Tasks
1. Organize the project packages.
2. Create the data package.
3. Create the model package.
4. Create the repository package.
5. Create the remote data package.
6. Create the UI screens package.
7. Create the UI components package.
8. Create the navigation package.
9. Create the ViewModel package.
10. Prepare reusable UI components.

### Recommended Project Structure

```text
MarketPlace/
│
├── data/
│   ├── model/
│   │   ├── User.kt
│   │   └── Product.kt
│   ├── repository/
│   └── remote/
│
├── ui/
│   ├── screens/
│   ├── components/
│   └── theme/
│
├── navigation/
│
├── viewmodel/
│
├── utils/
│
└── MainActivity.kt
```

### Expected Results
A clean and organized application architecture.

### Deliverables
- Project package structure.
- Initial navigation foundation.
- Reusable UI components.

---

# WEEK 2 – USER AUTHENTICATION AND PRODUCT MANAGEMENT

## Day 6 – Registration Screen Development

### Objectives
Create the user registration interface.

### Tasks
1. Create RegisterScreen.kt.
2. Add name input.
3. Add email input.
4. Add password input.
5. Add password confirmation.
6. Add registration button.
7. Implement basic input validation.
8. Add navigation between login and registration screens.

### Expected Results
Users can enter their registration information through the application.

### Deliverables
- Registration screen.
- Input validation.
- Registration navigation.

---

## Day 7 – Firebase Authentication and Login

### Objectives
Implement user registration and login using Firebase Authentication.

### Tasks
1. Connect the registration screen to Firebase Authentication.
2. Implement email and password registration.
3. Implement user login.
4. Handle authentication errors.
5. Implement logout.
6. Display appropriate success and error messages.
7. Test registration and login.

### Expected Results
- New users can create accounts.
- Registered users can log in.
- Users can log out.
- Invalid credentials are handled correctly.

### Deliverables
- Firebase registration.
- Firebase login.
- Logout functionality.

---

## Day 8 – User Profiles and Role-Based Navigation

### Objectives
Create user profiles and distinguish buyers from sellers.

### Tasks
1. Create the User data model.
2. Save user profile information in Firestore.
3. Add user name and email.
4. Add phone number.
5. Add buyer and seller roles.
6. Implement role-based navigation.
7. Protect authenticated screens.
8. Implement forgot-password functionality.

### Expected Results
Users can access the appropriate application screens according to their roles.

### Deliverables
- User model.
- User profile data.
- Buyer and seller roles.
- Role-based navigation.

---

## Day 9 – Product Data Model and Firestore Design

### Objectives
Design the product database structure.

### Tasks
1. Create Product.kt.
2. Define product ID.
3. Define product name.
4. Define product description.
5. Define product price.
6. Define product category.
7. Define seller ID.
8. Define product image URLs.
9. Define product availability status.
10. Design the Firestore products collection.

### Example Product Information

| Field | Example |
|---|---|
| Product ID | PROD001 |
| Product name | Samsung Phone |
| Category | Electronics |
| Price | 15,000 ETB |
| Description | Used smartphone |
| Seller ID | USER001 |
| Image URL | Firebase image URL |
| Status | Available |

### Expected Results
A well-defined product model and database structure.

### Deliverables
- Product.kt.
- Firestore product collection design.

---

## Day 10 – Add Product Screen Development

### Objectives
Allow sellers to enter new product information.

### Tasks
1. Create AddProductScreen.kt.
2. Add product name input.
3. Add product description input.
4. Add price input.
5. Add category selection.
6. Add product image selection interface.
7. Add form validation.
8. Add a Publish Product button.

### Expected Results
Sellers can complete the product information form.

### Deliverables
- Add Product screen.
- Product input fields.
- Form validation.

---

## Day 11 – Product Image Upload

### Objectives
Implement product image selection and Firebase Storage integration.

### Tasks
1. Implement image selection using the Android photo picker.
2. Display the selected image.
3. Configure Firebase Storage access.
4. Upload the selected image.
5. Retrieve the uploaded image URL.
6. Handle upload errors.
7. Test image uploading.

### Expected Results
Sellers can select and upload product images.

### Deliverables
- Image selection.
- Firebase Storage integration.
- Image URL retrieval.

---

## Day 12 – Save, Edit and Delete Products

### Objectives
Complete the seller's product management functionality.

### Tasks
1. Save product information in Firestore.
2. Connect product data to Firebase Storage image URLs.
3. Display the seller's uploaded products.
4. Implement edit product functionality.
5. Implement delete product functionality.
6. Validate product ownership.
7. Test product management.

### Expected Results
Sellers can publish, view, edit, and delete their own product listings.

### Deliverables
- Product creation.
- Firestore integration.
- Product editing.
- Product deletion.

---

# WEEK 3 – BUYER FUNCTIONALITY AND COMMUNICATION

## Day 13 – Display Products from Firestore

### Objectives
Replace sample product data with real database data.

### Tasks
1. Retrieve available products from Firestore.
2. Connect product data to the home screen.
3. Display product names.
4. Display product descriptions.
5. Display prices.
6. Display product images.
7. Handle loading states.
8. Handle empty product lists.
9. Handle database errors.

### Expected Results
The home screen displays products stored in Firestore.

### Deliverables
- Firestore product retrieval.
- Dynamic product listing.

---

## Day 14 – Product Details Screen

### Objectives
Allow buyers to explore individual products.

### Tasks
1. Create ProductDetailsScreen.kt.
2. Display the product image.
3. Display the product name.
4. Display the product description.
5. Display the product price.
6. Display the category.
7. Display seller information.
8. Implement navigation from product cards to product details.

### Expected Results
Buyers can open a product and view its complete information.

### Deliverables
- Product details screen.
- Product navigation.
- Seller information display.

---

## Day 15 – Product Search Functionality

### Objectives
Improve product discovery through search.

### Tasks
1. Implement product search.
2. Search by product name.
3. Update displayed results.
4. Handle empty search results.
5. Implement clear-search functionality.
6. Test search with different product names.

### Expected Results
Buyers can quickly find products by entering search terms.

### Deliverables
- Working product search.
- Search result handling.

---

## Day 16 – Category Filtering and Price Sorting

### Objectives
Improve product browsing and organization.

### Tasks
1. Implement category filtering.
2. Display available categories.
3. Filter electronics.
4. Filter fashion products.
5. Filter vehicles.
6. Filter furniture.
7. Filter books.
8. Implement price sorting from low to high.
9. Implement price sorting from high to low.
10. Add an option to display all products.

### Expected Results
Buyers can filter products by category and sort them by price.

### Deliverables
- Category filtering.
- Price sorting.
- Improved product browsing.

---

## Day 17 – Favorites Functionality

### Objectives
Allow buyers to save products they are interested in.

### Tasks
1. Create FavoritesScreen.kt.
2. Add a favorite button to product cards.
3. Save favorite product IDs in Firestore.
4. Retrieve saved favorites.
5. Display favorite products.
6. Allow users to remove favorites.
7. Test favorites functionality.

### Expected Results
Buyers can save and manage their favorite products.

### Deliverables
- Favorites screen.
- Save favorite functionality.
- Remove favorite functionality.

---

## Day 18 – Contact Seller Functionality

### Objectives
Allow buyers to contact sellers.

### Tasks
1. Display seller contact information where appropriate.
2. Add a Contact Seller button.
3. Create a contact seller screen or suitable contact action.
4. Connect the contact action to the seller's information.
5. Handle missing contact information.
6. Test the contact seller functionality.

### Expected Results
Buyers can access an appropriate way to contact sellers.

### Deliverables
- Contact Seller feature.
- Seller contact information display.

---

## Day 19 – User Profile Management

### Objectives
Complete the user profile experience.

### Tasks
1. Create ProfileScreen.kt.
2. Display the user's name.
3. Display email and phone number.
4. Display user role.
5. Allow profile information updates.
6. Display the seller's own listings where appropriate.
7. Add logout functionality.
8. Test profile management.

### Expected Results
Users can view and update their profile information.

### Deliverables
- User profile screen.
- Profile editing.
- Logout integration.

---

## Day 20 – Communication and Additional Features

### Objectives
Improve interaction and application functionality.

### Tasks
1. Create a basic messaging feature if time allows.
2. Implement message storage in Firestore if messaging is included.
3. Add notification support if feasible.
4. Implement product reporting.
5. Create a basic admin management screen.
6. Review buyer and seller workflows.
7. Test additional features.

### Expected Results
The application provides improved communication and basic management functionality.

### Deliverables
- Additional communication functionality.
- Product reporting.
- Basic admin functionality if completed.

**Important:** Real-time messaging, push notifications, and advanced admin features are optional. Prioritize the core marketplace functionality.

---

# WEEK 4 – TESTING, DEBUGGING AND FINAL SUBMISSION

## Day 21 – Authentication and User Testing

### Objectives
Test the complete authentication system.

### Tasks
1. Test user registration.
2. Test login.
3. Test logout.
4. Test forgot password.
5. Test invalid email inputs.
6. Test invalid passwords.
7. Test role-based navigation.
8. Test access to protected screens.
9. Fix authentication errors.

### Expected Results
The authentication system works correctly and securely.

### Deliverables
- Authentication test results.
- Fixed authentication errors.

---

## Day 22 – Product Management Testing

### Objectives
Test seller product management functionality.

### Tasks
1. Test adding products.
2. Test product image uploads.
3. Test saving product information.
4. Test editing products.
5. Test deleting products.
6. Test invalid product information.
7. Test product ownership restrictions.
8. Fix product management errors.

### Expected Results
Sellers can manage their own products correctly.

### Deliverables
- Product management test results.
- Fixed product management errors.

---

## Day 23 – Buyer Functionality Testing

### Objectives
Test the complete buyer experience.

### Tasks
1. Test product browsing.
2. Test product details.
3. Test search.
4. Test category filtering.
5. Test price sorting.
6. Test favorites.
7. Test contact seller functionality.
8. Test profile access.
9. Fix buyer functionality errors.

### Expected Results
Buyers can browse and interact with marketplace products successfully.

### Deliverables
- Buyer functionality test results.
- Fixed buyer functionality errors.

---

## Day 24 – Security, Database and Full Application Testing

### Objectives
Verify application reliability and data security.

### Tasks
1. Test Firestore data retrieval.
2. Test data persistence after restarting the application.
3. Test Firebase Storage uploads.
4. Review Firestore security rules.
5. Review Firebase Storage security rules.
6. Verify users cannot modify other sellers' products.
7. Test application behavior during network failures.
8. Test on an Android emulator.
9. Test on a physical Android phone if available.
10. Fix remaining critical errors.

### Expected Results
The application works reliably and protects user data appropriately.

### Deliverables
- Security review.
- Database testing results.
- Full application test results.

---

## Day 25 – Bug Fixing and UI Improvement

### Objectives
Improve the final application quality.

### Tasks
1. Review all application screens.
2. Fix remaining bugs.
3. Improve screen layouts.
4. Improve spacing and typography.
5. Improve buttons and input fields.
6. Improve product cards.
7. Add loading indicators where necessary.
8. Improve error messages.
9. Review navigation consistency.

### Expected Results
A more consistent, polished, and reliable application.

### Deliverables
- Improved user interface.
- Fixed application bugs.

---

## Day 26 – Release Build and APK Generation

### Objectives
Prepare the application for installation and demonstration.

### Tasks
1. Review the application configuration.
2. Test the release build.
3. Resolve release build errors.
4. Configure application version information.
5. Generate a signed APK or Android App Bundle.
6. Install the APK on a test device.
7. Verify the main application features.
8. Keep signing credentials secure.

### Expected Results
A working release build is available.

### Deliverables
- Signed APK or Android App Bundle.
- Release build verification.

---

## Day 27 – Documentation and Presentation Preparation

### Objectives
Prepare the university project documentation.

### Tasks
1. Review the project README.md.
2. Document the project overview.
3. Document the application features.
4. Document the technology stack.
5. Document the application architecture.
6. Document the database structure.
7. Add application screenshots.
8. Prepare presentation slides.
9. Prepare the application demonstration steps.

### Expected Results
The project is fully documented and ready for presentation.

### Deliverables
- Updated README.md.
- Project documentation.
- Application screenshots.
- Presentation slides.

---

## Day 28 – Final Review and University Demonstration

### Objectives
Complete the project and prepare the final demonstration.

### Tasks
1. Perform a final application test.
2. Verify registration and login.
3. Verify seller product management.
4. Verify buyer product browsing.
5. Verify search and filtering.
6. Verify favorites and seller contact.
7. Verify the release APK.
8. Review the GitHub repository.
9. Confirm all final source code is pushed.
10. Prepare and deliver the university demonstration.

### Expected Results
The MarketPlace application is ready for university submission and demonstration.

### Final Deliverables
- Complete Android application.
- Android source code.
- Firebase configuration.
- Signed APK or Android App Bundle.
- Project README.md.
- Technical documentation.
- Application screenshots.
- Presentation slides.
- Demonstration video if required.

---

# 3. Firebase Database Architecture

The application will use Cloud Firestore with the following conceptual collections:

```text
marketplace
│
├── users
│   └── userId, name, email, phone, role, profileImage
│
├── products
│   └── productId, name, description, price, category,
│       sellerId, imageUrls, status
│
├── favorites
│   └── favoriteId, userId, productId
│
├── messages
│   └── messageId, senderId, receiverId, text, timestamp
│
└── reports
    └── reportId, productId, reporterId, reason, status
```

This is a conceptual structure. Collections and document fields will be created during implementation.

**Security requirements:**

- Users must only be able to update their own profiles.
- Sellers must only be able to modify their own product listings.
- Buyers must not be able to modify other users' products.
- Firestore and Storage security rules must be configured before release.
- Private credentials and service account keys must not be committed to GitHub.

---

# 4. Daily Development and GitHub Workflow

GitHub will be used throughout the entire development process to track project progress.

Every development day must follow this workflow:

1. Review the day's objectives.
2. Identify the files required for implementation.
3. Create or update files one at a time.
4. Explain and understand the code.
5. Build and run the application.
6. Test the completed functionality.
7. Fix errors before closing the day's work.
8. Stage and commit the day's completed work.
9. Verify Git status and commit history.
10. Push the day's commits to GitHub after testing and committing are complete.
11. Record the completed tasks and prepare for the next day.

### Git commands

Check the working-tree status:

```bash
git status
```

Stage a specific file:

```bash
git add path/to/file
```

Commit a completed change:

```bash
git commit -m "Day X: Describe completed task"
```

Push completed daily commits:

```bash
git push
```

Review commit history:

```bash
git log --oneline
```

**GitHub rule:** Do not mark a development day complete until its implementation has been tested, committed, and successfully pushed to GitHub.

Use specific file paths when staging files. Avoid accidentally committing unrelated files.

---

# 5. Final Project Testing Checklist

Before university submission, verify the following:

## Authentication
- [ ] User registration works.
- [ ] Login and logout work.
- [ ] Forgot password works.
- [ ] Invalid inputs are handled.
- [ ] Buyer and seller roles work.

## Product Management
- [ ] Sellers can add products.
- [ ] Product images upload correctly.
- [ ] Product information saves correctly.
- [ ] Sellers can edit their own products.
- [ ] Sellers can delete their own products.

## Buyer Functionality
- [ ] Products display correctly.
- [ ] Product details work.
- [ ] Search works.
- [ ] Category filtering works.
- [ ] Price sorting works.
- [ ] Favorites work.
- [ ] Buyers can contact sellers.

## Database and Security
- [ ] Firestore data is retrieved correctly.
- [ ] Data remains available after restarting the application.
- [ ] Firebase Storage works.
- [ ] Users cannot edit other sellers' products.
- [ ] Firestore security rules are configured.
- [ ] Storage security rules are configured.
- [ ] Network errors are handled appropriately.

## Final Submission
- [ ] Application builds successfully.
- [ ] Release APK is generated.
- [ ] APK is tested on a device.
- [ ] README.md is updated.
- [ ] Documentation is complete.
- [ ] Screenshots are prepared.
- [ ] Presentation slides are ready.
- [ ] GitHub repository is up to date.

---

# 6. Four-Week Development Summary

| Week | Days | Main Activities |
|---|---|---|
| Week 1 | 1–5 | Project setup, requirements, UI/UX, Firebase and architecture |
| Week 2 | 6–12 | Authentication, user roles and product management |
| Week 3 | 13–20 | Product browsing, search, favorites and communication |
| Week 4 | 21–28 | Testing, debugging, release build and university submission |

---

# 7. Project Development Rules

To maintain quality throughout the project, follow these rules:

1. Develop the application incrementally.
2. Work on one feature at a time.
3. Understand the code before moving to the next feature.
4. Keep the project folder structure organized.
5. Test each feature after implementation.
6. Fix errors before starting another major feature.
7. Use Firebase for backend functionality.
8. Use GitHub to maintain the development history.
9. Commit and push completed daily milestones.
10. Prioritize the core marketplace features over optional features.
11. Keep the README.md updated as the project develops.
12. Maintain a working application throughout development.

---

# 8. Final Project Goal

By the end of Day 28, the goal is to deliver a complete, functional Android-based online marketplace application.

The final MarketPlace application should allow users to:

- Register and log in.
- Access buyer or seller functionality.
- Publish products.
- Upload product images.
- Browse available products.
- Search and filter products.
- View product details.
- Save favorite products.
- Contact sellers.
- Manage their profiles.

The project should also have a properly configured Firebase backend, organized Kotlin source code, a clean GitHub repository, technical documentation, and a release APK.

**Development philosophy: Plan → Design → Build → Test → Improve → Commit → Push.**

**Project motto: Build one feature at a time. Test every milestone. Complete the project step by step.**

---

**Project:** MarketPlace – Online Buying and Selling Application  
**Development Duration:** 28 Days  
**Final Goal:** A complete, tested, documented, and demonstrable Android marketplace application.