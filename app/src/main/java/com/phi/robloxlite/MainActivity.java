
package com.phi.robloxlite;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.net.Uri;
import android.provider.Settings;
import android.widget.*;
import android.view.View;
import java.util.Locale;

public class MainActivity extends Activity {

    private final int BG = Color.rgb(12,22,40);
    private final int PANEL = Color.rgb(25,43,69);
    private final int BLUE = Color.rgb(39,115,230);

    private TextView ramText;
    private TextView storageText;

    private int dp(int value) {
        return (int)(value * getResources()
            .getDisplayMetrics().density);
    }

    private TextView makeText(String value, int size, int color) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        return t;
    }

    private LinearLayout makeCard() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(16),dp(14),dp(16),dp(14));
        card.setBackgroundColor(PANEL);
        return card;
    }

    private Button makeButton(String label) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextColor(Color.WHITE);
        b.setBackgroundTintList(
            android.content.res.ColorStateList.valueOf(BLUE)
        );
        return b;
    }

    private void gap(LinearLayout layout, int height) {
        View v = new View(this);
        layout.addView(v,
            new LinearLayout.LayoutParams(1,dp(height)));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        createDashboard();
        refreshInfo();
    }

    private void createDashboard() {

        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(BG);

        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(18),dp(22),dp(18),dp(24));

        scroll.addView(page);

        page.addView(makeText(
            "ROBLOX LITE",26,Color.WHITE));

        page.addView(makeText(
            "COMPANION VERSION 1.0.0",11,
            Color.LTGRAY));

        gap(page,20);

        LinearLayout hero = makeCard();

        hero.addView(makeText(
            "PLAY SMARTER",22,Color.WHITE));

        gap(hero,8);

        hero.addView(makeText(
            "Lightweight Roblox Companion",14,
            Color.LTGRAY));

        gap(hero,16);

        Button launch = makeButton(
            "OPEN OFFICIAL ROBLOX");

        launch.setOnClickListener(v -> launchRoblox());

        hero.addView(launch);
        page.addView(hero);

        gap(page,14);

        LinearLayout device = makeCard();

        device.addView(makeText(
            "DEVICE PROFILE",14,Color.LTGRAY));

        gap(device,12);

        device.addView(makeText(
            Build.MANUFACTURER + " " + Build.MODEL,
            18,Color.WHITE));

        ramText = makeText(
            "RAM: Loading...",14,Color.WHITE);

        gap(device,10);
        device.addView(ramText);

        storageText = makeText(
            "Storage: Loading...",14,Color.WHITE);

        gap(device,8);
        device.addView(storageText);

        Button refresh = makeButton("REFRESH DEVICE INFO");

        refresh.setOnClickListener(v -> refreshInfo());

        gap(device,12);
        device.addView(refresh);

        page.addView(device);

        gap(page,14);

        LinearLayout settings = makeCard();

        settings.addView(makeText(
            "PERFORMANCE GUIDE",14,Color.LTGRAY));

        gap(settings,10);

        settings.addView(makeText(
            "Graphics Mode: Manual\n" +
            "Graphics Quality: 2 - 4\n" +
            "Close unnecessary background apps\n" +
            "Avoid playing while the device is hot",
            14,Color.WHITE));

        gap(settings,12);

        Button guide = makeButton("VIEW GUIDE");

        guide.setOnClickListener(v -> showGuide());

        settings.addView(guide);
        page.addView(settings);

        gap(page,14);

        LinearLayout tools = makeCard();

        tools.addView(makeText(
            "ANDROID TOOLS",14,Color.LTGRAY));

        gap(tools,10);

        Button battery = makeButton(
            "BATTERY SETTINGS");

        battery.setOnClickListener(v ->
            openSettings(Settings.ACTION_SETTINGS));

        tools.addView(battery);

        gap(tools,8);

        Button storage = makeButton(
            "STORAGE SETTINGS");

        storage.setOnClickListener(v ->
            openSettings(Settings.ACTION_INTERNAL_STORAGE_SETTINGS));

        tools.addView(storage);

        page.addView(tools);

        setContentView(scroll);
    }

    private void launchRoblox() {

        try {

            Intent intent =
                getPackageManager()
                .getLaunchIntentForPackage(
                    "com.roblox.client");

            if (intent != null) {

                startActivity(intent);

            } else {

                new AlertDialog.Builder(this)
                    .setTitle("Roblox not found")
                    .setMessage(
                        "Please install official Roblox first.")
                    .setPositiveButton("Google Play",
                        (dialog, which) -> {

                            Intent store = new Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse(
                                "https://play.google.com/store/apps/details?id=com.roblox.client"));

                            startActivity(store);
                        })
                    .setNegativeButton("Close",null)
                    .show();
            }

        } catch(Exception e) {

            Toast.makeText(this,
                "Cannot launch Roblox",
                Toast.LENGTH_LONG).show();
        }
    }

    private void refreshInfo() {

        ActivityManager manager =
            (ActivityManager)getSystemService(
                ACTIVITY_SERVICE);

        ActivityManager.MemoryInfo info =
            new ActivityManager.MemoryInfo();

        manager.getMemoryInfo(info);

        double total = info.totalMem /
            1073741824.0;

        double available = info.availMem /
            1073741824.0;

        ramText.setText(String.format(
            Locale.US,
            "RAM: %.1f GB | Available: %.1f GB",
            total,available));

        StatFs stat = new StatFs(
            Environment.getDataDirectory().getPath());

        double free = stat.getAvailableBytes() /
            1073741824.0;

        storageText.setText(String.format(
            Locale.US,
            "Free Storage: %.1f GB",free));
    }

    private void showGuide() {

        new AlertDialog.Builder(this)
            .setTitle("Performance Guide")
            .setMessage(
                "1. Open Roblox Settings\n" +
                "2. Graphics Mode: Manual\n" +
                "3. Graphics Quality: 2-4\n" +
                "4. Close background apps\n" +
                "5. Avoid overheating")
            .setPositiveButton("OK",null)
            .show();
    }

    private void openSettings(String action) {

        try {
            startActivity(new Intent(action));
        } catch(Exception e) {
            startActivity(new Intent(
                Settings.ACTION_SETTINGS));
        }
    }
}
