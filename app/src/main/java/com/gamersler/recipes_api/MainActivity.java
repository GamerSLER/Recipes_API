package com.gamersler.recipes_api;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.gamersler.recipes_api.api_handler.ApiClient;
import com.gamersler.recipes_api.api_handler.ApiInterface;
import com.gamersler.recipes_api.recipes_recycler.RecipesRecycler;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    RecipesRecycler adaptador;
    ArrayList<Recipes.Plates> recipesModels = new ArrayList<Recipes.Plates>();
    ApiInterface apiInterface = ApiClient.getClient().create(ApiInterface.class);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        RecyclerView recipeRecycler = findViewById(R.id.recipeRecycle);
        recipeRecycler.setLayoutManager(new LinearLayoutManager(this));

        adaptador = new RecipesRecycler(this, recipesModels);
        recipeRecycler.setAdapter(adaptador);

        buscarRecetas("");

        TextInputEditText editText = findViewById(R.id.searchBar);
        editText.addTextChangedListener(new TextWatcher() {
            @Override
            public void afterTextChanged(Editable s) {
//                fillCoctails(recipeRecycler, s.toString());
                buscarRecetas(s.toString());
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
        });

    }
    private void buscarRecetas(String busqueda) {
        ApiInterface apiInterface = ApiClient.getClient().create(ApiInterface.class);
        Call<Recipes> call = apiInterface.searchRecipes(busqueda);
        call.enqueue(new Callback<Recipes>() {
            @Override
            public void onResponse(Call<Recipes> call, Response<Recipes> response) {
                if (response.isSuccessful() && response.body() != null) {
                    recipesModels.clear();
                    if (response.body().platesList != null) {
                        recipesModels.addAll(response.body().platesList);
                    }
                    adaptador.notifyDataSetChanged();
                }
            }
            @Override
            public void onFailure(Call<Recipes> call, Throwable t) {
            }
        });
    }
}

//    public void fillCoctails(RecyclerView coctailRecycler, @NonNull String search) {
//        if (search.length() >= 3) {
//            Call<Recipes> call = apiInterface.searchRecipes(search);
//            call.enqueue(new Callback<Recipes>() {
//                @Override
//                public void onResponse(Call<Recipes> call, Response<Recipes> response) {
//                    recipesModels.clear();
//
//                    Recipes plates = response.body();
//                    for (Recipes.Plates plate : plates.platesList) {
//                        RecipesModel recipesModel = new RecipesModel(plate.plate_name, plate.plate_img);
//                        recipesModels.add(recipesModel);
//                    }
//
//                    int numberOfColums = 1;
//                    coctailRecycler.setLayoutManager(new GridLayoutManager(getApplicationContext(), numberOfColums));
//                    adaptador = new RecipesRecycler(getApplicationContext(), recipesModels);
//                    coctailRecycler.setAdapter(adaptador);
//                }
//
//                @Override
//                public void onFailure(Call<Recipes> call, Throwable t) {
//                    Log.d("CALL -> no funcionó", t.toString());
//                }
//            });
//        }
//    }
