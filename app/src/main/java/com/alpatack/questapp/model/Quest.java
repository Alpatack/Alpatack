package com.alpatack.questapp.model;

public abstract class Quest {
    private String title;
    private String description;
    private String category;
    private String difficulty;
    private boolean isCompleted;


    // basic constructor
    public Quest(String title, String description, String category, String difficulty) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.difficulty = difficulty;
        this.isCompleted = false;
    }

    public abstract int calculateExp();

    public void markCompleted() {
        isCompleted = true;
    }

    // getters
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public String getDifficulty() { return difficulty; }
    public boolean isCompleted() { return isCompleted; }

    // setters
    public void setTitle(String t) { title = t; }
    public void setDescription(String d) { description = d; }
    public void setCategory(String c) { category = c; }
    public void setDifficulty(String diff) { difficulty = diff; }
    public void setCompleted(boolean comp) { isCompleted = comp; }
}
