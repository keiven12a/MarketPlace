# Online Marketplace App -- Complete Development Roadmap

**4-week development plan**\
**University mobile development project**

Excellent choice! An Online Marketplace App is a practical project that
demonstrates real-world mobile application development skills, including
user authentication, database management, image uploading, searching,
and product management.

I recommend building a marketplace where users can register, advertise
products, browse products posted by others, and contact sellers.

Let's develop it from scratch, step by step.

## 1. Project overview

**Proposed project name:** MarketPlace -- Online Buying and Selling
Application

**Project title:** Design and Development of an Android-Based Online
Marketplace Application.

**Main objective:** Develop a mobile application that allows buyers and
sellers to interact through a single digital marketplace.

### How the application works

There are two primary user roles:

-   **Buyer:** Browses products, searches for items, views product
    details, and contacts sellers.
-   **Seller:** Creates product listings, uploads product images,
    manages listings, and responds to buyers.

An administrator can manage users and reported listings as an additional
feature.

### Recommended technology stack

For a four-week university project, I recommend this stack:

  Technology                Purpose
  ------------------------- -----------------------------
  Kotlin                    Programming language
  Android Studio            Development environment
  Jetpack Compose           User interface
  Firebase Authentication   User registration and login
  Cloud Firestore           Database
  Firebase Storage          Product image storage
  Git & GitHub              Version control
  Figma                     UI/UX design

This approach avoids building and maintaining a separate backend server,
allowing you to concentrate on the Android application.

### Useful official resources

-   Android Studio
-   Kotlin documentation
-   Firebase Android setup
-   Jetpack Compose

## 2. Main application features

Before coding, define exactly what your application should do.

### A. User authentication

**Features**

-   Create an account.
-   Login and logout.
-   Forgot password.
-   User profile.
-   Buyer and seller roles.

### B. Product management

**Features**

-   Add new products.
-   Upload product images.
-   Enter product name and description.
-   Set price and category.
-   Edit and delete own products.

### C. Product browsing and searching

**Features**

-   Display available products.
-   Search by product name.
-   Filter by category.
-   Sort by price.
-   View product details.

### D. Buyer and seller communication

**Features**

-   View seller information.
-   Contact seller.
-   Send and receive messages.
-   Save favorite products.

For the first version, you can use a contact-seller option rather than
building a complex real-time chat system.

### E. Admin management

-   View registered users.
-   View product listings.
-   Remove inappropriate listings.
-   Review reported products.

This can be a simple admin screen or a future extension if time is
limited.

## 3. Step-by-step development phases

Here is the actual development process I recommend following.

### Phase 1 -- Project planning and requirements

**Week 1 -- Days 1--2**

**Goal:** Understand what you are building before writing code.

**Tasks:**

1.  Define the problem your application solves.
2.  Identify buyers, sellers, and administrators.
3.  Define functional requirements.
4.  Define non-functional requirements.
5.  Draw the application use-case diagram.
6.  Plan the database structure.
7.  List all application screens.

**Functional requirements:**

  ID     Requirement
  ------ ------------------------------------
  FR01   Users can register and log in.
  FR02   Sellers can publish products.
  FR03   Buyers can browse products.
  FR04   Users can search products.
  FR05   Buyers can view product details.
  FR06   Sellers can update their listings.
  FR07   Buyers can contact sellers.
  FR08   Users can manage their profiles.

**Deliverables:**

-   Project proposal
-   Requirements document
-   Use-case diagram
-   Initial database design

### Phase 2 -- Environment setup and UI/UX design

**Week 1 -- Days 3--5**

**Goal:** Prepare your development environment and design the screens.

**Tasks:**

1.  Install Android Studio.
2.  Install the required Android SDK.
3.  Create a new Kotlin project.
4.  Select Jetpack Compose.
5.  Configure Firebase.
6.  Create a GitHub repository.
7.  Design the application screens in Figma.

**Screens to design:**

1.  Splash screen
2.  Login and registration
3.  Home screen
4.  Product details
5.  Add product
6.  User profile

**Deliverables:**

-   Android Studio project
-   Firebase project
-   GitHub repository
-   UI prototypes

### Phase 3 -- User authentication

**Week 2 -- Days 6--8**

**Goal:** Implement the registration and login system.

**Tasks:**

1.  Connect Firebase Authentication.
2.  Create registration screen.
3.  Implement email and password registration.
4.  Implement login.
5.  Implement logout.
6.  Add input validation.
7.  Store user profile information.
8.  Implement role-based navigation.

**Expected result:**

-   New users can create accounts.
-   Registered users can log in.
-   Users can access the appropriate application screens.
-   Logged-out users cannot access protected screens.

### Phase 4 -- Product management and database integration

**Week 2 -- Days 9--12**

**Goal:** Allow sellers to publish and manage products.

**Tasks:**

1.  Design the product database collection.
2.  Create the Add Product screen.
3.  Implement image selection.
4.  Upload product images to Firebase Storage.
5.  Save product information in Firestore.
6.  Display uploaded products.
7.  Implement edit product.
8.  Implement delete product.

**Example product information:**

  Field          Example
  -------------- --------------------
  Product ID     PROD001
  Product name   Samsung Phone
  Category       Electronics
  Price          15,000 ETB
  Description    Used smartphone
  Seller ID      USER001
  Image URL      Firebase image URL
  Status         Available

