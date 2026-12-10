package com.example.domacenaloge;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class HomeworkAdapter extends RecyclerView.Adapter<HomeworkAdapter.ViewHolder> {

    private final ArrayList<Homework> homeworks;

    public HomeworkAdapter(ArrayList<Homework> homeworks) {
        this.homeworks = homeworks;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_homework, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Homework homework = homeworks.get(position);

        holder.tvSubject.setText(homework.subject);
        holder.tvDate.setText("Rok: " + homework.getDate() + "   Pomembnost: " + homework.priority);

        if (homework.done) {
            holder.tvTitle.setText("✔ " + homework.title);
        } else {
            holder.tvTitle.setText(homework.title);
        }

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), DetailActivity.class);
            intent.putExtra("position", holder.getBindingAdapterPosition());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return homeworks.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvSubject;
        TextView tvTitle;
        TextView tvDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSubject = itemView.findViewById(R.id.tvSubject);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDate = itemView.findViewById(R.id.tvDate);
        }
    }
}
