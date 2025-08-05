package com.florist.controller;

import com.florist.entity.Florist;
import com.florist.service.FloristService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/florists")
@CrossOrigin(origins = "*")
public class FloristController {
    
    @Autowired
    private FloristService floristService;
    
    @PostMapping("/addFlorist")
    public ResponseEntity<Florist> addFlorist(@Valid @RequestBody Florist florist) {
        Florist savedFlorist = floristService.addFlorist(florist);
        return new ResponseEntity<>(savedFlorist, HttpStatus.CREATED);
    }
    
    @GetMapping("/getAllFlorists")
    public ResponseEntity<List<Florist>> getAllFlorists() {
        List<Florist> florists = floristService.getAllFlorists();
        return ResponseEntity.ok(florists);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Florist> getFloristById(@PathVariable Long id) {
        Florist florist = floristService.getFloristById(id);
        return ResponseEntity.ok(florist);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Florist> updateFlorist(@PathVariable Long id, @Valid @RequestBody Florist floristDetails) {
        Florist updatedFlorist = floristService.updateFlorist(id, floristDetails);
        return ResponseEntity.ok(updatedFlorist);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlorist(@PathVariable Long id) {
        floristService.deleteFlorist(id);
        return ResponseEntity.noContent().build();
    }
}
