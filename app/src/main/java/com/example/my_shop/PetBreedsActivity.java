package com.example.my_shop;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PetBreedsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pet_breeds);

        RecyclerView recyclerView = findViewById(R.id.rv_pet_breeds);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        List<String> petBreedNames = Arrays.asList("Cat", "Dog", "Fish", "Lovebirds", "Dove", "Sugarglider");
        List<PetBreed> petBreeds = new ArrayList<>();
        for (String name : petBreedNames) {
            petBreeds.add(new PetBreed(name, 0, 0.0));
        }

        PetBreedsAdapter adapter = new PetBreedsAdapter(petBreeds, false);
        recyclerView.setAdapter(adapter);
    }
}
