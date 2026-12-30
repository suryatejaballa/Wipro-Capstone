# Day-12: Event-Driven Microservices using Apache Kafka

**Student:** Raghavendra  

## Workflow Implemented
`Student Registration` → `StudentEventProducer (KafkaTemplate)` → topic **`student-events`** → `MarksEventConsumer (@KafkaListener)` → `Marks Service record initialized`

## Exercises Completed
1. Broker setup (`docker-compose.yml` using `apache/kafka:3.8.0` KRaft mode).
2. Auto-created Kafka topic `student-events` (`NewTopic` bean).
3. `StudentEventProducer` publishing JSON registration events.
4. Published sample student events (`Raghavendra`, `Ram`, `Sita`).
5. `MarksEventConsumer` listening on `student-events` (`marks-service-group`).
6. Consumed, logged, and stored initialized marks records.
7. Verified end-to-end via `@EmbeddedKafka` integration test (`KafkaStudentEventsIntegrationTest`).

## Output Screenshots
- `screenshots/kafka-events-output.png` — Live `@EmbeddedKafka` test execution log showing producer → `student-events` → consumer flow and all 3 initialized marks records.
