package com.alpatack.questapp.ui;

import com.alpatack.questapp.R;
import com.alpatack.questapp.data.AppState;
import com.alpatack.questapp.model.*;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class ProfileFragment extends Fragment {
    private View root;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup c, @Nullable Bundle b) {
        root = inflater.inflate(R.layout.fragment_profile, c, false);
        root.findViewById(R.id.ivAvatar).setOnClickListener(v -> showAvatarOverlay());
        root.findViewById(R.id.btnSettings).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), SettingsActivity.class)));
        TextView viewMore = root.findViewById(R.id.btnViewMore);
        viewMore.setPaintFlags(viewMore.getPaintFlags() | Paint.UNDERLINE_TEXT_FLAG);
        // Open badges dialog.
        root.findViewById(R.id.cardBadges).setOnClickListener(v -> showBadgesDialog());
        return root;
    }

    @Override
    public void onResume() {
        super.onResume();
        bind();
    }

    private void bind() {
        AppState s = AppState.get(requireContext());
        Player p = s.player;
        Ui.loadAvatar(requireContext(), root.findViewById(R.id.ivAvatar));
        ((TextView) root.findViewById(R.id.tvName)).setText(s.fullName.isEmpty() ? s.username : s.fullName);
        ((TextView) root.findViewById(R.id.tvUser)).setText("@" + s.username);
        ((TextView) root.findViewById(R.id.tvBirthday)).setText(Ui.boldLabel("Birthday\n", s.birthday.isEmpty() ? "Not set" : s.birthday));
        ((TextView) root.findViewById(R.id.tvAddress)).setText(Ui.boldLabel("Address\n", s.address.isEmpty() ? "Not set" : s.address));
        ((TextView) root.findViewById(R.id.tvJoined)).setText(Ui.boldLabel("Joined\n", s.joined));
        // Level display
        ((TextView) root.findViewById(R.id.tvLvlNum)).setText(String.format("%02d", p.getLevel()));
        ((TextView) root.findViewById(R.id.tvTotal)).setText(p.getTotalExp() + " XP");
        ((TextView) root.findViewById(R.id.tvToNext)).setText(
                p.getCurrentExp() + "/" + p.getMaxExp() + " XP to LVL " + (p.getLevel() + 1));
        ((RingProgressView) root.findViewById(R.id.ring)).setProgress(p.getCurrentExp(), p.getMaxExp());
        int streak = p.getDailyStreak();
        ((TextView) root.findViewById(R.id.tvStreak)).setText(streak + (streak == 1 ? " Day Streak" : " Days Streak"));

        bindBadgeCard(s);
    }

    // First 6 badges
    private void bindBadgeCard(AppState s) {
        LinearLayout grid = root.findViewById(R.id.llBadgeGrid);
        grid.removeAllViews();
        int size = 30;
        LinearLayout row = null;
        for (int i = 0; i < 6; i++) {
            if (i % 3 == 0) {
                row = new LinearLayout(requireContext());
                row.setGravity(Gravity.CENTER_HORIZONTAL);
                grid.addView(row, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            }
            BadgeUi.Slot slot = BadgeUi.SLOTS[i];
            View badge = BadgeUi.makeView(requireContext(), slot, BadgeUi.isUnlocked(s, slot), size);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(Ui.dp(requireContext(), size), Ui.dp(requireContext(), size));
            int m = Ui.dp(requireContext(), 5);
            lp.setMargins(m, m, m, m);
            row.addView(badge, lp);
        }
    }

    // Badges popup
    private void showBadgesDialog() {
        AppState s = AppState.get(requireContext());
        View v = getLayoutInflater().inflate(R.layout.dialog_badges, null);
        Dialog d = Ui.dialog(requireContext(), v);
        LinearLayout all = v.findViewById(R.id.llBadgeAll);
        int size = 44;
        LinearLayout row = null;
        for (int i = 0; i < BadgeUi.SLOTS.length; i++) {
            if (i % 4 == 0) {
                row = new LinearLayout(requireContext());
                all.addView(row, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            }
            BadgeUi.Slot slot = BadgeUi.SLOTS[i];
            boolean unlocked = BadgeUi.isUnlocked(s, slot);
            View badge = BadgeUi.makeView(requireContext(), slot, unlocked, size);

            FrameLayout cell = new FrameLayout(requireContext());
            cell.addView(badge, new FrameLayout.LayoutParams(Ui.dp(requireContext(), size), Ui.dp(requireContext(), size), Gravity.CENTER));
            LinearLayout.LayoutParams cl = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            int m = Ui.dp(requireContext(), 9);
            cl.setMargins(0, m, 0, m);
            row.addView(cell, cl);

            Achievement a = BadgeUi.find(s, slot);
            if (a != null) {
                cell.setOnClickListener(x -> Toast.makeText(requireContext(),
                        a.getTitle() + (a.isClaimed() ? " (claimed)" : a.isUnlocked() ? " (claim it on the Achievements page)" : " (locked)") + "\n" + a.getDescription(),
                        Toast.LENGTH_SHORT).show());
            }
        }
        v.findViewById(R.id.btnExit).setOnClickListener(x -> d.dismiss());
        d.show();
    }

    private void showAvatarOverlay() {
        Dialog d = new Dialog(requireContext());
        d.requestWindowFeature(Window.FEATURE_NO_TITLE);

        FrameLayout container = new FrameLayout(requireContext());
        container.setLayoutParams(new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        ImageView preview = new ImageView(requireContext());
        int size = Ui.dp(requireContext(), 260);
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(size, size);
        params.gravity = Gravity.CENTER;
        preview.setLayoutParams(params);

        Ui.loadAvatar(requireContext(), preview);
        container.addView(preview);

        d.setContentView(container);
        if (d.getWindow() != null) {
            d.getWindow().setBackgroundDrawable(new ColorDrawable(Color.parseColor("#B3000000")));
            d.getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        }
        d.setCanceledOnTouchOutside(true);
        container.setOnClickListener(v -> d.dismiss());
        preview.setOnClickListener(v -> d.dismiss());
        d.show();
    }
}
