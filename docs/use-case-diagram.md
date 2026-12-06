# MarketPlace – Use Case Diagram

## 1. Introduction

This document describes the main interactions between users and the MarketPlace Android application.

The system has three main actors:

- **Buyer:** A user who browses products and contacts sellers.
- **Seller:** A registered user who publishes and manages product listings.
- **Administrator:** An authorized user who reviews reported products and removes inappropriate listings.

A registered user can perform both buyer and seller activities using one account.

## 2. Main Use Cases

### Buyer Use Cases
- Register and log in.
- Browse products.
- Search for products.
- Filter and sort products.
- View product details.
- Save favorite products.
- Contact sellers.
- Report inappropriate products.
- Manage profile.

### Seller Use Cases
- Register and log in.
- Publish products.
- View own products.
- Update own products.
- Delete own products.
- Manage profile.

### Administrator Use Cases
- Log in.
- View reported products.
- Review reported products.
- Remove inappropriate product listings.

## 3. Use Case Diagram

The following diagram shows the main actors and their interactions with the MarketPlace system.

```mermaid
flowchart LR
    Buyer["Buyer"]
    Seller["Seller"]
    Admin["Administrator"]

    subgraph System["MarketPlace Android Application"]
        UC1(["Register / Login"])
        UC2(["Browse Products"])
        UC3(["Search Products"])
        UC4(["Filter and Sort Products"])
        UC5(["View Product Details"])
        UC6(["Save Favorites"])
        UC7(["Contact Seller"])
        UC8(["Report Product"])
        UC9(["Manage Profile"])
        UC10(["Publish Product"])
        UC11(["View Own Products"])
        UC12(["Update Own Products"])
        UC13(["Delete Own Products"])
        UC14(["View Reported Products"])
        UC15(["Review Reported Products"])
        UC16(["Remove Inappropriate Products"])
    end

    Buyer --- UC1
    Buyer --- UC2
    Buyer --- UC3
    Buyer --- UC4
    Buyer --- UC5
    Buyer --- UC6
    Buyer --- UC7
    Buyer --- UC8
    Buyer --- UC9

    Seller --- UC1
    Seller --- UC9
    Seller --- UC10
    Seller --- UC11
    Seller --- UC12
    Seller --- UC13

    Admin --- UC1
    Admin --- UC14
    Admin --- UC15
    Admin --- UC16
```

## 4. Summary

The use case diagram provides an overview of the main application functions and the interactions between the Buyer, Seller, Administrator, and MarketPlace system.

It will guide the application's design and development.

---

**Document:** MarketPlace Use Case Diagram

**Version:** 1.0

**Status:** Initial Draft – Day 2