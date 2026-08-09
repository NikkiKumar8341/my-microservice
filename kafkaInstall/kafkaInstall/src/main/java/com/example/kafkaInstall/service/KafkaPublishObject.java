package com.example.kafkaInstall.service;

import com.example.kafkaInstall.dto.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;


@Service
public class KafkaPublishObject {


    @Autowired
    private KafkaTemplate<String,String> objectKafkaTemplate;


    public void sendObjectMessage(String topic, Customer customer){
        CompletableFuture<SendResult<String, String>> future = objectKafkaTemplate.send(topic, customer.toString());

        future.whenComplete((result,ex)->{
            if (ex == null) {
                System.out.println("Sent message successfully: " + customer+" [partition  "+result.getRecordMetadata().partition());
            } else {
                System.err.println("Failed to send message due to: " + ex.getMessage());
            }
        });
    }
}
