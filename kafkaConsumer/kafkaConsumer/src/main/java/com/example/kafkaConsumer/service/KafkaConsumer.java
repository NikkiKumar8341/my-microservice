package com.example.kafkaConsumer.service;


import org.springframework.kafka.annotation.BackOff;
import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {



    // This annotation automatically listens to the specified topic
//    @KafkaListener(topics = "my-topic", groupId = "jt-group-1")
//    public void listen1(String message) {
//        System.out.println(">>> consumer 1 RECEIVED MESSAGE FROM KAFKA: " + message);
//    }
//
//    @KafkaListener(topics = "my-topic", groupId = "jt-group-1")
//    public void listen2(String message) {
//        System.out.println(">>> comsumer 2 RECEIVED MESSAGE FROM KAFKA: " + message);
//    }
//
//    @KafkaListener(topics = "my-topic", groupId = "jt-group-1")
//    public void listen3(String message) {
//        System.out.println(">>> consumer 3 RECEIVED MESSAGE FROM KAFKA: " + message);
//    }


    @RetryableTopic(
            attempts = "4",
            backOff = @BackOff(delay = 2000),
            retryTopicSuffix = "-retry",
            dltTopicSuffix = "-dlt" // Explicitly binds to 'my-topic-dlt'
    )
    @KafkaListener(topics = "my-topic", groupId = "jt-group-1")
    public void listen(String message) {
        System.out.println("Processing message: " + message);

        if (message != null && message.toLowerCase().contains("fail")) {
            throw new RuntimeException("Simulated processing crash!");
        }

        System.out.println("Message processed successfully without failing.");
    }

    // This handles messages that fail all 4 attempts automatically
    @DltHandler
    public void handleDlt(String message,
                          @Header(KafkaHeaders.RECEIVED_TOPIC) String topic,
                          @Header(KafkaHeaders.EXCEPTION_MESSAGE) String exceptionMessage) {

        System.err.println(">>> ALERT: Message landed in DLT [" + topic + "]");
        System.err.println("Reason for failure: " + exceptionMessage);
        System.err.println("Corrupted Payload: " + message);
    }

//    @KafkaListener(topics = "my-topic", groupId = "jt-group-1")
//    public void listen(String message) {
//        System.out.println(">>>consumer 4 RECEIVED MESSAGE FROM KAFKA: " + message);
//    }
}
