# Digicore Wallet

A robust Spring Boot application for managing user wallets, supporting creation, funding, and debiting operations.

## Prerequisites

- [Docker](https://www.docker.com/)
- [Docker Compose](https://docs.docker.com/compose/)

## Setup & Installation

1.  **Clone the repository:**
    ```bash
    git clone <repository-url>
    cd digicoreWallet
    ```

2.  **Start the application:**
    
    Use the provided `docker-compose.yml` file to start the application. Run the following command in the project root:
    ```bash
    docker-compose up
    ```
    Or to run in detached mode:
    ```bash
    docker-compose up -d
    ```
    This will start the wallet service on port `8080`.

## API Documentation

You can access the full API documentation via Swagger UI at:
[http://localhost:8080/swagger-ui/index.html#/](http://localhost:8080/swagger-ui/index.html#/)

### 1. Create Wallet
Creates a new wallet for a user.

- **URL:** `/wallets`
- **Method:** `POST`
- **Body:**
    ```json
    {
      "userId": "user123"
    }
    ```

**Example:**
```bash
curl -X POST http://localhost:8080/wallets \
  -H "Content-Type: application/json" \
  -d '{"userId": "user123"}'
```

### 2. Fund Wallet
Adds funds to an existing wallet.

- **URL:** `/wallets/{id}/fund`
- **Method:** `POST`
- **Body:**
    ```json
    {
      "amount": 100.50
    }
    ```

**Example:**
```bash
curl -X POST http://localhost:8080/wallets/1/fund \
  -H "Content-Type: application/json" \
  -d '{"amount": 100.50}'
```

### 3. Debit Wallet
Deducts funds from an existing wallet.

- **URL:** `/wallets/{id}/debit`
- **Method:** `POST`
- **Body:**
    ```json
    {
      "amount": 50.00
    }
    ```

**Example:**
```bash
curl -X POST http://localhost:8080/wallets/1/debit \
  -H "Content-Type: application/json" \
  -d '{"amount": 50.00}'
```

### 4. Get Wallet Details
Retrieves wallet information.

- **URL:** `/wallets/{id}`
- **Method:** `GET`

**Example:**
```bash
curl http://localhost:8080/wallets/1
```
