package com.bettracker.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MyBetsActivity extends AppCompatActivity implements BetAdapter.OnBetActionListener {

    private RecyclerView recyclerBets;
    private TextView tvBetsCount, tvEmpty;
    private Button btnFilterAll, btnFilterPending, btnFilterWin, btnFilterLoss;
    private BetAdapter adapter;
    private BetStorage storage;
    private List<Bet> allBets;
    private String currentFilter = "all";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_bets);

        storage = new BetStorage(this);
        allBets = storage.loadBets();

        recyclerBets = findViewById(R.id.recyclerBets);
        tvBetsCount = findViewById(R.id.tvBetsCount);
        tvEmpty = findViewById(R.id.tvEmpty);
        btnFilterAll = findViewById(R.id.btnFilterAll);
        btnFilterPending = findViewById(R.id.btnFilterPending);
        btnFilterWin = findViewById(R.id.btnFilterWin);
        btnFilterLoss = findViewById(R.id.btnFilterLoss);

        recyclerBets.setLayoutManager(new LinearLayoutManager(this));

        setupFilters();
        applyFilter("all");
    }

    private void setupFilters() {
        btnFilterAll.setOnClickListener(v -> applyFilter("all"));
        btnFilterPending.setOnClickListener(v -> applyFilter("pending"));
        btnFilterWin.setOnClickListener(v -> applyFilter("win"));
        btnFilterLoss.setOnClickListener(v -> applyFilter("loss"));
    }

    private void applyFilter(String filter) {
        currentFilter = filter;
        List<Bet> filtered = new ArrayList<>();

        for (Bet bet : allBets) {
            if ("all".equals(filter)) {
                filtered.add(bet);
            } else if ("pending".equals(filter) && "pending".equals(bet.getStatus())) {
                filtered.add(bet);
            } else if ("win".equals(filter) && "win".equals(bet.getStatus())) {
                filtered.add(bet);
            } else if ("loss".equals(filter) && "loss".equals(bet.getStatus())) {
                filtered.add(bet);
            }
        }

        adapter = new BetAdapter(filtered, this);
        recyclerBets.setAdapter(adapter);

        tvBetsCount.setText("Всего ставок: " + allBets.size());

        if (filtered.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            recyclerBets.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            recyclerBets.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onBetWin(Bet bet) {
        bet.setStatus("win");
        storage.updateBetStatus(bet.getId(), "win");
        allBets = storage.loadBets();
        applyFilter(currentFilter);
    }

    @Override
    public void onBetLoss(Bet bet) {
        bet.setStatus("loss");
        storage.updateBetStatus(bet.getId(), "loss");
        allBets = storage.loadBets();
        applyFilter(currentFilter);
    }
}
