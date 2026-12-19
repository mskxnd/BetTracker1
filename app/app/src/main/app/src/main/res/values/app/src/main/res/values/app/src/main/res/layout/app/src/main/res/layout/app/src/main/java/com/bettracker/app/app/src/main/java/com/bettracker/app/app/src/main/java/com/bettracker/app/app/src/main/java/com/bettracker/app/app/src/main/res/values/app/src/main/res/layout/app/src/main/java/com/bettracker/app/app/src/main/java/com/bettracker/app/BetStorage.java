package com.bettracker.app;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class BetStorage {

    private static final String PREF_NAME = "bet_tracker_prefs";
    private static final String KEY_BETS = "saved_bets";
    private static final String KEY_BALANCE = "user_balance";
    private static final String KEY_LEVEL = "user_level";
    private static final String KEY_XP = "user_xp";

    private SharedPreferences prefs;
    private Gson gson;

    public BetStorage(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    // Сохранить список ставок
    public void saveBets(List<Bet> bets) {
        String json = gson.toJson(bets);
        prefs.edit().putString(KEY_BETS, json).apply();
    }

    // Загрузить список ставок
    public List<Bet> loadBets() {
        String json = prefs.getString(KEY_BETS, null);
        if (json == null) return new ArrayList<>();
        Type type = new TypeToken<List<Bet>>() {}.getType();
        return gson.fromJson(json, type);
    }

    // Добавить одну ставку
    public void addBet(Bet bet) {
        List<Bet> bets = loadBets();
        bets.add(0, bet);
        saveBets(bets);
    }

    // Удалить ставку
    public void removeBet(String betId) {
        List<Bet> bets = loadBets();
        bets.removeIf(b -> b.getId().equals(betId));
        saveBets(bets);
    }

    // Обновить статус ставки
    public void updateBetStatus(String betId, String newStatus) {
        List<Bet> bets = loadBets();
        for (Bet b : bets) {
            if (b.getId().equals(betId)) {
                b.setStatus(newStatus);
                break;
            }
        }
        saveBets(bets);
    }

    // Сохранить баланс
    public void saveBalance(double balance) {
        prefs.edit().putFloat(KEY_BALANCE, (float) balance).apply();
    }

    // Загрузить баланс
    public double loadBalance() {
        return prefs.getFloat(KEY_BALANCE, 10000f);
    }

    // Сохранить уровень
    public void saveLevel(int level) {
        prefs.edit().putInt(KEY_LEVEL, level).apply();
    }

    // Загрузить уровень
    public int loadLevel() {
        return prefs.getInt(KEY_LEVEL, 1);
    }

    // Сохранить опыт
    public void saveXP(int xp) {
        prefs.edit().putInt(KEY_XP, xp).apply();
    }

    // Загрузить опыт
    public int loadXP() {
        return prefs.getInt(KEY_XP, 0);
    }

    // Очистить все данные
    public void clearAll() {
        prefs.edit().clear().apply();
    }
}
