package com.bank.newstar.model;

import java.util.UUID;

public class Recommendation {
    private String name;
    private UUID id;
    private String text;

    public Recommendation(String name, UUID id, String text) {
        this.name = name;
        this.id = id;
        this.text = text;
    }

    public String getName() { return name; }
    public UUID getId() { return id; }
    public String getText() { return text; }
}