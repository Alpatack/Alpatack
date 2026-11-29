package com.alpatack.questapp.ui;

import com.alpatack.questapp.R;
import com.alpatack.questapp.data.AppState;
import com.alpatack.questapp.model.*;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Random;
import java.util.TimeZone;

public class HomeFragment extends Fragment {
    private static final String[] QUOTES = {
            "\"Small steps every day add up to big change.\"",
            "\"Discipline is choosing what you want most over what you want now.\"",
            "\"You don't have to be perfect, just consistent.\"",
            "\"Level up one quest at a time.\"",
            "\"Progress, not perfection.\"",
            "\"Every quest you finish is a vote for who you want to become.\"",
            "\"Rest if you must, but don't quit.\"",
            "\"Start where you are, use what you have, do what you can.\"",
            "\"Your streak is built one ordinary day at a time.\"",
            "\"Tiny habits, mighty alpaca.\""
    };
    private View root;

    // Daily quote selection without repetition.
    private static final int NO_REPEAT_DAYS = 7;

    private static int quoteIndexForToday(Context ctx) {
        long now = System.currentTimeMillis();
        long today = (now + TimeZone.getDefault().getOffset(now)) / 86400000L;
        SharedPreferences prefs = ctx.getSharedPreferences("alpatack_quotes", Context.MODE_PRIVATE);

        long[] days = new long[NO_REPEAT_DAYS + 2];
        int[] idx = new int[NO_REPEAT_DAYS + 2];
        int n = 0;
        String saved = prefs.getString("history", "");
        if (!saved.isEmpty()) {
            for (String part : saved.split(",")) {
                String[] kv = part.split(":");
                if (kv.length != 2 || n >= days.length) continue;
                try {
                    long d = Long.parseLong(kv[0]);
                    int i = Integer.parseInt(kv[1]);
                    if (d >= today - NO_REPEAT_DAYS && i >= 0 && i < QUOTES.length) { days[n] = d; idx[n] = i; n++; }
                } catch (NumberFormatException ignored) { }
            }
        }
        for (int k = 0; k < n; k++) if (days[k] == today) return idx[k];

        // Avoid recently shown quotes
        ArrayList<Integer> allowed = new ArrayList<>();
        for (int q = 0; q < QUOTES.length; q++) {
            boolean recent = false;
            for (int k = 0; k < n; k++) if (idx[k] == q) recent = true;
            if (!recent) allowed.add(q);
        }
        int pick;
        if (!allowed.isEmpty()) {
            pick = allowed.get(new Random().nextInt(allowed.size()));
        } else {
            pick = idx[0]; long oldest = days[0];
            for (int k = 1; k < n; k++) if (days[k] < oldest) { oldest = days[k]; pick = idx[k]; }
        }

        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < n; k++) sb.append(days[k]).append(':').append(idx[k]).append(',');
        sb.append(today).append(':').append(pick);
        prefs.edit().putString("history", sb.toString()).apply();
        return pick;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup c, @Nullable Bundle b) {
        root = inflater.inflate(R.layout.fragment_home, c, false);
        return root;
    }

    @Override
    public void onResume() {
        super.onResume();
        AppState s = AppState.get(requireContext());
        Player p = s.player;
        Ui.loadAvatar(requireContext(), root.findViewById(R.id.ivAvatar));
        ((TextView) root.findViewById(R.id.tvName)).setText(s.fullName.isEmpty() ? s.username : s.fullName);
        ((TextView) root.findViewById(R.id.tvUser)).setText("@" + s.username);
        ((TextView) root.findViewById(R.id.tvLvl)).setText(String.format("LVL %02d", p.getLevel()));
        ((TextView) root.findViewById(R.id.tvTotal)).setText(p.getTotalExp() + " XP");
        ProgressBar bar = root.findViewById(R.id.bar);
        bar.setMax(p.getMaxExp());
        bar.setProgress(p.getCurrentExp());
        ((TextView) root.findViewById(R.id.tvBarLeft)).setText(p.getCurrentExp() + "/" + p.getMaxExp());
        ((TextView) root.findViewById(R.id.tvNext)).setText(String.format("Next Level: LVL %02d", p.getLevel() + 1));


        String[] labels = {"PHYSICAL: ", "MENTAL: ", "SOCIAL: ", "SPIRITUAL: ", "DISCIPLINE: "};
        String[] cats = {"physical", "mental", "social", "spiritual", "discipline"};
        LinearLayout list = root.findViewById(R.id.llStatus);
        list.removeAllViews();
        for (int i = 0; i < 5; i++) {
            View row = getLayoutInflater().inflate(R.layout.item_status, list, false);
            ((ImageView) row.findViewById(R.id.ivIcon)).setImageResource(Ui.catIcon(cats[i]));
            String status = "Level " + p.getCategoryLevel(i);
            ((TextView) row.findViewById(R.id.tvText)).setText(Ui.boldLabel(labels[i], status));
            ProgressBar barCat = row.findViewById(R.id.barCat);
            barCat.setMax(p.getCategoryMaxExp(i));
            barCat.setProgress(p.getCategoryCurrentExp(i));
            list.addView(row);
        }
        ((TextView) root.findViewById(R.id.tvQuote)).setText(QUOTES[quoteIndexForToday(requireContext())]);
        Ui.cardShadows(root);
    }
}
