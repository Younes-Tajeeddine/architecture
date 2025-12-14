# Implementation Plan

- [x] 1. Initialize React project with Vite and TypeScript
  - Create Vite React TypeScript project in `pharmacy-frontend/`
  - Install dependencies: react-router-dom, axios
  - Install dev dependencies: vitest, @testing-library/react, fast-check, jsdom
  - Configure Vite and TypeScript
  - _Requirements: 5.1, 6.1_

- [x] 2. Set up project structure and types
  - [x] 2.1 Create TypeScript type definitions
    - Create `src/types/index.ts` with Customer, Product, Commande, ProductItem, Livraison, StatutLivraison types
    - _Requirements: 1.1, 2.1, 3.1, 4.1_
  - [x] 2.2 Create API service configuration
    - Create `src/services/api.ts` with Axios instance configured for Gateway (port 8888)
    - Define ENDPOINTS constants for all services
    - _Requirements: 6.1, 6.2_
  - [x] 2.3 Write property test for API Gateway URL prefix
    - **Property 5: API Gateway URL prefix**
    - **Validates: Requirements 6.1**

- [x] 3. Create utility functions and formatters
  - [x] 3.1 Implement price formatter and subtotal calculator
    - Create `src/utils/formatters.ts` with formatPrice() and calculateSubtotal() functions
    - _Requirements: 2.5, 3.3_
  - [x] 3.2 Write property test for price formatting
    - **Property 1: Price formatting includes currency symbol**
    - **Validates: Requirements 2.5**
  - [x] 3.3 Write property test for subtotal calculation
    - **Property 2: Order subtotal calculation**
    - **Validates: Requirements 3.3**

- [-] 4. Create common UI components
  - [x] 4.1 Create LoadingSpinner component
    - Create `src/components/common/LoadingSpinner.tsx`
    - _Requirements: 1.5_
  - [ ] 4.2 Create Button component
    - Create `src/components/common/Button.tsx`
    - _Requirements: 1.2, 2.2, 3.2_
  - [ ] 4.3 Create Modal component
    - Create `src/components/common/Modal.tsx`
    - _Requirements: 1.2, 2.2, 3.2_
  - [ ] 4.4 Create Table component
    - Create `src/components/common/Table.tsx` with generic typing
    - _Requirements: 1.1, 2.1, 3.1, 4.1_
  - [ ] 4.5 Create StatusBadge component
    - Create `src/components/common/StatusBadge.tsx` with color mapping for StatutLivraison
    - _Requirements: 4.4_
  - [ ] 4.6 Write property test for StatusBadge color mapping
    - **Property 3: Status badge color mapping**
    - **Validates: Requirements 4.4**

- [ ] 5. Create Layout and Navigation
  - [ ] 5.1 Create Sidebar component
    - Create `src/components/Layout/Sidebar.tsx` with navigation links
    - Implement active route highlighting
    - _Requirements: 5.1, 5.2, 5.3_
  - [ ] 5.2 Create Layout component
    - Create `src/components/Layout/Layout.tsx` wrapping Sidebar and content
    - _Requirements: 5.1_
  - [ ] 5.3 Write property test for active navigation highlighting
    - **Property 4: Active navigation highlighting**
    - **Validates: Requirements 5.3**

- [ ] 6. Checkpoint - Ensure all tests pass
  - Ensure all tests pass, ask the user if questions arise.

- [ ] 7. Implement Customer feature
  - [ ] 7.1 Create Customer service
    - Create `src/services/customerService.ts` with getAll, create, delete functions
    - _Requirements: 1.1, 1.3, 1.4_
  - [ ] 7.2 Create CustomerForm component
    - Create `src/components/forms/CustomerForm.tsx`
    - _Requirements: 1.2, 1.3_
  - [ ] 7.3 Create CustomersPage
    - Create `src/pages/CustomersPage.tsx` with table, add button, delete functionality
    - _Requirements: 1.1, 1.2, 1.3, 1.4, 1.5_

- [ ] 8. Implement Product feature
  - [ ] 8.1 Create Product service
    - Create `src/services/productService.ts` with getAll, getById, create, delete functions
    - _Requirements: 2.1, 2.3, 2.4_
  - [ ] 8.2 Create ProductForm component
    - Create `src/components/forms/ProductForm.tsx`
    - _Requirements: 2.2, 2.3_
  - [ ] 8.3 Create ProductsPage
    - Create `src/pages/ProductsPage.tsx` with table, add button, delete functionality, price formatting
    - _Requirements: 2.1, 2.2, 2.3, 2.4, 2.5_

- [ ] 9. Implement Order feature
  - [ ] 9.1 Create Order service
    - Create `src/services/orderService.ts` with getAll, getById, create, delete functions
    - Ensure correct JSON structure for creating orders with productItems
    - _Requirements: 3.1, 3.4, 3.6, 6.3_
  - [ ] 9.2 Write property test for Order JSON structure
    - **Property 6: Order JSON structure validity**
    - **Validates: Requirements 6.3**
  - [ ] 9.3 Create OrderForm component
    - Create `src/components/forms/OrderForm.tsx` with customer selection and product items management
    - Display subtotals for each item
    - _Requirements: 3.2, 3.3, 3.4_
  - [ ] 9.4 Create OrdersPage
    - Create `src/pages/OrdersPage.tsx` with table, create order, view details, delete
    - _Requirements: 3.1, 3.2, 3.4, 3.5, 3.6_

- [ ] 10. Implement Delivery feature
  - [ ] 10.1 Create Delivery service
    - Create `src/services/deliveryService.ts` with getAll, getById, create, updateStatus functions
    - _Requirements: 4.1, 4.2, 4.3_
  - [ ] 10.2 Create DeliveryForm component
    - Create `src/components/forms/DeliveryForm.tsx` with order and customer selection
    - _Requirements: 4.2_
  - [ ] 10.3 Create DeliveriesPage
    - Create `src/pages/DeliveriesPage.tsx` with table, status badges, status update, view details
    - _Requirements: 4.1, 4.2, 4.3, 4.4, 4.5_

- [ ] 11. Wire up App with Router
  - [ ] 11.1 Configure React Router
    - Update `src/App.tsx` with BrowserRouter and Routes
    - Add routes for /customers, /products, /orders, /deliveries
    - Set default redirect to /customers
    - _Requirements: 5.1, 5.2_
  - [ ] 11.2 Add global styles
    - Update `src/index.css` with base styles, table styles, form styles
    - _Requirements: 5.1_

- [ ] 12. Final Checkpoint - Ensure all tests pass
  - Ensure all tests pass, ask the user if questions arise.
