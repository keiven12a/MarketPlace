# MarketPlace – User Roles and Responsibilities

## 1. Introduction

MarketPlace supports three main user roles: Buyer, Seller, and Administrator.

Buyers and sellers use the same application account. A registered user can perform both buying and selling activities without creating separate accounts.

The administrator has additional permissions for basic marketplace management.

## 2. Buyer

A Buyer is a registered user who searches for and purchases products through the MarketPlace application.

### Responsibilities

- Browse available products.
- Search for products by name or keyword.
- Filter products by category.
- Sort products by price.
- View product details.
- View seller information.
- Save products to favorites.
- Contact sellers directly.
- Report inappropriate product listings.

### Main Activities

1. Open the MarketPlace application.
2. Register or log in.
3. Browse available products.
4. Search or filter products.
5. Select a product.
6. View its description, price, image, and seller information.
7. Contact the seller directly if interested.

## 3. Seller

A Seller is a registered user who publishes and manages product listings on MarketPlace.

A seller can also use all buyer features through the same account.

### Responsibilities

- Publish new products.
- Enter product names and descriptions.
- Set product prices.
- Select product categories.
- Upload product images.
- Edit their own product listings.
- Delete their own product listings.
- Provide accurate product information.
- Respond to interested buyers through direct contact.

### Main Activities

1. Log in to the application.
2. Open the Add Product screen.
3. Enter product information.
4. Upload a product image.
5. Publish the product.
6. View and manage their listings.
7. Edit or delete their own listings when necessary.
8. Respond to buyers who contact them.

## 4. Administrator

An Administrator is an authorized person responsible for basic marketplace content management.

The administrator has additional permissions that ordinary users do not have.

### Responsibilities

- View reported product listings.
- Review reported content.
- Identify inappropriate product listings.
- Remove listings that violate marketplace rules.
- Help maintain an organized marketplace.

### Main Activities

1. Access the authorized administration functionality.
2. View reported products.
3. Review product information and reports.
4. Decide whether a listing should remain available or be removed.
5. Apply the appropriate action.

**Note:** Administrator access must be protected. Ordinary users must not be able to access administrative functionality.

## 5. User Role Permissions

| Functionality | Buyer | Seller | Administrator |
|---|---|---|---|
| Register and log in | Yes | Yes | Authorized access |
| Browse products | Yes | Yes | Yes |
| Search products | Yes | Yes | Yes |
| View product details | Yes | Yes | Yes |
| Publish products | Yes, as seller | Yes | Not required |
| Edit own products | Yes, as owner | Yes | Not required |
| Delete own products | Yes, as owner | Yes | Not required |
| Contact sellers | Yes | Yes | Not required |
| Manage own profile | Yes | Yes | As authorized |
| Review reported products | No | No | Yes |
| Remove inappropriate listings | No | No | Yes |

## 6. User Account and Role Management

MarketPlace will use one account for both buying and selling activities.

For example, a registered user can:

- Browse and search for products as a buyer.
- Publish products as a seller.
- Manage their own profile.
- Contact other sellers.

The application will identify product ownership so that users can only edit or delete their own listings.

Administrator permissions will be assigned separately and securely.

## 7. Access Control and Security

The application should follow these access-control principles:

1. Users must authenticate before accessing protected account features.
2. Users can only edit and delete their own product listings.
3. Product ownership must be checked before allowing listing changes.
4. Only authorized administrators can review reports and remove inappropriate listings.
5. Firebase security rules must enforce the appropriate permissions.

## 8. Summary

MarketPlace uses a simple user-role structure that supports both buying and selling through one account.

The administrator has separate permissions for basic product moderation.

This structure keeps the application straightforward while providing the essential functionality required for an online marketplace.

---

**Document:** MarketPlace User Roles and Responsibilities

**Version:** 1.0

**Status:** Initial Draft – Day 2