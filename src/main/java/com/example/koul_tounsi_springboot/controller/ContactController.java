package com.example.koul_tounsi_springboot.controller;

import com.example.koul_tounsi_springboot.dto.ContactRequest;
import com.example.koul_tounsi_springboot.model.Contact;
import com.example.koul_tounsi_springboot.repository.ContactRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:4200")
public class ContactController {

    @Autowired
    private ContactRepository contactRepository;

    @PostMapping
    public String submitForm(@RequestBody ContactRequest request) {

        // Création d'un objet Contact à partir du DTO
        Contact contact = new Contact(request.getName(), request.getEmail(), request.getMessage());

        // Sauvegarde dans la base MySQL
        contactRepository.save(contact);

        return "Message received and saved successfully";
    }
}
