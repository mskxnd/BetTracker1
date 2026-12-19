package com.bettracker.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BetAdapter extends RecyclerView.Adapter<BetAdapter.BetViewHolder> {

    private List<Bet> bets;
    private OnBetActionListener listener;

    public interface OnBetActionListener {
        void onBetWin(Bet bet);
        void onBetLoss(Bet bet);
    }

    public BetAdapter(List<Bet> bets, OnBetActionListener listener) {
        this.bets = bets;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_bet, parent, false);
        return new BetViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BetViewHolder holder, int position) {
        Bet bet = bets.get(position);

        holder.tvLeague.setText(bet.getLeague());
        holder.tvDate.setText(bet.getDate());
        holder.tvMatch.setText(bet.getTeam1() + " vs " + bet.getTeam2());
        holder.tvPick.setText("Выбор: " + bet.getSelectedOutcome());
        holder.tvOdds.setText("Коэф: " + bet.getOdds());
        holder.tvAmount.setText("Сумма: " + bet.getAmount() + " ₽");

        // Статус
        if ("win".equals(bet.getStatus())) {
            holder.tvStatus.setText("✅ ВЫИГРЫШ +" + bet.getProfit() + " ₽");
            holder.tvStatus.setTextColor(0xFF4CAF50);
            holder.btnWin.setVisibility(View.GONE);
            holder.btnLoss.setVisibility(View.GONE);
        } else if ("loss".equals(bet.getStatus())) {
            holder.tvStatus.setText("❌ ПРОИГРЫШ -" + bet.getAmount() + " ₽");
            holder.tvStatus.setTextColor(0xFFF44336);
            holder.btnWin.setVisibility(View.GONE);
            holder.btnLoss.setVisibility(View.GONE);
        } else {
            holder.tvStatus.setText("⏳ В ожидании");
            holder.tvStatus.setTextColor(0xFFFFC107);
            holder.btnWin.setVisibility(View.VISIBLE);
            holder.btnLoss.setVisibility(View.VISIBLE);
        }

        // Кнопки действий
        holder.btnWin.setOnClickListener(v -> {
            if (listener != null) listener.onBetWin(bet);
        });

        holder.btnLoss.setOnClickListener(v -> {
            if (listener != null) listener.onBetLoss(bet);
        });
    }

    @Override
    public int getItemCount() {
        return bets.size();
    }

    public static class BetViewHolder extends RecyclerView.ViewHolder {
        TextView tvLeague, tvDate, tvMatch, tvPick, tvOdds, tvAmount, tvStatus;
        Button btnWin, btnLoss;

        public BetViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLeague = itemView.findViewById(R.id.tvLeague);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvMatch = itemView.findViewById(R.id.tvMatch);
            tvPick = itemView.findViewById(R.id.tvPick);
            tvOdds = itemView.findViewById(R.id.tvOdds);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            tvStatus = itemView.findViewById(R.id.tvStatus);
            btnWin = itemView.findViewById(R.id.btnWin);
            btnLoss = itemView.findViewById(R.id.btnLoss);
        }
    }
}
