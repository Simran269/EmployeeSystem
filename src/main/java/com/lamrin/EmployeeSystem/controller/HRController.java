package com.lamrin.EmployeeSystem.controller;

import com.lamrin.EmployeeSystem.entity.HR;
import com.lamrin.EmployeeSystem.repository.HRRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hr")
public class HRController {

    private final HRRepository repo;

    public HRController(HRRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public ResponseEntity<List<HR>> getAllHR() {
        return ResponseEntity.ok(repo.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<HR> getHR(@PathVariable Integer id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<HR> addHR(@RequestBody HR hr) {
        hr.setId(null);
        return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(hr));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HR> updateHR(@PathVariable Integer id, @RequestBody HR hr) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setName(hr.getName());
                    existing.setEmail(hr.getEmail());
                    return ResponseEntity.ok(repo.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHR(@PathVariable Integer id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

}
