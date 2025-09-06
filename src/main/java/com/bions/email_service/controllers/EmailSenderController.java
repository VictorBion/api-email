package com.bions.email_service.controllers;

import com.amazonaws.services.simpleemail.model.SendEmailRequest;
import com.bions.email_service.application.EmailSenderService;
import com.bions.email_service.core.EmailRequest;
import com.bions.email_service.core.exceptions.EmailServiceException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/email")
public class EmailSenderController {

    private final EmailSenderService emailService;

    public EmailSenderController(EmailSenderService emailService) {
        this.emailService = emailService;
    }

    @PostMapping
    public ResponseEntity<String> sendEmail(@RequestBody EmailRequest request){
        try {
            this.emailService.sendEmail(request.to(), request.subject(), request.body());
            return ResponseEntity.ok("email criado com sucesso!");
        } catch (EmailServiceException exception) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("erro ao criar email");
        }
    }
}
