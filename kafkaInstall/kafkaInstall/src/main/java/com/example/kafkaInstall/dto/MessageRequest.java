package com.example.kafkaInstall.dto;

public class MessageRequest {

    private String topic;
    private String message;

    // Getters and Setters
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
