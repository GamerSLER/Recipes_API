package com.gamersler.recipes_api.recipes_recycler;

import androidx.recyclerview.widget.RecyclerView;
import android.content.Context;
import android.view.ContentInfo;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.bumptech.glide.Glide;
import com.gamersler.recipes_api.R;
import com.gamersler.recipes_api.Recipes;

import java.util.ArrayList;


public class RecipesRecycler extends RecyclerView.Adapter<RecipesRecycler.RecipesViewHolder> {
    Context context;
    ArrayList<Recipes.Plates> recipesList;

    ArrayList<Recipes.Plates> platesList;


    public RecipesRecycler(Context context, ArrayList<Recipes.Plates> recipesList) {
        this.context = context;
        this.recipesList = recipesList;
    }


    public void filtrar(ArrayList<Recipes.Plates> recipesArrayList){
        this.platesList = recipesArrayList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RecipesViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(context);
        View view = inflater.inflate(R.layout.recipes_card, parent, false);
        return new RecipesViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipesViewHolder holder, int position) {
        Recipes.Plates plate = recipesList.get(position);

        holder.tvNombre.setText(plate.plate_name);

        Glide.with(context)
                .load(plate.plate_img)
                .placeholder(R.drawable.ic_launcher_foreground)
                .centerCrop()
                .into(holder.imgReceta);
    }


    @Override
    public int getItemCount() {
        return recipesList.size();
    }

    public static class RecipesViewHolder extends RecyclerView.ViewHolder {
        ImageView imgReceta;
        TextView tvNombre;
        TextView tvExtra;

        public RecipesViewHolder(View itemView) {
            super(itemView);
            imgReceta = itemView.findViewById(R.id.imgReceta);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvExtra = itemView.findViewById(R.id.tvExtra);
        }
    }
}