# Design Document - Pharmacy Frontend

## Overview

Le frontend est une application React moderne utilisant TypeScript pour la gestion d'une pharmacie. Elle communique avec une architecture microservices Spring Boot via une API Gateway unique. L'interface utilise une approche SPA (Single Page Application) avec React Router pour la navigation et un design épuré basé sur des composants réutilisables.

## Architecture

```mermaid
graph TB
    subgraph Frontend["React Frontend (port 3000)"]
        App[App Component]
        Router[React Router]
        Pages[Pages]
        Components[Shared Components]
        Services[API Services]
    end
    
    subgraph Gateway["API Gateway (port 8888)"]
        GW[Spring Cloud Gateway]
    end
    
    subgraph Microservices
        CS[client-service :8081]
        PS[produit-service :8082]
        CMS[commande-service :8083]
        LS[livraison-service :8084]
    end
    
    App --> Router
    Router --> Pages
    Pages --> Components
    Pages --> Services
    Services --> GW
    GW --> CS
    GW --> PS
    GW --> CMS
    GW --> LS
```

### Technology Stack

- **React 18** avec TypeScript
- **React Router v6** pour la navigation
- **Axios** pour les appels HTTP
- **CSS Modules** ou CSS simple pour le styling
- **Vite** comme build tool (rapide et moderne)

## Components and Interfaces

### Structure des dossiers

```
pharmacy-frontend/
├── src/
│   ├── components/
│   │   ├── Layout/
│   │   │   ├── Sidebar.tsx
│   │   │   └── Layout.tsx
│   │   ├── common/
│   │   │   ├── Table.tsx
│   │   │   ├── Button.tsx
│   │   │   ├── Modal.tsx
│   │   │   ├── LoadingSpinner.tsx
│   │   │   └── StatusBadge.tsx
│   │   └── forms/
│   │       ├── CustomerForm.tsx
│   │       ├── ProductForm.tsx
│   │       ├── OrderForm.tsx
│   │       └── DeliveryForm.tsx
│   ├── pages/
│   │   ├── CustomersPage.tsx
│   │   ├── ProductsPage.tsx
│   │   ├── OrdersPage.tsx
│   │   └── DeliveriesPage.tsx
│   ├── services/
│   │   ├── api.ts
│   │   ├── customerService.ts
│   │   ├── productService.ts
│   │   ├── orderService.ts
│   │   └── deliveryService.ts
│   ├── types/
│   │   └── index.ts
│   ├── App.tsx
│   ├── main.tsx
│   └── index.css
├── package.json
├── tsconfig.json
└── vite.config.ts
```

### Interfaces des composants

```typescript
// Layout Components
interface SidebarProps {
  activeRoute: string;
}

interface LayoutProps {
  children: React.ReactNode;
}

// Common Components
interface TableProps<T> {
  data: T[];
  columns: Column[];
  onRowClick?: (item: T) => void;
  onDelete?: (id: number) => void;
  loading?: boolean;
}

interface ModalProps {
  isOpen: boolean;
  onClose: () => void;
  title: string;
  children: React.ReactNode;
}

interface StatusBadgeProps {
  status: StatutLivraison;
}

// Form Components
interface CustomerFormProps {
  onSubmit: (customer: CustomerInput) => void;
  onCancel: () => void;
}

interface ProductFormProps {
  onSubmit: (product: ProductInput) => void;
  onCancel: () => void;
}

interface OrderFormProps {
  customers: Customer[];
  products: Product[];
  onSubmit: (order: OrderInput) => void;
  onCancel: () => void;
}
```

## Data Models

```typescript
// Types correspondant aux entités backend

interface Customer {
  id: number;
  name: string;
  email: string;
}

interface CustomerInput {
  name: string;
  email: string;
}

interface Product {
  id: number;
  name: string;
  price: number;
  quantity: number;
}

interface ProductInput {
  name: string;
  price: number;
  quantity: number;
}

interface ProductItem {
  id?: number;
  productId: number;
  quantity: number;
  unitPrice: number;
  product?: Product;
}

interface Commande {
  id: number;
  customerId: number;
  productItems: ProductItem[];
  customer?: Customer;
}

interface OrderInput {
  customerId: number;
  productItems: {
    productId: number;
    quantity: number;
    unitPrice: number;
  }[];
}

enum StatutLivraison {
  EN_ATTENTE = 'EN_ATTENTE',
  EN_PREPARATION = 'EN_PREPARATION',
  EN_COURS = 'EN_COURS',
  LIVREE = 'LIVREE',
  ANNULEE = 'ANNULEE'
}

interface Livraison {
  id: number;
  commandeId: number;
  customerId: number;
  adresseLivraison: string;
  statut: StatutLivraison;
  dateLivraison: string;
  dateCreation: string;
  livreur: string;
  commande?: Commande;
  customer?: Customer;
}
```

