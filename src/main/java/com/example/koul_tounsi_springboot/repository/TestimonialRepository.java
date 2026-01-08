package com.example.koul_tounsi_springboot.repository;

import com.example.koul_tounsi_springboot.model.Testimonials;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TestimonialRepository extends JpaRepository<Testimonials, Long> {
    Testimonials save(Testimonials testimonials);

    List<Testimonials> findAll();
}