package com.bettracker.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    private TextView tvBalance, tvLevel;
    private RecyclerView recyclerEvents;
    private Button btnFootball, btnBasketball, btnTennis, btnHockey, btnMMA, btnEsports;

    private int balance = 10000;
    private int level = 1;
    private int experience = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Привязка элементов
        tvBalance = findViewById(R.id.tvBalance);
        tvLevel = findViewById(R.id.tvLevel);
        recyclerEvents = findViewById(R.id.recyclerEvents);

        btnFootball = findViewById(R.id.btnFootball);
        btnBasketball = findViewById(R.id.btnBasketball);
        btnTennis = findViewById(R.id.btnTennis);
        btnHockey = findViewById(R.id.btnHockey);
        btnMMA = findViewById(R.id.btnMMA);
        btnEsports = findViewById(R.id.btnEsports);

        // Настройка списка
        recyclerEvents.setLayoutManager(new LinearLayoutManager(this));

        // Обновить интерфейс
        updateUI();

        // Загрузить события по умолчанию (футбол)
        loadFootballEvents();

        // Обработчики категорий
        btnFootball.setOnClickListener(v -> loadFootballEvents());
        btnBasketball.setOnClickListener(v -> loadBasketballEvents());
        btnTennis.setOnClickListener(v -> loadTennisEvents());
        btnHockey.setOnClickListener(v -> loadHockeyEvents());
        btnMMA.setOnClickListener(v -> loadMMAEvents());
        btnEsports.setOnClickListener(v -> loadEsportsEvents());
    }

    private void updateUI() {
        tvBalance.setText("Баланс: " + balance + " ₽");
        String[] titles = {"Новичок", "Любитель", "Опытный", "Профи", "Мастер", "Легенда"};
        int titleIndex = Math.min(level - 1, titles.length - 1);
        tvLevel.setText("Уровень " + level + " — " + titles[titleIndex]);
    }

    public void addExperience(int xp) {
        experience += xp;
        if (experience >= level * 100) {
            level++;
            experience = 0;
            Toast.makeText(this, "🎉 Новый уровень: " + level, Toast.LENGTH_LONG).show();
        }
        updateUI();
    }

    public void placeBet(double amount) {
        if (amount <= balance) {
            balance -= amount;
            addExperience(10);
            Toast.makeText(this, "Ставка принята: " + amount + " ₽", Toast.LENGTH_SHORT).show();
            updateUI();
        } else {
            Toast.makeText(this, "❌ Недостаточно средств!", Toast.LENGTH_SHORT).show();
        }
    }

    private void loadFootballEvents() {
        EventAdapter adapter = new EventAdapter(EventData.getFootballEvents(), this);
        recyclerEvents.setAdapter(adapter);
    }

    private void loadBasketballEvents() {
        EventAdapter adapter = new EventAdapter(EventData.getBasketballEvents(), this);
        recyclerEvents.setAdapter(adapter);
    }

    private void loadTennisEvents() {
        EventAdapter adapter = new EventAdapter(EventData.getTennisEvents(), this);
        recyclerEvents.setAdapter(adapter);
    }

    private void loadHockeyEvents() {
        EventAdapter adapter = new EventAdapter(EventData.getHockeyEvents(), this);
        recyclerEvents.setAdapter(adapter);
    }

    private void loadMMAEvents() {
        EventAdapter adapter = new EventAdapter(EventData.getMMAEvents(), this);
        recyclerEvents.setAdapter(adapter);
    }

    private void loadEsportsEvents() {
        EventAdapter adapter = new EventAdapter(EventData.getEsportsEvents(), this);
        recyclerEvents.setAdapter(adapter);
    }
}