### API Service Configuration

```typescript
// services/api.ts
import axios from 'axios';

const API_BASE_URL = 'http://localhost:8888';

export const api = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    'Content-Type': 'application/json',
  },
});

// Endpoints mapping
export const ENDPOINTS = {
  customers: '/client-service/api/customers',
  products: '/produit-service/api/products',
  orders: '/commande-service/api/commandes',
  deliveries: '/livraison-service/livraisons',
};
```



## Correctness Properties

*A property is a characteristic or behavior that should hold true across all valid executions of a system-essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.*

Based on the prework analysis, the following properties are identified for property-based testing:

### Property 1: Price formatting includes currency symbol
*For any* numeric price value, the formatted price string SHALL contain the € symbol and display the correct numeric value.
**Validates: Requirements 2.5**

### Property 2: Order subtotal calculation
*For any* product item with quantity and unit price, the calculated subtotal SHALL equal quantity multiplied by unit price.
**Validates: Requirements 3.3**

### Property 3: Status badge color mapping
*For any* valid StatutLivraison value, the StatusBadge component SHALL return a corresponding color (yellow for EN_ATTENTE, blue for EN_PREPARATION/EN_COURS, green for LIVREE, red for ANNULEE).
**Validates: Requirements 4.4**

### Property 4: Active navigation highlighting
*For any* valid route path, the Sidebar component SHALL highlight exactly one navigation item that corresponds to that route.
**Validates: Requirements 5.3**

### Property 5: API Gateway URL prefix
*For any* API endpoint used in the application, the full URL SHALL start with the API Gateway base URL (http://localhost:8888).
**Validates: Requirements 6.1**

### Property 6: Order JSON structure validity
*For any* order input with customerId and productItems, the serialized JSON SHALL contain customerId as a number and productItems as an array with productId, quantity, and unitPrice for each item.
**Validates: Requirements 6.3**

## Error Handling

### API Error Handling Strategy

```typescript
// Centralized error handling in api.ts
api.interceptors.response.use(
  (response) => response,
  (error) => {
    const message = error.response?.data?.message || 'Une erreur est survenue';
    // Display error notification
    console.error('API Error:', message);
    return Promise.reject(error);
  }
);
```

### Error States in Components

- **Loading State**: Display spinner while fetching data
- **Empty State**: Display message when no data available
- **Error State**: Display error message with retry option

## Testing Strategy

### Unit Testing with Vitest

The project will use **Vitest** as the testing framework for its speed and native TypeScript support.

```bash
npm install -D vitest @testing-library/react @testing-library/jest-dom jsdom
```

Unit tests will cover:
- Component rendering with different props
- Form validation logic
- Utility functions (formatting, calculations)

### Property-Based Testing with fast-check

The project will use **fast-check** for property-based testing.

```bash
npm install -D fast-check
```

Property-based tests will verify:
- Price formatting for any numeric input (Property 1)
- Subtotal calculations for any quantity/price combination (Property 2)
- Status badge color mapping for all status values (Property 3)
- Navigation highlighting for all routes (Property 4)
- API URL construction (Property 5)
- Order JSON serialization (Property 6)

Each property-based test will:
- Run a minimum of 100 iterations
- Be tagged with a comment referencing the correctness property
- Use format: `**Feature: pharmacy-frontend, Property {number}: {property_text}**`

### Test File Structure

```
src/
├── utils/
│   ├── formatters.ts
│   ├── formatters.test.ts      # Unit tests
│   └── formatters.property.test.ts  # Property tests
├── components/
│   ├── common/
│   │   ├── StatusBadge.tsx
│   │   └── StatusBadge.test.ts
│   └── ...
└── services/
    ├── api.ts
    └── api.test.ts
```
