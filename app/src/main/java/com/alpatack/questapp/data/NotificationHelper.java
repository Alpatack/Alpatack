package com.alpatack.questapp.data;

import com.alpatack.questapp.R;
import com.alpatack.questapp.model.Achievement;
import com.alpatack.questapp.model.Reward;
import com.alpatack.questapp.ui.MainActivity;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.widget.RemoteViews;

import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.work.Data;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import java.util.Calendar;
import java.util.concurrent.TimeUnit;


public class NotificationHelper {
    public static final String CHANNEL_ID = "alpatack_reminders";
    private static final String CHANNEL_NAME = "Alpatack Quest & Streak Reminders";

    // which reminder a worker run is for
    static final String KEY_KIND = "kind";
    static final String KIND_MORNING = "morning";
    static final String KIND_EVENING = "evening";
    static final String KIND_WEEKLY = "weekly";

    private static final String WORK_MORNING = "alpatack_morning_quests";
    private static final String WORK_EVENING = "alpatack_evening_streak";
    private static final String WORK_WEEKLY = "alpatack_weekly_balance";

    private static final int ID_MORNING = 1;
    private static final int ID_EVENING = 2;
    private static final int ID_WEEKLY = 3;
    private static final int ID_ACHIEVEMENT_BASE = 1000;
    private static final int ID_REWARD_BASE = 2000;

    private NotificationHelper() { }

    //  channel + permission
    public static void createChannel(Context ctx) {
        if (Build.VERSION.SDK_INT < 26) return;
        NotificationChannel ch = new NotificationChannel(CHANNEL_ID, CHANNEL_NAME, NotificationManager.IMPORTANCE_DEFAULT);
        ch.setDescription("Daily quests, streak reminders, achievements and rewards");
        NotificationManager nm = ctx.getSystemService(NotificationManager.class);
        if (nm != null) nm.createNotificationChannel(ch);
    }

    public static boolean needsPermission(Context ctx) {
        return Build.VERSION.SDK_INT >= 33
                && ContextCompat.checkSelfPermission(ctx, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED;
    }

    // -------> showing notifications
    // Every notification goes through here: nothing is shown unless the user is logged in,
    public static void show(Context ctx, int id, String title, String body) {
        Context app = ctx.getApplicationContext();
        AppState s = AppState.get(app);
        if (!s.loggedIn || !s.pushEnabled()) return;
        if (needsPermission(app) || !NotificationManagerCompat.from(app).areNotificationsEnabled()) return;
        createChannel(app);

        RemoteViews banner = new RemoteViews(app.getPackageName(), R.layout.notification_alpatack);
        banner.setTextViewText(R.id.notifTitle, title);
        banner.setTextViewText(R.id.notifBody, body);

        Intent open = new Intent(app, MainActivity.class);
        open.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent pi = PendingIntent.getActivity(app, 0, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        NotificationCompat.Builder b = new NotificationCompat.Builder(app, CHANNEL_ID)
                .setSmallIcon(R.drawable.ic_stat_alpaca)
                .setColor(ContextCompat.getColor(app, R.color.purple))
                .setContentTitle(title)
                .setContentText(body)
                .setStyle(new NotificationCompat.DecoratedCustomViewStyle())
                .setCustomContentView(banner)
                .setCustomBigContentView(banner)
                .setContentIntent(pi)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true);
        try {
            NotificationManagerCompat.from(app).notify(id, b.build());
        } catch (SecurityException ignored) { }
    }

    // event notifications ---> from AppState
    public static void achievementUnlocked(Context ctx, Achievement a) {
        show(ctx, ID_ACHIEVEMENT_BASE + Math.abs(a.getTitle().hashCode() % 500),
                "Achievement Unlocked: " + a.getTitle(),
                "Tap to claim your +" + a.getCoinReward() + " bonus coins!");
    }

    public static void rewardReady(Context ctx, Reward r) {
        show(ctx, ID_REWARD_BASE + Math.abs(r.getName().hashCode() % 500),
                "Reward Ready to Redeem!",
                "You now have enough coins to redeem " + r.getName() + " in the Shop!");
    }

    // schedule reminder
    public static void scheduleAll(Context ctx) {
        WorkManager wm = WorkManager.getInstance(ctx.getApplicationContext());
        enqueue(wm, WORK_MORNING, KIND_MORNING, 24, TimeUnit.HOURS, millisUntil(8));
        enqueue(wm, WORK_EVENING, KIND_EVENING, 24, TimeUnit.HOURS, millisUntil(20));
        enqueue(wm, WORK_WEEKLY, KIND_WEEKLY, 7, TimeUnit.DAYS, TimeUnit.DAYS.toMillis(7));
    }

    public static void cancelAll(Context ctx) {
        WorkManager wm = WorkManager.getInstance(ctx.getApplicationContext());
        wm.cancelUniqueWork(WORK_MORNING);
        wm.cancelUniqueWork(WORK_EVENING);
        wm.cancelUniqueWork(WORK_WEEKLY);
    }

    private static void enqueue(WorkManager wm, String name, String kind, long every, TimeUnit unit, long delayMs) {
        PeriodicWorkRequest req = new PeriodicWorkRequest.Builder(ReminderWorker.class, every, unit)
                .setInitialDelay(delayMs, TimeUnit.MILLISECONDS)
                .setInputData(new Data.Builder().putString(KEY_KIND, kind).build())
                .build();
        wm.enqueueUniquePeriodicWork(name, ExistingPeriodicWorkPolicy.KEEP, req);
    }

    private static long millisUntil(int hour) {
        Calendar next = Calendar.getInstance();
        next.set(Calendar.HOUR_OF_DAY, hour);
        next.set(Calendar.MINUTE, 0);
        next.set(Calendar.SECOND, 0);
        next.set(Calendar.MILLISECOND, 0);
        if (next.getTimeInMillis() <= System.currentTimeMillis()) next.add(Calendar.DAY_OF_YEAR, 1);
        return next.getTimeInMillis() - System.currentTimeMillis();
    }

    static int idFor(String kind) {
        if (KIND_MORNING.equals(kind)) return ID_MORNING;
        if (KIND_EVENING.equals(kind)) return ID_EVENING;
        return ID_WEEKLY;
    }
}
