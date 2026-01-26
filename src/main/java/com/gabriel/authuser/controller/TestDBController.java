package com.gabriel.authuser.controller;

import com.gabriel.authuser.repository.TestDBRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestDBController {

    private final TestDBRepository testDBRepository;

    public TestDBController(TestDBRepository testDBRepository) {
        this.testDBRepository = testDBRepository;
    }

    @GetMapping
    public ResponseEntity<?> findAll() {
        return ResponseEntity.ok(this.testDBRepository.findAll());
    }
}
