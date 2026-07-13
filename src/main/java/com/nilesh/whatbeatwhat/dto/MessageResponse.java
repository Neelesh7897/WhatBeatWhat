package com.nilesh.whatbeatwhat.dto;
//how Jackson converts JSON into Java objects automatically.
public class MessageResponse {

    private String content;

    public MessageResponse() {
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