At the end of this phase, a seller should be able to publish a product
and see it in the marketplace.

### Phase 5 -- Buyer functionality

**Week 3 -- Days 13--17**

**Goal:** Implement the main marketplace experience.

**Tasks:**

1.  Display all available products.
2.  Create product cards.
3.  Implement product search.
4.  Implement category filtering.
5.  Implement price sorting.
6.  Create product detail pages.
7.  Add favorite products.
8.  Display seller information.
9.  Add contact seller functionality.

**Expected result:** Buyers can browse, search, filter, and explore
products published by sellers.

### Phase 6 -- Communication and additional features

**Week 3 -- Days 18--20**

**Goal:** Improve interaction between buyers and sellers.

**Tasks:**

1.  Create a contact seller screen.
2.  Implement a basic messaging feature if time allows.
3.  Add notification support if feasible.
4.  Create a user profile screen.
5.  Add product reporting.
6.  Implement basic admin management.

Keep real-time chat and push notifications optional. Do not sacrifice
the core marketplace functionality to implement them.

### Phase 7 -- Testing and debugging

**Week 4 -- Days 21--24**

**Goal:** Make sure the application works correctly.

**Testing checklist:**

-   [ ] User registration works.
-   [ ] Login and logout work.
-   [ ] Invalid inputs are handled.
-   [ ] Sellers can add products.
-   [ ] Product images upload correctly.
-   [ ] Product details display correctly.
-   [ ] Search works.
-   [ ] Category filtering works.
-   [ ] Buyers can contact sellers.
-   [ ] Users cannot edit other sellers' products.
-   [ ] Data remains available after restarting the app.
-   [ ] The app handles network failures appropriately.

Test on at least two Android devices or an emulator and a physical
phone.

### Phase 8 -- Final deployment and submission

**Week 4 -- Days 25--28**

**Goal:** Prepare the final application and university submission.

**Tasks:**

1.  Fix remaining bugs.
2.  Improve the user interface.
3.  Test the release build.
4.  Generate a signed APK or Android App Bundle.
5.  Prepare screenshots.
6.  Complete project documentation.
7.  Prepare presentation slides.
8.  Demonstrate the application.

**Final deliverables:**

-   Complete Android application.
-   Source code.
-   Firebase database configuration.
-   APK installation file.
-   Project documentation.
-   Screenshots.
-   Presentation slides.
-   Demonstration video (optional).

## 4. Database architecture

Your application needs a well-organized database.

I recommend Firebase Firestore with these collections:

### Firestore database structure

``` text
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

Conceptual structure; Firestore collections and document fields will be
created during implementation.

**Important:** Configure Firestore and Storage security rules so users
can only modify their own profiles and product listings, and buyers
cannot access private seller data.

## 5. Recommended project folder structure

Keep your code organized from the beginning. I recommend a feature-based
structure:

``` text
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
│   │   ├── LoginScreen.kt
│   │   ├── RegisterScreen.kt
│   │   ├── HomeScreen.kt
│   │   ├── ProductDetailsScreen.kt
│   │   ├── AddProductScreen.kt
│   │   ├── FavoritesScreen.kt
│   │   └── ProfileScreen.kt
│   │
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

This structure separates the user interface, database operations,
business logic, and navigation.

## 6. Four-week project timeline

Here is your complete schedule in one view.

### 28-day development tracker

#### Week 1 --- Days 1--5

**Planning, setup and UI design**

-   Requirements and diagrams
-   Android Studio setup
-   Firebase configuration
-   UI design

#### Week 2 --- Days 6--12

**Authentication and product management**

-   Registration and login
-   User roles
-   Add and upload products
-   Edit and delete listings

#### Week 3 --- Days 13--20

**Marketplace functionality**

-   Product browsing and search
-   Categories and filters
-   Favorites and seller contact
-   Profile and additional features

#### Week 4 --- Days 21--28

**Testing and deployment**

-   Functional testing
-   Bug fixing
-   Generate APK
-   Documentation and presentation

## 7. What should you build first?

I recommend developing the application in this order:

1.  Project creation and configuration.
2.  Login and registration.
3.  Firebase connection.
4.  Home screen and product display.
5.  Add product functionality.
6.  Product details.
7.  Search and filtering.
8.  Favorites.
9.  Contact seller.
10. Testing and deployment.

**Important:** Do not start with every feature at once. Complete and
test one feature before moving to the next.

## 8. Let's start building the actual application

Before we begin writing code, I need to establish your development
environment.

### MarketPlace -- Development Setup

**1. Which development technology do you want?**

-   Kotlin + Jetpack Compose (recommended)
-   Java + XML layouts
-   Flutter + Dart

**2. What computer are you using?**

-   Windows PC
-   Linux
-   Mac

**3. What is your programming experience?**

-   Beginner
-   Intermediate
-   Advanced

**4. Which backend do you prefer?**

-   Firebase (recommended)
-   MySQL with a custom backend
-   Recommend the best option

**Start Phase 1 -- Project Setup**

My objective is to help you produce a complete, working, well-documented
Android marketplace application, not just a collection of screens. We'll
build it incrementally, test each feature, and prepare it for your
university demonstration.
