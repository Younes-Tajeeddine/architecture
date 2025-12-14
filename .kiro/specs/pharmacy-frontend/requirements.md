# Requirements Document

## Introduction

Ce document définit les exigences pour le frontend React d'une application de gestion de pharmacie. L'application permet de gérer les clients, les produits pharmaceutiques, les commandes et les livraisons via une interface utilisateur moderne et intuitive. Le frontend communique avec une architecture microservices Spring Boot via une API Gateway.

## Glossary

- **Frontend**: Application React qui fournit l'interface utilisateur
- **Customer**: Client de la pharmacie avec nom et email
- **Product**: Produit pharmaceutique avec nom, prix et quantité en stock
- **Commande**: Commande passée par un client contenant des ProductItems
- **ProductItem**: Ligne de commande associant un produit à une quantité
- **Livraison**: Livraison associée à une commande avec statut de suivi
- **StatutLivraison**: État de la livraison (EN_ATTENTE, EN_PREPARATION, EN_COURS, LIVREE, ANNULEE)
- **API Gateway**: Point d'entrée unique (port 8888) pour accéder aux microservices

## Requirements

### Requirement 1: Gestion des Clients

**User Story:** As a pharmacist, I want to manage customers, so that I can track customer information and their orders.

#### Acceptance Criteria

1. WHEN the user navigates to the customers page THEN the Frontend SHALL display a table listing all customers with their id, name, and email
2. WHEN the user clicks the "Add Customer" button THEN the Frontend SHALL display a form to enter customer name and email
3. WHEN the user submits a valid customer form THEN the Frontend SHALL create the customer and refresh the customer list
4. WHEN the user clicks the delete button for a customer THEN the Frontend SHALL remove the customer and update the list
5. WHEN the customer list is loading THEN the Frontend SHALL display a loading indicator

### Requirement 2: Gestion des Produits

**User Story:** As a pharmacist, I want to manage pharmaceutical products, so that I can maintain inventory and pricing information.

#### Acceptance Criteria

1. WHEN the user navigates to the products page THEN the Frontend SHALL display a table listing all products with id, name, price, and quantity
2. WHEN the user clicks the "Add Product" button THEN the Frontend SHALL display a form to enter product name, price, and quantity
3. WHEN the user submits a valid product form THEN the Frontend SHALL create the product and refresh the product list
4. WHEN the user clicks the delete button for a product THEN the Frontend SHALL remove the product and update the list
5. WHEN displaying product prices THEN the Frontend SHALL format prices with currency symbol (€)

### Requirement 3: Gestion des Commandes

**User Story:** As a pharmacist, I want to create and view orders, so that I can process customer purchases.

#### Acceptance Criteria

1. WHEN the user navigates to the orders page THEN the Frontend SHALL display a table listing all orders with id, customer name, and product items
2. WHEN the user clicks "Create Order" THEN the Frontend SHALL display a form to select a customer and add product items with quantities
3. WHEN the user adds a product item to the order THEN the Frontend SHALL display the product name, quantity, unit price, and subtotal
4. WHEN the user submits a valid order THEN the Frontend SHALL create the order with all product items and refresh the order list
5. WHEN the user clicks on an order row THEN the Frontend SHALL display order details including all product items
6. WHEN the user clicks the delete button for an order THEN the Frontend SHALL remove the order and update the list

### Requirement 4: Gestion des Livraisons

**User Story:** As a pharmacist, I want to track deliveries, so that I can monitor order fulfillment status.

#### Acceptance Criteria

1. WHEN the user navigates to the deliveries page THEN the Frontend SHALL display a table listing all deliveries with id, order id, customer, status, and delivery date
2. WHEN the user clicks "Create Delivery" THEN the Frontend SHALL display a form to select an order and customer
3. WHEN the user changes the delivery status THEN the Frontend SHALL update the status via API and refresh the display
4. WHEN displaying delivery status THEN the Frontend SHALL use color-coded badges (yellow for EN_ATTENTE, blue for EN_COURS, green for LIVREE, red for ANNULEE)
5. WHEN the user clicks on a delivery row THEN the Frontend SHALL display delivery details including associated order and customer information

### Requirement 5: Navigation et Layout

**User Story:** As a user, I want intuitive navigation, so that I can easily access different sections of the application.

#### Acceptance Criteria

1. WHEN the application loads THEN the Frontend SHALL display a sidebar navigation with links to Customers, Products, Orders, and Deliveries
2. WHEN the user clicks a navigation link THEN the Frontend SHALL navigate to the corresponding page without full page reload
3. WHEN displaying the current page THEN the Frontend SHALL highlight the active navigation item
4. WHEN the application encounters an API error THEN the Frontend SHALL display a user-friendly error message

### Requirement 6: Communication API

**User Story:** As a developer, I want centralized API communication, so that the frontend can reliably interact with backend services.

#### Acceptance Criteria

1. WHEN making API requests THEN the Frontend SHALL route all requests through the API Gateway at port 8888
2. WHEN an API request fails THEN the Frontend SHALL handle the error gracefully and display appropriate feedback
3. WHEN creating a commande with product items THEN the Frontend SHALL send the correct JSON structure with customerId and productItems array
