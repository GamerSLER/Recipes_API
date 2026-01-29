package com.gamersler.recipes_api;

import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

public class Recipes {
    @SerializedName("recipes")
    public List<Plates> platesList = new ArrayList<>();

    public static class Plates {
        @SerializedName("name")
        public String plate_name;

        @SerializedName("image")
        public String plate_img;

        @SerializedName("difficulty")
        public String plate_difficulty;

        @SerializedName("cuisine")
        public String plate_cuisine;
    }
}
