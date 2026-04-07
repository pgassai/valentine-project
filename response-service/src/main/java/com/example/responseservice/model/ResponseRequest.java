package com.example.responseservice.model;

public class ResponseRequest {

    private String name;
    private String answer;

    public ResponseRequest() {
    }

    public String getName() {
        return name;
    }

    public String getAnswer() {
        return answer;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}