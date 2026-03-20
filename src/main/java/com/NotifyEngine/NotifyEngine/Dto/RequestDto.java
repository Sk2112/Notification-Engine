package com.NotifyEngine.NotifyEngine.Dto;


import lombok.NoArgsConstructor;

@NoArgsConstructor
public class RequestDto {

    private  String email;
    private  String message;
    private  String eventType;



    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getEventType() {
        return eventType;
    }

    public void setEventType(String eventType) {
        this.eventType = eventType;
    }
}
