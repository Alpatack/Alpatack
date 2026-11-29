package com.alpatack.questapp.model;

import java.util.ArrayList;

public class PredefinedQuest extends Quest {
    private int questId;

    // pool of predefined quests
    private static final ArrayList<PredefinedQuest> predefinedPool = new ArrayList<>();

    // predefined quest dataset: filled once, when this class is first used
    static {
        // physical
        add(1, "30mins Workout", "Get moving", "physical", "medium");
        add(2, "Walk 5,000 steps", "Take a walk today", "physical", "easy");
        add(3, "Push-ups", "Build some strength", "physical", "medium");
        add(4, "Drink 8 glasses of water", "Stay hydrated", "physical", "easy");
        // mental
        add(5, "Journal", "Write about your day", "mental", "easy");
        add(6, "Read 20 pages", "Read a book or article", "mental", "medium");
        add(7, "Study session", "Focus without your phone", "mental", "hard");
        add(8, "Learn something new", "Watch or read something useful", "mental", "easy");
        // social
        add(9, "Chika w the besties", "Catch up with friends", "social", "easy");
        add(10, "Help someone", "Do a kind act today", "social", "medium");
        add(11, "Call your family", "Check in on family", "social", "easy");
        add(12, "Meet someone new", "Say hi to someone new", "social", "hard");
        // spiritual
        add(13, "Daily Prayer", "Take a quiet moment", "spiritual", "easy");
        add(14, "Meditate 10 mins", "Breathe and reset", "spiritual", "easy");
        add(15, "Gratitude list", "Count your blessings", "spiritual", "easy");
        add(16, "Quiet walk", "Walk without your phone", "spiritual", "medium");
        // discipline
        add(17, "Make your bed", "Start the day organized", "discipline", "easy");
        add(18, "Finish a task you avoided", "Tackle it now", "discipline", "hard");
        add(19, "Plan tomorrow", "Prepare for the next day", "discipline", "medium");
        add(20, "No social media for 2 hours", "Stay focused", "discipline", "hard");
    }

    // helper used by the static block above
    private static void add(int id, String title, String desc, String cat, String diff) {
        PredefinedQuest q = new PredefinedQuest(id, title, desc, cat, diff);
        predefinedPool.add(q);
    }

    // basic constructor
    public PredefinedQuest(int questId, String title, String description, String category, String difficulty) {
        super(title, description, category, difficulty);
        this.questId = questId;
    }

    // no-parameter constructor
    public PredefinedQuest() {
        super("", "", "physical", "easy");
        this.questId = 0;
    }

    // Calculates fixed exp based on quest difficulty tier.
    @Override
    public int calculateExp() {
        switch (getDifficulty().toLowerCase()) {
            case "easy":
                return 10;
            case "medium":
                return 25;
            case "hard":
                return 50;
            default:
                return 10;
        }
    }

    // getters
    public int getQuestId() { return questId; }
    public static ArrayList<PredefinedQuest> getPredefinedPool() { return predefinedPool; }

    // setter
    public void setQuestId(int id) { questId = id; }
}