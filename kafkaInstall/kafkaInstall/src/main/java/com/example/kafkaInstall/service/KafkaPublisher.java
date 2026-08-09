package com.example.kafkaInstall.service;


import com.example.kafkaInstall.dto.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class KafkaPublisher {


    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;




    public void sendMessage(String topic, String message) {

        CompletableFuture<SendResult<String, String>> future = kafkaTemplate.send(topic, message);

        future.whenComplete((result,ex)->{
            if (ex == null) {
                System.out.println("Sent message successfully: " + message+" [partition  "+result.getRecordMetadata().partition());
            } else {
                System.err.println("Failed to send message due to: " + ex.getMessage());
            }
        });

    }







}
