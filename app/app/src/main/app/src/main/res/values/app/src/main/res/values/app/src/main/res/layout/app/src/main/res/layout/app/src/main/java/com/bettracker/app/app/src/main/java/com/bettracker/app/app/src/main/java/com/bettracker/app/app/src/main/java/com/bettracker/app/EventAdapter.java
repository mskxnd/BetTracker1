package com.bettracker.app;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder> {

    private List<Event> events;
    private MainActivity activity;

    public EventAdapter(List<Event> events, MainActivity activity) {
        this.events = events;
        this.activity = activity;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_event, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {
        Event event = events.get(position);

        holder.tvLeague.setText(event.getLeague());
        holder.tvTime.setText(event.getTime());
        holder.tvTeam1.setText(event.getTeam1());
        holder.tvTeam2.setText(event.getTeam2());

        // Кнопка П1
        if (holder.btnOdds1 != null) {
            holder.btnOdds1.setText("П1: " + event.getOdds1());
            holder.btnOdds1.setOnClickListener(v -> {
                Toast.makeText(activity,
                        "Выбран П1: " + event.getTeam1() + " | Коэф: " + event.getOdds1(),
                        Toast.LENGTH_SHORT).show();
                activity.addExperience(5);
            });
        }

        // Кнопка Х (ничья)
        if (event.getOddsX() > 0 && holder.btnOddsX != null) {
            holder.btnOddsX.setVisibility(View.VISIBLE);
            holder.btnOddsX.setText("Х: " + event.getOddsX());
            holder.btnOddsX.setOnClickListener(v -> {
                Toast.makeText(activity,
                        "Выбрана Ничья | Коэф: " + event.getOddsX(),
                        Toast.LENGTH_SHORT).show();
                activity.addExperience(5);
            });
        } else if (holder.btnOddsX != null) {
            holder.btnOddsX.setVisibility(View.GONE);
        }

        // Кнопка П2
        if (holder.btnOdds2 != null) {
            holder.btnOdds2.setText("П2: " + event.getOdds2());
            holder.btnOdds2.setOnClickListener(v -> {
                Toast.makeText(activity,
                        "Выбран П2: " + event.getTeam2() + " | Коэф: " + event.getOdds2(),
                        Toast.LENGTH_SHORT).show();
                activity.addExperience(5);
            });
        }
    }

    @Override
    public int getItemCount() {
        return events.size();
    }

    public static class EventViewHolder extends RecyclerView.ViewHolder {
        TextView tvLeague, tvTime, tvTeam1, tvTeam2;
        Button btnOdds1, btnOddsX, btnOdds2;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);
            tvLeague = itemView.findViewById(R.id.tvLeague);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvTeam1 = itemView.findViewById(R.id.tvTeam1);
            tvTeam2 = itemView.findViewById(R.id.tvTeam2);
            btnOdds1 = itemView.findViewById(R.id.btnOdds1);
            btnOddsX = itemView.findViewById(R.id.btnOddsX);
            btnOdds2 = itemView.findViewById(R.id.btnOdds2);
        }
    }
}
