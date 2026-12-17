# Actuator lab

Orders and customers are stored in MongoDB. Both services expose actuator endpoints and register with the admin server.

MongoDB needs to be running at mongodb://localhost:27017.

Start the admin server first:

```
.\mvnw.cmd -pl admin-server spring-boot:run
```

Order service:

```
.\mvnw.cmd -pl order-service spring-boot:run
```

Customer service:

```
.\mvnw.cmd -pl customer-service spring-boot:run
```

Admin UI: http://localhost:8888

Order actuator: http://localhost:8081/actuator

Customer actuator: http://localhost:8082/actuator

Order endpoints:

- `GET /api/orders/allorders` lists every order
- `GET /api/orders/customer/{customerId}` lists orders for one customer
- `POST /api/orders` creates an order
- `PUT /api/orders/{id}` updates an order
- `DELETE /api/orders/{id}` deletes an order

A missing order id returns 404.

Customer endpoints, all under `/api/customers`:

- `GET /api/customers` lists every customer
- `GET /api/customers/{id}` returns one customer
- `POST /api/customers` creates a customer
- `PUT /api/customers/{id}` updates a customer
- `DELETE /api/customers/{id}` deletes a customer

A missing customer id returns 404.
