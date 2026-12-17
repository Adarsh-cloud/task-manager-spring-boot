package com.example.model;

import lombok.Data;

@Data
public class Task {
    private Integer id;
    private String name;
    private boolean completed;
}
