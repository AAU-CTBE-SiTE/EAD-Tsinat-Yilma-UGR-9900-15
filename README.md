# Actuator lab

Orders are stored in MongoDB. The order service exposes actuator endpoints and registers with the admin server.

MongoDB needs to be running at mongodb://localhost:27017.

Start the admin server first:

```
.\mvnw.cmd -pl admin-server spring-boot:run
```

Order service:

```
.\mvnw.cmd -pl order-service spring-boot:run
```

Admin UI: http://localhost:8888

Order actuator: http://localhost:8081/actuator

Order endpoints:

- `GET /api/orders/allorders` lists every order
- `GET /api/orders/customer/{customerId}` lists orders for one customer
- `POST /api/orders` creates an order
- `PUT /api/orders/{id}` updates an order
- `DELETE /api/orders/{id}` deletes an order

A missing order id returns 404.
