package com.fixedmatchpro.app;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ScrollView;

public class MainActivity extends Activity {
    private int red = Color.rgb(230, 35, 45);
    private int white = Color.WHITE;
    private int muted = Color.rgb(190, 190, 198);

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(12,12,14));
        getWindow().setNavigationBarColor(Color.rgb(12,12,14));
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(22, 28, 22, 24);
        page.setBackgroundColor(Color.rgb(12,12,14));

        TextView brand = text("FIXED MATCH PRO", 27, red, true);
        brand.setGravity(Gravity.CENTER);
        page.addView(brand);
        TextView tagline = text("FOOTBALL • FIXTURES • LIVE SCORES", 12, muted, true);
        tagline.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(-1, -2);
        tp.setMargins(0, 8, 0, 28);
        page.addView(tagline, tp);

        page.addView(section("TODAY'S MATCHES", "Fixtures and live scores will appear here when a verified football data service is connected."));
        page.addView(section("MATCH ANALYSIS", "View team form, head-to-head records and match statistics. Predictions are estimates, not guarantees."));
        page.addView(section("MEMBERSHIP", "Free access is available. Premium features and secure subscription payments will be added after payment setup."));
        page.addView(section("IMPORTANT", "No match is guaranteed to be fixed. Always check information and bet responsibly."));

        TextView footer = text("FIXED MATCH PRO  •  VERSION 1.0", 11, muted, false);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams fp = new LinearLayout.LayoutParams(-1, -2);
        fp.setMargins(0, 22, 0, 0);
        page.addView(footer, fp);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(page);
        setContentView(scroll);
    }

    private LinearLayout section(String heading, String body) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(18, 18, 18, 18);
        card.setBackgroundColor(Color.rgb(28,28,32));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -2);
        lp.setMargins(0, 0, 0, 14);
        TextView h = text(heading, 16, red, true);
        TextView b = text(body, 14, white, false);
        b.setPadding(0, 9, 0, 0);
        card.addView(h); card.addView(b);
        card.setLayoutParams(lp);
        return card;
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView v = new TextView(this);
        v.setText(value);
        v.setTextSize(size);
        v.setTextColor(color);
        if (bold) v.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return v;
    }
}
