package com.bettracker.app;

import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;

public class StatsActivity extends AppCompatActivity {

    private TextView tvTotalProfit, tvTotalBets, tvWinRate, tvWins, tvLosses;
    private TextView tvLevelTitle, tvXPText;
    private ProgressBar progressXP;
    private BetStorage storage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);

        storage = new BetStorage(this);

        tvTotalProfit = findViewById(R.id.tvTotalProfit);
        tvTotalBets = findViewById(R.id.tvTotalBets);
        tvWinRate = findViewById(R.id.tvWinRate);
        tvWins = findViewById(R.id.tvWins);
        tvLosses = findViewById(R.id.tvLosses);
        tvLevelTitle = findViewById(R.id.tvLevelTitle);
        tvXPText = findViewById(R.id.tvXPText);
        progressXP = findViewById(R.id.progressXP);

        calculateStats();
    }

    private void calculateStats() {
        List<Bet> bets = storage.loadBets();

        int total = bets.size();
        int wins = 0;
        int losses = 0;
        double totalProfit = 0;

        for (Bet bet : bets) {
            if ("win".equals(bet.getStatus())) {
                wins++;
                totalProfit += bet.getProfit();
            } else if ("loss".equals(bet.getStatus())) {
                losses++;
                totalProfit += bet.getProfit();
            }
        }

        // Общая прибыль
        String profitStr = (totalProfit >= 0 ? "+" : "") + String.format("%.0f", totalProfit) + " ₽";
        tvTotalProfit.setText(profitStr);
        if (totalProfit >= 0) {
            tvTotalProfit.setTextColor(0xFF4CAF50);
        } else {
            tvTotalProfit.setTextColor(0xFFF44336);
        }

        // Всего ставок
        tvTotalBets.setText(String.valueOf(total));

        // Процент побед
        int decided = wins + losses;
        int winRate = decided > 0 ? (wins * 100 / decided) : 0;
        tvWinRate.setText(winRate + "%");

        // Выигрыши / Проигрыши
        tvWins.setText(String.valueOf(wins));
        tvLosses.setText(String.valueOf(losses));

        // Уровень и опыт
        updateLevel(wins);
    }

    private void updateLevel(int wins) {
        int xp = storage.loadXP() + wins * 10;
        int level = storage.loadLevel();

        // Каждый уровень требует больше опыта
        int xpNeeded = level * 100;

        while (xp >= xpNeeded) {
            xp -= xpNeeded;
            level++;
            xpNeeded = level * 100;
        }

        storage.saveXP(xp);
        storage.saveLevel(level);

        // Отображение
        String levelName = getLevelName(level);
        tvLevelTitle.setText("Уровень " + level + " — " + levelName);
        tvXPText.setText("Опыт: " + xp + " / " + xpNeeded);
        progressXP.setMax(xpNeeded);
        progressXP.setProgress(xp);
    }

    private String getLevelName(int level) {
        if (level <= 2) return "Новичок";
        if (level <= 5) return "Любитель";
        if (level <= 10) return "Опытный";
        if (level <= 20) return "Профи";
        if (level <= 50) return "Эксперт";
        return "Легенда";
    }
}
