package com.alpatack.questapp.model;

public class Reward {
    private String name;
    private String description;
    private int cost;
    private int timesRedeemed;

    public Reward(String name, String description, int cost) {
        this.name = name;
        this.description = description;
        this.cost = cost;
        this.timesRedeemed = 0;
    }

    public boolean canRedeem(Player p) {
        return p.getCoin() >= cost;
    }

    public void redeem(Player p) {
        if (canRedeem(p) && p.spendCoins(cost)) {
            timesRedeemed++;
        }
    }

    // getters
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getCost() { return cost; }
    public int getTimesRedeemed() { return timesRedeemed; }

    // setters
    public void setName(String n) { name = n; }
    public void setDescription(String d) { description = d; }
    public void setCost(int c) { cost = c; }
    public void setTimesRedeemed(int t) { timesRedeemed = t; }
}
