package com.wtn.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@SpringBootApplication
public class KafkaEventsApplication {

    public static final String TOPIC_NAME = "student-events";

    public static void main(String[] args) {
        SpringApplication.run(KafkaEventsApplication.class, args);
    }

    // Exercise 2: Create Kafka topic named student-events
    @Bean
    NewTopic studentEventsTopic() {
        return TopicBuilder.name(TOPIC_NAME).partitions(1).replicas(1).build();
    }
}

// Exercise 3 & 4: Kafka Producer in Student Service
@Service
class StudentEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    StudentEventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public Map<String, Object> publishStudentRegistered(Map<String, Object> student) throws Exception {
        Map<String, Object> event = new LinkedHashMap<>(student);
        event.put("eventType", "STUDENT_REGISTERED");
        event.put("timestamp", LocalDateTime.now().toString());
        String json = objectMapper.writeValueAsString(event);
        kafkaTemplate.send(KafkaEventsApplication.TOPIC_NAME, String.valueOf(student.get("studentId")), json);
        return event;
    }
}

// Exercise 5, 6 & 7: Kafka Consumer in Marks Service
@Service
class MarksEventConsumer {

    private final List<Map<String, Object>> initializedMarksRecords = new CopyOnWriteArrayList<>();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = KafkaEventsApplication.TOPIC_NAME, groupId = "marks-service-group")
    public void consumeStudentEvent(String message) throws Exception {
        @SuppressWarnings("unchecked")
        Map<String, Object> event = objectMapper.readValue(message, Map.class);
        Map<String, Object> marksRecord = new LinkedHashMap<>();
        marksRecord.put("studentId", event.get("studentId"));
        marksRecord.put("studentName", event.get("studentName"));
        marksRecord.put("department", event.get("department"));
        marksRecord.put("marksStatus", "INITIALIZED_PENDING_EVALUATION");
        marksRecord.put("receivedFromTopic", KafkaEventsApplication.TOPIC_NAME);
        initializedMarksRecords.add(marksRecord);
        System.out.println("[MARKS-SERVICE CONSUMER] Received event -> " + message);
    }

    public List<Map<String, Object>> getInitializedMarksRecords() {
        return initializedMarksRecords;
    }
}

@RestController
@RequestMapping("/api")
class KafkaDemoController {

    private final StudentEventProducer producer;
    private final MarksEventConsumer consumer;

    KafkaDemoController(StudentEventProducer producer, MarksEventConsumer consumer) {
        this.producer = producer;
        this.consumer = consumer;
    }

    @PostMapping("/students/register")
    public Map<String, Object> registerStudent(@RequestBody Map<String, Object> student) throws Exception {
        return producer.publishStudentRegistered(student);
    }

    @GetMapping("/marks/events")
    public List<Map<String, Object>> getConsumedEvents() {
        return consumer.getInitializedMarksRecords();
    }
}
