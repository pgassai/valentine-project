package com.example.messageservice.model;

public class MessageResponse {

    private String title;
    private String successMessage;
    private String finalText;

    public MessageResponse() {
    }

    public MessageResponse(String title, String successMessage, String finalText) {
        this.title = title;
        this.successMessage = successMessage;
        this.finalText = finalText;
    }

    public String getTitle() {
        return title;
    }

    public String getSuccessMessage() {
        return successMessage;
    }

    public String getFinalText() {
        return finalText;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSuccessMessage(String successMessage) {
        this.successMessage = successMessage;
    }

    public void setFinalText(String finalText) {
        this.finalText = finalText;
    }
}