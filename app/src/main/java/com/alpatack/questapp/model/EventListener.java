package com.alpatack.questapp.model;

public interface EventListener {
    void onAchievementUnlocked(Achievement a);
    void onRewardAffordable(Reward r);
}