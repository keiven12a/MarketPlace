# MarketPlace – Database Design Document

## 1. Introduction

This document describes the initial database structure planned for the MarketPlace Android application.

The application will use Firebase Authentication to manage user accounts and Cloud Firestore to store application data.

Firebase Storage will be used to store product images.

## 2. Database Technology

- Firebase Authentication: User registration and login.
- Cloud Firestore: Store users, products, favorites, and reports.
- Firebase Storage: Store product images.

## 3. Database Collections

The application will initially use four main Firestore collections:

1. users
2. products
3. favorites
4. reports

## 4. Users Collection

**Collection:** `users`

**Purpose:** Store registered user profile information.

| Field | Data Type | Description |
|---|---|---|
| userId | String | Firebase Authentication user ID |
| fullName | String | User's full name |
| email | String | User's email address |
| phoneNumber | String | Optional contact number |
| profileImageUrl | String | Optional profile image URL |
| role | String | User role or permissions |
| createdAt | Timestamp | Account creation date |

A registered user can perform both buyer and seller activities.

Administrator permissions must be assigned securely and must not be granted through ordinary user profile editing.

## 5. Products Collection

**Collection:** `products`

**Purpose:** Store product listings published by users.

| Field | Data Type | Description |
|---|---|---|
| productId | String | Unique product ID |
| sellerId | String | ID of the user who published the product |
| productName | String | Product name |
| description | String | Product description |
| price | Number | Product price |
| category | String | Product category |
| imageUrls | Array of Strings | Product image URLs |
| status | String | Listing status |
| createdAt | Timestamp | Product creation date |
| updatedAt | Timestamp | Last update date |

The seller ID will identify the owner of each product.

Only the product owner or an authorized administrator can modify or remove a listing.

## 6. Favorites Collection

**Collection:** `favorites`

**Purpose:** Store products saved by users.

A favorite record will contain:

| Field | Data Type | Description |
|---|---|---|
| favoriteId | String | Unique favorite record ID |
| userId | String | ID of the user saving the product |
| productId | String | ID of the saved product |
| createdAt | Timestamp | Date the product was saved |

Each user should only be able to manage their own favorite records.

## 7. Reports Collection

**Collection:** `reports`

**Purpose:** Store reports submitted by users about inappropriate product listings.

| Field | Data Type | Description |
|---|---|---|
| reportId | String | Unique report ID |
| productId | String | ID of the reported product |
| reporterId | String | ID of the user submitting the report |
| reason | String | Reason for reporting |
| status | String | Report review status |
| createdAt | Timestamp | Report submission date |
| reviewedAt | Timestamp | Optional review date |
| reviewedBy | String | Optional administrator user ID |

Administrators will use these records to review reported products.

## 8. Database Relationships

- One user can publish multiple products.
- One user can save multiple favorite products.
- One product can be saved by multiple users.
- One user can submit multiple reports.
- One product can receive multiple reports.

## 9. Security Considerations

- Firebase Authentication will identify registered users.
- Users can update their own profile information.
- Sellers can modify or delete only their own products.
- Users can manage only their own favorites.
- Administrators can access moderation functions.
- Administrator permissions must be protected using trusted authorization and Firestore Security Rules.
- Product and user data must be protected against unauthorized access.

## 10. Summary

This database design provides the initial structure for storing MarketPlace application data.

The design may be improved during implementation as the application requirements become more detailed.

---

**Document:** MarketPlace Database Design

**Version:** 1.0

**Status:** Initial Draft – Day 2