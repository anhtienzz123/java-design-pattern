# Data Transfer Object (DTO) Pattern

## Intent

Carry data between processes (client <-> server) in one simple object, so the client gets everything it needs in **one call**, shaped for its use.

## Problem

The order screen needs data from three domain objects. Calling the server for each one is slow, and sending the entities themselves leaks internal fields:

```java
Order order       = remote.getOrder(1001);          // call 1
List<OrderLine> l = remote.getOrderLines(1001);     // call 2
Customer c        = remote.getCustomer(order.customerId()); // call 3, includes passwordHash!
```

## Solution

The server copies just the needed fields into a flat, serializable `OrderSummaryDto` and returns it from one coarse-grained method:

```java
OrderSummaryDto dto = service.getOrderSummary(1001); // 1 call, only safe fields
```

An `OrderAssembler` does the entity -> DTO mapping, so neither the entities nor the client know about each other.

## Structure

```
Client --getOrderSummary(id)--> OrderService
                                    |
                     Order, OrderLine, Customer (entities)
                                    |
                              OrderAssembler
                                    |
Client <------ OrderSummaryDto -----+
```

## Participants

| Class | Role |
|-------|------|
| `Customer`, `Order`, `OrderLine` | Domain entities on the server |
| `OrderSummaryDto` | The DTO: flat, serializable data, no behavior |
| `OrderAssembler` | Builds the DTO from the entities |
| `OrderService` | Remote facade returning the DTO in one call |
| `ZMain` | The client |

## Run

```bash
java -cp target/classes other.dto.ordersummary.ZMain
```

## Real-World Examples

REST response bodies (Spring `@RestController` returning DTOs), gRPC/Protobuf messages, Java EE Transfer Objects.
