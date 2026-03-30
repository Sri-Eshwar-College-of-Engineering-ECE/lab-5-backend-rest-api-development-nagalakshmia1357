package com.example;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "resources")
public class Resource {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank @Size(max = 100)
    private String name;
    
    @Size(max = 500)
    private String description;
    
    public Resource() {}
    
    public Long getId() {return id;} public void setId(Long id) {this.id = id;}
    public String getName() {return name;} public void setName(String name) {this.name = name;}
    public String getDescription() {return description;} public void setDescription(String description) {this.description = description;}
}