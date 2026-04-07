package com.example.messageservice.service;

import com.example.messageservice.model.MessageResponse;
import org.springframework.stereotype.Service;

@Service
public class MessageService {

    public MessageResponse getMessage() {
        return new MessageResponse(
                "Will you be my Valentine?",
                "Yippeeee!",
                "Valentine Date: Meow Restaurant at 7pm. Dress fancy!"
        );
    }
}