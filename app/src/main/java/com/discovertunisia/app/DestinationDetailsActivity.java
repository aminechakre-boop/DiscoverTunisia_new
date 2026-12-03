
package com.discovertunisia.app;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashSet;
import java.util.Set;

public class DestinationDetailsActivity extends AppCompatActivity {

    private ImageView imgDestination;
    private TextView txtName, txtGovernorate, txtDescription;
    private TextView btnBack, btnFavorite, btnMap;

    private SharedPreferences preferences;
    private String destinationName;
    private String governorate;
    private boolean isFavorite = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_destination_details);

        imgDestination = findViewById(R.id.imgDestination);
        txtName = findViewById(R.id.txtName);
        txtGovernorate = findViewById(R.id.txtGovernorate);
        txtDescription = findViewById(R.id.txtDescription);
        btnBack = findViewById(R.id.btnBack);
        btnFavorite = findViewById(R.id.btnFavorite);
        btnMap = findViewById(R.id.btnMap);

        preferences = getSharedPreferences(
                "DiscoverTunisiaPrefs", MODE_PRIVATE);

        // Back button
        btnBack.setOnClickListener(v -> finish());

        // Receive destination information
        destinationName = getIntent().getStringExtra("name");
        governorate = getIntent().getStringExtra("governorate");
        String description = getIntent().getStringExtra("description");
        int image = getIntent().getIntExtra("image", 0);

        // Display destination information
        txtName.setText(destinationName);
        txtGovernorate.setText(governorate);
        txtDescription.setText(description);

        if (image != 0) {
            imgDestination.setImageResource(image);
        }

        // Check whether destination is already favorite
        isFavorite = getFavorites().contains(destinationName);
        updateFavoriteButton();

        // Favorite button
        btnFavorite.setOnClickListener(v -> toggleFavorite());

        // Google Maps button
        btnMap.setOnClickListener(v -> openGoogleMaps());
    }

    // Open destination in Google Maps
    private void openGoogleMaps() {

        String location = destinationName + ", "
                + governorate + ", Tunisia";

        String encodedLocation = Uri.encode(location);

        Uri mapUri = Uri.parse(
                "https://www.google.com/maps/search/?api=1&query="
                        + encodedLocation
        );

        Intent mapIntent = new Intent(
                Intent.ACTION_VIEW, mapUri);

        try {
            startActivity(mapIntent);

        } catch (ActivityNotFoundException e) {

            Toast.makeText(this,
                    "No application available to open Google Maps",
                    Toast.LENGTH_SHORT).show();
        }
    }

    // Get saved favorites
    private Set<String> getFavorites() {

        Set<String> savedFavorites =
                preferences.getStringSet(
                        "favorites", new HashSet<>());

        return new HashSet<>(savedFavorites);
    }

    // Add or remove favorite
    private void toggleFavorite() {

        Set<String> favorites = getFavorites();

        if (isFavorite) {

            favorites.remove(destinationName);
            isFavorite = false;

            Toast.makeText(this,
                    "Removed from Favorites",
                    Toast.LENGTH_SHORT).show();

        } else {

            favorites.add(destinationName);
            isFavorite = true;

            Toast.makeText(this,
                    "Added to Favorites",
                    Toast.LENGTH_SHORT).show();
        }

        preferences.edit()
                .putStringSet("favorites", favorites)
                .apply();

        updateFavoriteButton();
    }

    // Update favorite button text
    private void updateFavoriteButton() {
        if (isFavorite) {
            btnFavorite.setText(R.string.added_to_favorites);
        } else {
            btnFavorite.setText(R.string.add_favorites);
        }
    }
}
