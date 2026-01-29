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
    ArrayList<RecipesModel> recipesModels;
    ArrayList<Recipes.Plates> platesList;


    public RecipesRecycler(Context context, ArrayList<RecipesModel> recipesModels){
        this.context = context;
        this.recipesModels = recipesModels;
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
        holder.tvNombre.setText(recipesModels.get(position).getRecipeName());

        String url = recipesModels.get(position).getRecipeImgUrl();

        Glide.with(context)
                .load(url)
                .centerCrop()
                .into(holder.imgReceta);
    }

    @Override
    public int getItemCount() {
        return recipesModels.size();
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