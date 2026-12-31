# Three-Tier Architecture

Three-tier architecture separates an application into three layers, each with a distinct responsibility:

1. **Presentation layer** - user interface
2. **Business logic layer** - application behavior
3. **Data layer** - persistence

## Table of Contents

- [The Three Tiers](#the-three-tiers)
- [Request Flow](#request-flow)
- [Example Azure Architecture](#example-azure-architecture)
- [Security](#security)
- [Scaling](#scaling)
- [End-to-End Request Flow](#end-to-end-request-flow)
- [Azure Front Door Request Paths](#azure-front-door-request-paths)
- [Availability Zones](#availability-zones)

---

## The Three Tiers

```text
+-----------------------------+
|     Presentation Layer      |
| React, Angular, HTML, mobile|
+-----------------------------+
              |
              v
+-----------------------------+
|   Business Logic Layer      |
|     Java, Spring Boot       |
+-----------------------------+
              |
              v
+-----------------------------+
|         Data Layer          |
|     SQL, NoSQL database     |
+-----------------------------+
```

### 1. Presentation Layer

The presentation layer is what users interact with.

**Examples:** React, Next.js, Angular, mobile applications.

**Responsibilities:**

- Display the user interface.
- Accept user input.
- Call backend APIs.

For example, a login page sends a `POST /login` request.

### 2. Business Logic Layer

The business logic layer contains the application's rules and behavior.

For example, a login API might:

1. Validate the username.
2. Validate the password.
3. Generate a JWT.
4. Return a response.

**Responsibilities:**

- Apply business rules.
- Handle authentication and authorization.
- Validate requests.
- Call databases and external services.

**Examples:** Spring Boot, .NET, Node.js, Django.

### 3. Data Layer

The data layer stores and retrieves application data.

**Examples:** Azure SQL, PostgreSQL, MySQL, MongoDB.

**Responsibilities:**

- Store data.
- Retrieve data.
- Update and delete data.

## Request Flow

For example, when a user views a product:

```text
User
  |
  v
React UI
  |
  v
Spring Boot API
  |
  v
Azure SQL
  |
  v
Spring Boot API
  |
  v
React UI
  |
  v
User
```

Each layer has a specific responsibility. In a typical stack, the flow might be:

```text
User
  |
  v
Next.js frontend
  |
  v
Spring Boot APIs on AKS
  |
  v
Azure SQL Database
```

This is a classic three-tier architecture.

### Advantages

- Separation of concerns.
- Easier maintenance.
- Independent development.
- Improved security because the database is not exposed directly.
- Independent scaling of tiers.

For example, if backend traffic increases, you might scale the frontend to 2 pods, the backend to 10 pods, and leave the database on 1 server. Only the tier under additional load needs to scale.

---

## Example Azure Architecture

One possible multi-region architecture:

```text
                              Users
                                |
                                v
                 Azure Front Door (+ WAF)
             Global load balancing, security, SSL
                                |
              +-----------------+-----------------+
              |                                   |
              v                                   v
      Next.js / React UI                  Next.js / React UI
      App Service (East US)        App Service (Central India)
              |                                   |
              +-----------------+-----------------+
                                |
                                v
                     Azure API Management
                         (API Gateway)
                    - Authentication
                    - Rate limiting
                    - Request validation
                                |
                                v
                           AKS Cluster
          +-------------+-------------+-------------+-------------+
          |             |             |             |             |
          v             v             v             v             v
     Product Pods   Order Pods    User Pods   Payment Pods   Other Pods
          |
          +-----------------------> Azure Cache for Redis
          |
          v
                   Azure SQL Database
```

The application can also run separate stacks in each region:

```text
                              Users
                                |
                                v
                    Azure Front Door
          Global load balancing, WAF, health checks,
                    SSL, region routing
                   /                         \
                  v                           v
        East US Region                Central India Region
        Next.js App Service            Next.js App Service
                  |                           |
                  v                           v
        Azure API Management          Azure API Management
                  |                           |
                  v                           v
             AKS Cluster                   AKS Cluster
       (Product, Order, etc.)        (Product, Order, etc.)
                  |                           |
                  v                           v
              Redis + SQL                  Redis + SQL
```

---

## Security

Security controls can exist at multiple layers:

| Layer | Example controls |
| --- | --- |
| Azure Front Door | WAF, IP allow/deny lists, geo-blocking, DDoS protection, HTTPS enforcement |
| API Management | JWT validation, OAuth, API keys, rate limiting, request/response validation |
| AKS | Network policies, Kubernetes RBAC, pod security, secrets from Azure Key Vault |

---

## Scaling

### Global, Region-Wise Scaling

Azure Front Door distributes traffic between regions:

```text
                  Users
                    |
                    v
            Azure Front Door
              /           \
             v             v
       East US AKS    Central India AKS
```

- If East US is overloaded, more traffic can be routed to Central India, depending on the routing policy.
- If East US fails, Front Door can route traffic to Central India.

### AKS Workload Scaling

Within a region, the Horizontal Pod Autoscaler (HPA) can scale an individual service:

```text
Product Service: 2 pods
          |
          v
         HPA
          |
          v
Product Service: 10 pods
```

Other services can remain unchanged. For example, the Order Service might stay at 2 pods while only the busy Product Service scales.

### Node Scaling

If the cluster does not have enough nodes, the Cluster Autoscaler can add worker nodes:

```text
Node 1 + Node 2
       |
       v
Cluster Autoscaler
       |
       v
Node 1 + Node 2 + Node 3 + Node 4
```

---

## End-to-End Request Flow

Suppose a user clicks **View Product**.

1. The browser requests the product page:

   ```text
   https://myapp.com/products/101
   ```

2. Azure Front Door checks the request with WAF, terminates SSL, and selects a healthy region (for example, Central India).

3. The Next.js App Service serves the UI. The browser already has the JavaScript needed to handle the page.

4. The user clicks the button, and the JavaScript calls the product API:

   ```text
   https://api.myapp.com/products/101
   ```

5. Azure Front Door handles the API request with WAF and region routing.

6. Azure API Management validates the JWT, applies rate limits, validates the request, and logs the request.

7. The AKS Ingress or Kubernetes Service routes the request to the Product Service.

8. A Product Service pod handles the request:

   ```text
   Product Service
       /   |   \
      v    v    v
     Pod1 Pod2 Pod3
   ```

---

## Azure Front Door Request Paths

There are two common ways to route frontend and API requests.

### Option 1: Separate UI and API Domains

For example:

- UI: `https://myapp.com`
- API: `https://api.myapp.com`

The browser makes two independent requests:

```text
GET https://myapp.com
        |
        v
Azure Front Door
        |
        v
Next.js App Service
        |
        v
React loads
        |
        | User clicks "View Product"
        v
GET https://api.myapp.com/products/101
        |
        v
Azure Front Door
        |
        v
API Management
        |
        v
AKS
```

Front Door is involved in both requests because both domains are routed through it.

### Option 2: One Domain with Path-Based Routing

Front Door can route different paths to different services:

```text
https://myapp.com
        |
        v
Azure Front Door
        |
        +-- /      -> App Service
        |
        +-- /api/* -> API Management
```

The browser still makes two requests (for example, `GET /` and `GET /api/products/101`), but both use the same Front Door endpoint.

For enterprise Azure applications, Front Door commonly acts as the single public entry point:

```text
                  Users
                    |
                    v
            Azure Front Door
               /         \
              v           v
             UI           API
              |           |
              v           v
       Azure App Service  API Management
```

### Interview Tip

If asked, “Does the request go through Front Door twice?”, a good answer is:

> The browser makes two separate requests: one to load the UI and another when the frontend calls the backend API. If both the UI and API are exposed through Azure Front Door, both requests pass through Front Door. It is not the same request being processed twice; they are two independent HTTP requests.

One user action can generate multiple HTTP requests. Front Door sits at the edge, so every external request typically passes through it.

---

## Availability Zones

If asked, “Where do Availability Zones fit into this architecture?”, you can answer:

> Availability Zones provide high availability within a single Azure region. An AKS cluster can span multiple Availability Zones, allowing pods and nodes to be distributed across independent data centers. If one Availability Zone fails, Kubernetes can continue serving traffic from pods running in the remaining zones. For protection against an entire region failure, deploy the application in multiple regions and use Azure Front Door to route traffic to a healthy region.
