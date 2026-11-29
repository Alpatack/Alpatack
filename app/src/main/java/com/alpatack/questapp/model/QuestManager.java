package com.alpatack.questapp.model;

import java.util.ArrayList;

public class QuestManager{
    private ArrayList<Quest> questList;
    private ArrayList<Achievement> achievementList;
    private ArrayList<Reward> rewardList;
    private Player player;
    private static final int DAILY_COUNT = 5;
    private static final int MAX_PER_CATEGORY = 2;

    private EventListener listener;
    public void setEventListener(EventListener l) { listener = l; }

    // basic constructor
    public QuestManager(Player player) {
        this.player = player;
        this.questList = new ArrayList<>();
        this.achievementList = new ArrayList<>();
        this.rewardList = new ArrayList<>();
    }

    // Selects random daily quests from the predefined pool.
    public void generateDailyQuests() {
        ArrayList<PredefinedQuest> pool = new ArrayList<>(PredefinedQuest.getPredefinedPool());
        java.util.Collections.shuffle(pool);

        int[] perCategory = new int[Category.values().length];
        int picked = 0;
        for (PredefinedQuest src : pool) {
            if (picked == DAILY_COUNT) break;

            Category c = Category.fromName(src.getCategory());
            int idx = (c == null) ? 0 : c.getIndex();
            if (perCategory[idx] >= MAX_PER_CATEGORY) continue;
            perCategory[idx]++;
            picked++;

            // a fresh copy, so completing it never changes the template in the pool
            PredefinedQuest q = new PredefinedQuest();
            q.setQuestId(src.getQuestId());
            q.setTitle(src.getTitle());
            q.setDescription(src.getDescription());
            q.setCategory(src.getCategory());
            q.setDifficulty(src.getDifficulty());
            questList.add(q);
        }
    }

    // Overloaded method to add an existing quest object directly.
    public void addQuest(Quest quest) {
        questList.add(quest);
    }

    // Deletes quest item at specified index.
    public void deleteQuest(int index) {
        if (index >= 0 && index < questList.size()) {
            questList.remove(index);
        }
    }

    // Completes quest at given index and awards calculated exp.
    public void completeQuest(int index) {
        if (index >= 0 && index < questList.size()) {
            Quest q = questList.get(index);
            if (!q.isCompleted()) {
                q.markCompleted();
                int earnedExp = q.calculateExp();
                player.addExp(q.getCategory(), earnedExp);
                int coinsBefore = player.getCoin();
                player.addCoins(earnedExp / 2);
                player.addQuestCompleted();
                player.setDailyQuestsCompleted(player.getDailyQuestsCompleted() + 1);
                checkAchievements();
                checkAffordableRewards(coinsBefore);
            }
        }
    }

    // Evaluates achievement list against current player state. Newly unlocked ones are reported to the listener.
    public void checkAchievements() {
        for (Achievement a : achievementList) {
            if (a.checkUnlock(player) && listener != null) listener.onAchievementUnlocked(a);
        }
    }

    // Call after coins went up: if that pushed the player past the cost of a reward they hadn't redeemed yet,
    // the listener hears about it once, for the most expensive reward that just became affordable.
    public void checkAffordableRewards(int coinsBefore) {
        int coinsNow = player.getCoin();
        Reward best = null;
        for (Reward r : rewardList) {
            if (r.getTimesRedeemed() == 0 && coinsBefore < r.getCost() && coinsNow >= r.getCost()
                    && (best == null || r.getCost() > best.getCost())) {
                best = r;
            }
        }
        if (best != null && listener != null) listener.onRewardAffordable(best);
    }

    // Redeems reward item at given index if player has enough coins.
    public void redeemReward(int index) {
        if (index >= 0 && index < rewardList.size()) {
            Reward r = rewardList.get(index);
            r.redeem(player);
        }
    }

    // getters
    public ArrayList<Quest> getQuestList() { return questList; }
    public ArrayList<Achievement> getAchievementList() { return achievementList; }
    public ArrayList<Reward> getRewardList() { return rewardList; }
    public Player getPlayer() { return player; }
}
