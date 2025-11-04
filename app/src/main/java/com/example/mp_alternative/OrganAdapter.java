package com.example.mp_alternative;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

public class OrganAdapter extends RecyclerView.Adapter<OrganAdapter.OrganViewHolder> {

    private final Context context;
    private final int[] imageRes;
    private final String[] texts;

    public OrganAdapter(Context context, int[] imageRes, String[] texts) {
        this.context = context;
        this.imageRes = imageRes;
        this.texts = texts;
    }

    @NonNull
    @Override
    public OrganViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_organ, parent, false);
        return new OrganViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrganViewHolder holder, int position) {
        Glide.with(context).load(imageRes[position]).into(holder.imageView);
        holder.textView.setText(texts[position]);
    }

    @Override
    public int getItemCount() {
        return texts.length;
    }

    public static class OrganViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView textView;

        public OrganViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.organImage);
            textView = itemView.findViewById(R.id.organText);
        }
    }
}
