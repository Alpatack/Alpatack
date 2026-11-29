package com.alpatack.questapp.data;

import com.alpatack.questapp.model.Category;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

// Runs the morning, evening and weekly reminders
public class ReminderWorker extends Worker {
    public ReminderWorker(@NonNull Context context, @NonNull WorkerParameters params) {
        super(context, params);
    }

    @NonNull
    @Override
    public Result doWork() {
        Context ctx = getApplicationContext();
        AppState s = AppState.get(ctx);
        if (!s.loggedIn || !s.pushEnabled()) return Result.success();

        String kind = getInputData().getString(NotificationHelper.KEY_KIND);
        if (kind == null) return Result.success();
        s.rollDaily();

        switch (kind) {
            case NotificationHelper.KIND_MORNING:
                NotificationHelper.show(ctx, NotificationHelper.idFor(kind),
                        "New Quests Have Arrived!",
                        "5 fresh daily quests are waiting. Complete at least 3 today to check in and build your streak!");
                break;

            case NotificationHelper.KIND_EVENING: {
                int done = s.player.getDailyQuestsCompleted();
                if (s.checkedInToday() || done >= 3) break;
                int left = 3 - done;
                String body = done == 0
                        ? "Don't break your streak! Complete at least three quests today."
                        : "Don't break your streak! Just " + left + " more quest" + (left == 1 ? "" : "s") + " to go today.";
                NotificationHelper.show(ctx, NotificationHelper.idFor(kind), "Streak Reminder!", body);
                break;
            }

            case NotificationHelper.KIND_WEEKLY: {
                Category lowest = Category.values()[0];
                for (Category c : Category.values()) {
                    if (s.player.getCategoryExp(c) < s.player.getCategoryExp(lowest)) lowest = c;
                }
                String name = lowest.getLabel().substring(0, 1).toUpperCase() + lowest.getLabel().substring(1);
                NotificationHelper.show(ctx, NotificationHelper.idFor(kind),
                        "Balance Your Alpaca Stats!",
                        "Your " + name + " stat is falling behind. Complete a " + name + " quest today!");
                break;
            }
        }
        return Result.success();
    }
}
