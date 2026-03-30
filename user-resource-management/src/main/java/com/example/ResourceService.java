package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ResourceService {
    @Autowired private ResourceRepository resourceRepository;
    
    public List<Resource> findAll() { return resourceRepository.findAll(); }
    public Optional<Resource> findById(Long id) { return resourceRepository.findById(id); }
    public Resource save(Resource resource) { return resourceRepository.save(resource); }
    public void deleteById(Long id) { resourceRepository.deleteById(id); }
}