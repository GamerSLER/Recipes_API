package com.gamersler.recipes_api.recipes_recycler;

public class RecipesModel {
    public String recipeName;
    public String recipeImgUrl;

    public RecipesModel (String recipeName, String recipeImgUrl){
        this.recipeName = recipeName;
        this.recipeImgUrl = recipeImgUrl;
    }

    public String getRecipeName() {
        return recipeName;
    }

    public String getRecipeImgUrl() {
        return recipeImgUrl;
    }

    public void setRecipeName(String recipeName) {
        this.recipeName = recipeName;
    }
}
