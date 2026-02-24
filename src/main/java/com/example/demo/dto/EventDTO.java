// src/main/java/com/example/demo/dto/EventDTO.java
package com.example.demo.dto;

// This is a simple class to hold the data for one calendar event.
public class EventDTO {
    private String title;
    private String start; // The date of the event

    public EventDTO(String title, String start) {
        this.title = title;
        this.start = start;
    }

    // Getters and Setters are needed for JSON conversion
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getStart() { return start; }
    public void setStart(String start) { this.start = start; }
}