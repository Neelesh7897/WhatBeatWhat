package com.nilesh.whatbeatwhat.controller;

import com.nilesh.whatbeatwhat.model.JudgeRequest;
import com.nilesh.whatbeatwhat.model.JudgeResponse;
import com.nilesh.whatbeatwhat.service.GroqService;
import org.springframework.web.bind.annotation.*;

@RestController
public class JudgeController {

    private final GroqService groqService;
    // Reference to the Service
    public JudgeController(GroqService groqService) {
        this.groqService = groqService;
    }

    @PostMapping("/judge")
    public JudgeResponse judge(@RequestBody JudgeRequest request){

        return groqService.judge(request);

    }

}