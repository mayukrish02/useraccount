package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class AccountStatusLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String statusChange;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStatusChange() { return statusChange; }
    public void setStatusChange(String statusChange) { this.statusChange = statusChange; }
}
