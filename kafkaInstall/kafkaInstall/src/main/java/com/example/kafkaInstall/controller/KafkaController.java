package com.example.kafkaInstall.controller;


import com.example.kafkaInstall.dto.Customer;
import com.example.kafkaInstall.dto.MessageRequest;
import com.example.kafkaInstall.service.KafkaPublishObject;
import com.example.kafkaInstall.service.KafkaPublisher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RequestMapping("/api/message")
@RestController
public class KafkaController {


    @Autowired
    private KafkaPublisher kafkaPublisher;

    @Autowired
    private KafkaPublishObject kafkaPublishObject;


    @GetMapping("/test")
    public String hi(){
        return  "Hello";
    }



    @PostMapping("/publishMsg")
    public ResponseEntity<String> publishMessage(@RequestBody MessageRequest request) {
        try {

                kafkaPublisher.sendMessage(request.getTopic(), request.getMessage());


            return ResponseEntity.ok("Message processing initiated successfully!");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }


    @PostMapping("/publishUser")
    public ResponseEntity<String> publishObject(@RequestBody Customer customer){

        try {
            kafkaPublishObject.sendObjectMessage("my-topic",customer);
            return ResponseEntity.ok("Message processing initiated successfully!");
        } catch (Exception e) {
           return ResponseEntity.internalServerError().body("Error: " + e.getMessage());
        }
    }
}
