package com.alpatack.questapp.ui;

import com.alpatack.questapp.R;
import com.alpatack.questapp.data.AppState;
import com.alpatack.questapp.model.*;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

// 12 profile badges mapped to achievements by type and value.
public class BadgeUi {
    public static class Slot {
        final String type;
        final int value;
        final int icon;

        Slot(String type, int value, int icon) {
            this.type = type;
            this.value = value;
            this.icon = icon;
        }
    }

    public static final Slot[] SLOTS = {
            new Slot("quests", 1, R.drawable.badge_first_quest),
            new Slot("streak", 7, R.drawable.badge_streak),
            new Slot("cat:mental", 10, R.drawable.badge_clarity),
            new Slot("cat:discipline", 10, R.drawable.badge_routine),
            new Slot("cat:spiritual", 10, R.drawable.badge_serenity),
            new Slot("cat:physical", 10, R.drawable.badge_motion),
            new Slot("cat:social", 10, R.drawable.badge_bonds),
            new Slot("level", 10, R.drawable.badge_lvl_10),
            new Slot("level", 25, R.drawable.badge_lvl_25),
            new Slot("level", 50, R.drawable.badge_lvl_50),
            new Slot("level", 75, R.drawable.badge_lvl_75),
            new Slot("level", 100, R.drawable.badge_lvl_100),
    };

    // Achievement matching slot, or null if locked.
    public static Achievement find(AppState s, Slot slot) {
        for (Achievement a : s.manager.getAchievementList()) {
            if (a.getType().equals(slot.type) && a.getRequiredValue() == slot.value) return a;
        }
        return null;
    }

    // Show badge only when claimed.
    public static boolean isUnlocked(AppState s, Slot slot) {
        Achievement a = find(s, slot);
        return a != null && a.isUnlocked() && a.isClaimed();
    }

    // Create badge view.
    public static View makeView(Context c, Slot slot, boolean unlocked, int sizeDp) {
        int px = Ui.dp(c, sizeDp);
        FrameLayout box = new FrameLayout(c);

        ImageView icon = new ImageView(c);
        icon.setImageResource(slot.icon);
        icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
        box.addView(icon, new FrameLayout.LayoutParams(px, px));

        box.setAlpha(unlocked ? 1f : 0.3f);
        return box;
    }
}
