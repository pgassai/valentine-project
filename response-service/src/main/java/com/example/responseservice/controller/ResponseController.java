package com.example.responseservice.controller;

import com.example.responseservice.model.ResponseRequest;
import com.example.responseservice.model.ValentineResponse;
import com.example.responseservice.service.ResponseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/responses")
public class ResponseController {

    private final ResponseService responseService;

    public ResponseController(ResponseService responseService) {
        this.responseService = responseService;
    }

    @PostMapping
    public ValentineResponse saveResponse(@RequestBody ResponseRequest request) {
        return responseService.saveResponse(request);
    }

    @GetMapping
    public List<ValentineResponse> getAllResponses() {
        return responseService.getAllResponses();
    }
}