package com.example.koul_tounsi_springboot.controller;

import com.example.koul_tounsi_springboot.model.Testimonials;
import com.example.koul_tounsi_springboot.repository.TestimonialRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/testimonials")
public class TestimonialController {

    private final TestimonialRepository repository;

    public TestimonialController(TestimonialRepository repository) {
        this.repository = repository;
    }

    // GET all testimonials
    @GetMapping
    public List<Testimonials> getAll() {
        return repository.findAll();
    }

    // POST new testimonial
    @PostMapping
    public Testimonials create(@RequestBody Testimonials testimonials) {
        return repository.save(testimonials);
    }
}
