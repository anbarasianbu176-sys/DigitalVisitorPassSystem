package com.visitor.model;

public class Visitor {
	private int id;
    private String name;
    private String purpose;

    public Visitor(String name, String purpose) {
        this.name = name;
        this.purpose = purpose;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPurpose() {
        return purpose;
    }
}