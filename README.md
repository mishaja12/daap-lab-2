# Lab2: RabbitMQ + Tourist vouchers

**Вернік Михайло - КП-в41ф**  
**Варіант 13**

2 модулі: API приймає/валідує путівку і відправляє в RabbitMQ, Consumer читає з черги та зберігає в H2.

```mermaid
flowchart LR
    Client[Client/Web] --> API[Module1: REST API]
    API -->|JSON voucher| Rabbit[RabbitMQ queue tourist-vouchers]
    Rabbit --> Consumer[Module2: Consumer]
    Consumer --> DB[(H2 Database)]
```

## Run
1. `docker compose up -d`
2. `mvnw.cmd -f tourist-voucher-consumer/pom.xml spring-boot:run`
3. `mvnw.cmd -f tourist-voucher-api/pom.xml spring-boot:run`

## URLs
- API UI: `http://localhost:8080/`
- Consumer UI: `http://localhost:8081/`
- RabbitMQ UI: `http://localhost:15672` (`guest/guest`)

## Quick test
- Відправити форму на `http://localhost:8080/`
- Перевірити збереження на `http://localhost:8081/`
- Або `POST /api/vouchers` з `sample-voucher.json` (очікувано `202 Accepted`).
