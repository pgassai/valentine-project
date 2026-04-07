package com.example.responseservice.service;

import com.example.responseservice.model.ResponseRequest;
import com.example.responseservice.model.ValentineResponse;
import com.example.responseservice.repository.ValentineResponseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResponseService {

    private final ValentineResponseRepository repository;

    public ResponseService(ValentineResponseRepository repository) {
        this.repository = repository;
    }

    public ValentineResponse saveResponse(ResponseRequest request) {
        ValentineResponse response = new ValentineResponse();
        response.setName(request.getName());
        response.setAnswer(request.getAnswer());
        return repository.save(response);
    }

    public List<ValentineResponse> getAllResponses() {
        return repository.findAll();
    }
}