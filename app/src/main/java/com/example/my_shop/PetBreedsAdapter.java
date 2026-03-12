package com.example.my_shop;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class PetBreedsAdapter extends RecyclerView.Adapter<PetBreedsAdapter.ViewHolder> {

    private final List<PetBreed> petBreeds;
    private int count = 0;
    private final boolean isBreedDetails;

    public PetBreedsAdapter(List<PetBreed> petBreeds, boolean isBreedDetails) {
        this.petBreeds = petBreeds;
        this.isBreedDetails = isBreedDetails;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pet_breed, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PetBreed petBreed = petBreeds.get(position);
        holder.petBreedTextView.setText(petBreed.getName());

        if (isBreedDetails) {
            holder.priceTextView.setText("Price: " + petBreed.getPrice());
            holder.availabilityTextView.setText("Availability: " + petBreed.getAvailability());
            holder.priceTextView.setVisibility(View.VISIBLE);
            holder.availabilityTextView.setVisibility(View.VISIBLE);
            holder.countLayout.setVisibility(View.VISIBLE);
            holder.purchaseButton.setVisibility(View.VISIBLE);
        } else {
            holder.priceTextView.setVisibility(View.GONE);
            holder.availabilityTextView.setVisibility(View.GONE);
            holder.countLayout.setVisibility(View.GONE);
            holder.purchaseButton.setVisibility(View.GONE);
        }

        holder.increaseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (count < petBreed.getAvailability()) {
                    count++;
                    holder.countTextView.setText(String.valueOf(count));
                }
            }
        });

        holder.decreaseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (count > 0) {
                    count--;
                    holder.countTextView.setText(String.valueOf(count));
                }
            }
        });

        holder.purchaseButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (count > 0) {
                    new AlertDialog.Builder(v.getContext())
                            .setTitle("Confirm Purchase")
                            .setMessage("Are you sure you want to purchase " + count + " " + petBreed.getName() + "(s) for a total of " + (count * petBreed.getPrice()) + "?")
                            .setPositiveButton("Yes", new DialogInterface.OnClickListener() {
                                @Override
                                public void onClick(DialogInterface dialog, int which) {
                                    int newAvailability = petBreed.getAvailability() - count;
                                    petBreed.setAvailability(newAvailability);
                                    holder.availabilityTextView.setText("Availability: " + newAvailability);
                                    Toast.makeText(v.getContext(), "Purchased " + count + " " + petBreed.getName() + "(s)", Toast.LENGTH_SHORT).show();
                                    count = 0;
                                    holder.countTextView.setText("0");
                                }
                            })
                            .setNegativeButton("No", null)
                            .show();
                }
            }
        });

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isBreedDetails) {
                    Context context = v.getContext();
                    Intent intent = new Intent(context, PetBreedDetailsActivity.class);
                    intent.putExtra("pet_breed", petBreed.getName());
                    context.startActivity(intent);
                }
            }
        });
    }

    @Override
    public int getItemCount() {
        return petBreeds.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        public TextView petBreedTextView;
        public TextView priceTextView;
        public TextView availabilityTextView;
        public LinearLayout countLayout;
        public TextView countTextView;
        public Button increaseButton;
        public Button decreaseButton;
        public Button purchaseButton;

        public ViewHolder(View view) {
            super(view);
            petBreedTextView = view.findViewById(R.id.tv_pet_breed);
            priceTextView = view.findViewById(R.id.tv_price);
            availabilityTextView = view.findViewById(R.id.tv_availability);
            countLayout = view.findViewById(R.id.count_layout);
            countTextView = view.findViewById(R.id.tv_count);
            increaseButton = view.findViewById(R.id.btn_increase);
            decreaseButton = view.findViewById(R.id.btn_decrease);
            purchaseButton = view.findViewById(R.id.btn_purchase);
        }
    }
}