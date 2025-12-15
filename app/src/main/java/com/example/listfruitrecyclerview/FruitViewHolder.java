package com.example.listfruitrecyclerview;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

public class FruitViewHolder extends RecyclerView.ViewHolder {

    ImageView fruitImage;
    TextView fruitName;

    public FruitViewHolder(View itemView) {
        super(itemView);

        fruitImage = itemView.findViewById(R.id.fruitImage);
        fruitName = itemView.findViewById(R.id.fruitName);
    }
}
