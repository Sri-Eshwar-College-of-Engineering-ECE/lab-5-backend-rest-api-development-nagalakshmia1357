package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/resources")
public class ResourceRestController {
    @Autowired private ResourceService resourceService;
    
    @GetMapping public ResponseEntity<List<Resource>> getAll() { return ResponseEntity.ok(resourceService.findAll()); }
    
    @GetMapping("/{id}")
    public ResponseEntity<Resource> getById(@PathVariable Long id) {
        return resourceService.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Resource> create(@Valid @RequestBody Resource resource) {
        return ResponseEntity.ok(resourceService.save(resource));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Resource> update(@PathVariable Long id, @Valid @RequestBody Resource resource) {
        return resourceService.findById(id).map(existing -> {
            existing.setName(resource.getName()); existing.setDescription(resource.getDescription());
            return ResponseEntity.ok(resourceService.save(existing));
        }).orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return resourceService.findById(id).map(e -> { resourceService.deleteById(id); return ResponseEntity.ok().<Void>build(); })
                .orElse(ResponseEntity.notFound().build());
    }
}