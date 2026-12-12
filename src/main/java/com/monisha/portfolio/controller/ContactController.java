package com.monisha.portfolio.controller;

import com.monisha.portfolio.dto.ContactRequest;
import com.monisha.portfolio.model.ContactMessage;
import com.monisha.portfolio.repository.ContactMessageRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ContactController {

    private final ContactMessageRepository repository;
    private final String adminKey;

    public ContactController(ContactMessageRepository repository,
                             @Value("${app.admin-key:}") String adminKey) {
        this.repository = repository;
        this.adminKey = adminKey;
    }

    /** Public: saves a message sent from the portfolio contact form. */
    @PostMapping("/contact")
    public ResponseEntity<Map<String, String>> saveMessage(@Valid @RequestBody ContactRequest request) {
        ContactMessage entity = new ContactMessage();
        entity.setName(request.getName().trim());
        entity.setEmail(request.getEmail().trim());
        entity.setMessage(request.getMessage().trim());
        repository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(Map.of("message", "Thank you! Your message has been received."));
    }

    /** Private: lists saved messages. Needs header  X-Admin-Key: <your key>. */
    @GetMapping("/messages")
    public ResponseEntity<?> listMessages(@RequestHeader(value = "X-Admin-Key", required = false) String key) {
        if (adminKey.isBlank() || !adminKey.equals(key)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of("message", "Forbidden"));
        }
        List<ContactMessage> messages = repository.findAllByOrderByCreatedAtDesc();
        return ResponseEntity.ok(messages);
    }
}
