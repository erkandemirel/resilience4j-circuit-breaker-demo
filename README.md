# Resilience4j Circuit Breaker Demo

This is a small independent Spring Boot project that demonstrates how to use
Resilience4j Circuit Breaker in a microservice-style payment provider scenario.

## Run

```bash
mvn spring-boot:run
```

## Try the successful call

```bash
curl -X POST "http://localhost:8080/orders/order-100/payment"
```

## Simulate a failing downstream service

```bash
curl -X POST "http://localhost:8080/orders/order-100/payment?failPaymentProvider=true"
```

After several failed calls, the circuit breaker opens and calls are handled by
the fallback immediately.

## Check circuit breaker events

```bash
curl "http://localhost:8080/actuator/circuitbreakerevents"
```
