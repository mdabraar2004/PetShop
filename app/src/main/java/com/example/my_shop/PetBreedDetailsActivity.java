package com.example.my_shop;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PetBreedDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pet_breed_details);

        RecyclerView recyclerView = findViewById(R.id.rv_pet_breed_details);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        String petBreed = getIntent().getStringExtra("pet_breed");
        List<PetBreed> breedDetails = getBreedDetails(petBreed);

        PetBreedsAdapter adapter = new PetBreedsAdapter(breedDetails, true);
        recyclerView.setAdapter(adapter);
    }

    private List<PetBreed> getBreedDetails(String petBreed) {
        switch (petBreed) {
            case "Cat":
                return Arrays.asList(new PetBreed("Persian cat", 10, 5000.0), new PetBreed("Homely cat", 15, 2000.0), new PetBreed("British cat", 7, 8000.0));
            case "Dog":
                return Arrays.asList(new PetBreed("Doberman", 5, 12000.0), new PetBreed("German", 8, 15000.0), new PetBreed("Husky", 12, 20000.0), new PetBreed("Rajapalayam", 6, 10000.0));
            case "Sugarglider":
                return Arrays.asList(new PetBreed("Black and white", 4, 15000.0));
            case "Fish":
                return Arrays.asList(new PetBreed("Golden", 20, 100.0), new PetBreed("Tank cleaner", 25, 50.0), new PetBreed("Black molly", 30, 80.0), new PetBreed("Fighter", 15, 200.0));
            case "Lovebirds":
                return Arrays.asList(new PetBreed("White", 10, 500.0), new PetBreed("Multicolor", 18, 700.0), new PetBreed("Green and yellow", 22, 600.0));
            case "Dove":
                return Arrays.asList(new PetBreed("Wilddove", 9, 300.0), new PetBreed("Brown", 14, 250.0), new PetBreed("White with black", 11, 400.0));
            default:
                return new ArrayList<>();
        }
    }
}