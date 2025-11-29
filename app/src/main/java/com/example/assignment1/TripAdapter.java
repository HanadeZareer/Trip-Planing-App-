package com.example.assignment1;

import android.app.Activity;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class TripAdapter extends RecyclerView.Adapter<TripAdapter.MyViewHolder>{
    ArrayList<Trip> trips;

    public TripAdapter(ArrayList<Trip> trips) {
        trips = new ArrayList<>();
    }

    @NonNull
    @Override
    public TripAdapter.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        CardView cardView = (CardView)inflater.inflate(R.layout.trip_card, parent, false);
        return new TripAdapter.MyViewHolder(cardView);
    }

    @Override
    public void onBindViewHolder(@NonNull TripAdapter.MyViewHolder holder, int position) {
        Date date = trips.get(position).getDate();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd-YYYY", Locale.getDefault());
        holder.tvDest.setText(trips.get(position).getDest());
        holder.tvDate.setText(simpleDateFormat.format(date));
        holder.tvTime.setText(trips.get(position).getTime());
        holder.imageView.setImageResource(trips.get(position).getImg());

        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int pos = holder.getAdapterPosition();
                Intent intent = new Intent((Activity) holder.cardView.getContext(), AddTrip.class);
                Trip trip = trips.get(pos);

                if(pos != RecyclerView.NO_POSITION){
                    intent.putExtra("position", pos);
                    intent.putExtra("dest", trip.getDest());
                    intent.putExtra("date", trip.getDate().getTime());
                    intent.putExtra("time", trip.getTime());
                    intent.putExtra("img", trip.getImg());
                    intent.putExtra("edit", true);
                }

                ((Activity) holder.cardView.getContext()).startActivityForResult(intent, 200);

            }
        });
    }

    @Override
    public int getItemCount() {
        return trips.size();
    }

    public static class MyViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView tvDest, tvTime, tvDate;
        CardView cardView;

        public MyViewHolder(@NonNull  CardView cardView) {
            super(cardView);
            imageView = cardView.findViewById(R.id.imageView);
            tvDest = cardView.findViewById(R.id.tvDest);
            tvTime = cardView.findViewById(R.id.tvTime);
            tvDate = cardView.findViewById(R.id.tvDate);
            this.cardView =  cardView;
        }
    }
}
