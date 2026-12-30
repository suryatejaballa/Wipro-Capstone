package com.wtn.kafka;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties = {
        "spring.kafka.bootstrap-servers=${spring.embedded.kafka.brokers}"
})
@EmbeddedKafka(partitions = 1, topics = {"student-events"})
class KafkaStudentEventsIntegrationTest {

    @Autowired
    private StudentEventProducer producer;

    @Autowired
    private MarksEventConsumer consumer;

    @Test
    void testStudentRegistrationFlowThroughKafka() throws Exception {
        producer.publishStudentRegistered(Map.of(
                "studentId", 1,
                "studentName", "Raghavendra",
                "department", "CSE",
                "email", "raghavendra@example.edu"
        ));
        producer.publishStudentRegistered(Map.of(
                "studentId", 2,
                "studentName", "Ram",
                "department", "CSE",
                "email", "ram@example.edu"
        ));
        producer.publishStudentRegistered(Map.of(
                "studentId", 3,
                "studentName", "Sita",
                "department", "ECE",
                "email", "sita@example.edu"
        ));

        long deadline = System.currentTimeMillis() + 15000;
        while (consumer.getInitializedMarksRecords().size() < 3 && System.currentTimeMillis() < deadline) {
            Thread.sleep(200);
        }

        List<Map<String, Object>> records = consumer.getInitializedMarksRecords();
        assertEquals(3, records.size(), "Marks Service consumer should receive all 3 registration events");
        assertTrue(records.stream().anyMatch(r -> "Raghavendra".equals(r.get("studentName"))));
        assertTrue(records.stream().anyMatch(r -> "INITIALIZED_PENDING_EVALUATION".equals(r.get("marksStatus"))));
        assertTrue(records.stream().allMatch(r -> "student-events".equals(r.get("receivedFromTopic"))));
        System.out.println("[VERIFIED] Marks Service initialized records: " + records);
    }
}
