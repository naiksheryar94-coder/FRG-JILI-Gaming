package com.frgjili.gaming;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.*;
import android.graphics.drawable.GradientDrawable;
import java.util.*;

public class MainActivity extends Activity {
    private final int bg = Color.rgb(13, 16, 25), panel = Color.rgb(25, 30, 43);
    private final int gold = Color.rgb(239, 185, 66), white = Color.WHITE;
    private LinearLayout content;
    private final String[] spribe = {"Aviator","Dice","Goal","Hi Lo","Hotline","Keno","Mines","Mini Roulette","Plinko","Balloon","Keno 80","Trader","Pilot Chicken","SPRIBE Aviator","Aviator Live"};
    private final String[] newCatalogue = {"Mahjong Ways","Mahjong Ways 2","Treasures of Aztec","Leprechaun Riches","Lucky Neko","Captain's Bounty","Queen of Bounty","Wild Bandito","Ways of the Qilin","Dragon Hatch","Double Fortune","The Great Icescape","Caishen Wins","Ganesha Fortune","Dreams of Macau","Fortune Ox","Wild Bounty Showdown","Prosperity Fortune Tree","Diner Delights","Egypt's Book of Mystery","Phoenix Rises","Wild Fireworks","Thai River Wonders","Bali Vacation"};
    private final String[] providers = {"JILIGAMING","SPRIBE","PGSOFT","PRAGMATICSLOTS","EVOLUTIONLIVE","CREEDROOMZ","EZUGI","JOKER","CQ9","HABANERO","PLAYTECH"};
    @Override public void onCreate(Bundle b) { super.onCreate(b); showHome(); }
    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable(); d.setColor(color); d.setCornerRadius(radius); return d;
    }
    private TextView text(String s, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD); return t;
    }
    private void base(String title) {
        ScrollView scroll = new ScrollView(this);
        LinearLayout outer = new LinearLayout(this); outer.setOrientation(1); outer.setPadding(20,24,20,24); outer.setBackgroundColor(bg);
        TextView brand = text("FRG  JILI GAMING", 23, gold, true); outer.addView(brand);
        TextView sub = text(title, 14, white, true); sub.setPadding(0,14,0,16); outer.addView(sub);
        content = outer; scroll.addView(outer); setContentView(scroll);
        LinearLayout nav = new LinearLayout(this); nav.setOrientation(0); nav.setGravity(Gravity.CENTER);
        String[] tabs = {"HOME","SPRIBE","PROVIDERS"};
        for (String tab: tabs) { Button bt = new Button(this); bt.setText(tab); bt.setTextSize(10); bt.setOnClickListener(v -> {
            if(tab.equals("HOME")) showHome(); else if(tab.equals("SPRIBE")) showSpribe(); else showProviders();
        }); nav.addView(bt, new LinearLayout.LayoutParams(0, -2, 1)); }
        outer.addView(nav);
    }
    private void card(String name, String detail) {
        LinearLayout c = new LinearLayout(this); c.setOrientation(1); c.setPadding(16,14,16,14); c.setBackground(shape(panel,18));
        TextView n = text(name,17,gold,true); c.addView(n);
        TextView d = text(detail,12,white,false); d.setPadding(0,5,0,0); c.addView(d);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1,-2); lp.setMargins(0,8,0,8); content.addView(c,lp);
    }
    private void showHome() {
        base("GAME LOBBY");
        card("Welcome", "Provider catalogue prototype • API credentials are not stored in this app.");
        card("JILI GAMES", "JILIGAMING provider identified. Provider-specific game list still needs confirmation.");
        card("NEW GAME CATALOGUE", "24 titles received. The response did not include a provider field, so provider attribution must be verified.");
        card("SPRIBE", "15 games received from your API response.");
        card("Launch integration", "Game launch must be requested through your secure backend. No live launch URL or tokens are embedded.");
        Button b = new Button(this); b.setText("Browse SPRIBE Games"); b.setOnClickListener(v -> showSpribe()); content.addView(b);
    }
    private void showSpribe() {
        base("SPRIBE • 15 GAMES");
        for (String g: spribe) card(g, "SPRIBE  •  Game ID and image are available in the supplied API response.");
        card("Launch unavailable in prototype", "Connect a server-side launch endpoint before enabling game launch.");
        Button more = new Button(this); more.setText("Browse 24 newly received titles"); more.setOnClickListener(v -> showNewCatalogue()); content.addView(more);
    }
    private void showNewCatalogue() {
        base("NEW CATALOGUE • 24 TITLES");
        card("Provider not confirmed", "Your response contains game names and UIDs but no provider field. These titles are shown separately until the API request parameter/provider is confirmed.");
        for (String g: newCatalogue) card(g, "Slot • status 1 in supplied response");
    }
    private void showProviders() {
        base("PROVIDERS");
        card("JILIGAMING", "Primary requested provider • game catalogue pending.");
        for (String p: providers) if(!p.equals("JILIGAMING")) card(p, "Provider listed in your API catalogue.");
    }
}
