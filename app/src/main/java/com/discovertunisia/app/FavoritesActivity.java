
package com.discovertunisia.app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashSet;
import java.util.Set;

public class FavoritesActivity extends AppCompatActivity {

    private LinearLayout favoritesContainer;
    private TextView txtEmptyFavorites;
    private SharedPreferences preferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_favorites);

        favoritesContainer = findViewById(R.id.favoritesContainer);
        txtEmptyFavorites = findViewById(R.id.txtEmptyFavorites);

        preferences = getSharedPreferences(
                "DiscoverTunisiaPrefs",
                MODE_PRIVATE
        );

        TextView btnBack = findViewById(R.id.btnBackFavorites);
        btnBack.setOnClickListener(v -> finish());
    }

    @Override
    protected void onResume() {
        super.onResume();
        displayFavorites();
    }

    private void displayFavorites() {

        favoritesContainer.removeAllViews();

        Set<String> favorites = new HashSet<>(
                preferences.getStringSet("favorites", new HashSet<>())
        );

        if (favorites.isEmpty()) {
            txtEmptyFavorites.setVisibility(View.VISIBLE);
            return;
        }

        txtEmptyFavorites.setVisibility(View.GONE);

        for (String name : favorites) {
            addFavoriteCard(name);
        }
    }

    private void removeFavorite(String name) {

        Set<String> favorites = new HashSet<>(
                preferences.getStringSet("favorites", new HashSet<>())
        );

        favorites.remove(name);

        preferences.edit()
                .putStringSet("favorites", favorites)
                .apply();

        Toast.makeText(
                this,
                name + " removed from favorites",
                Toast.LENGTH_SHORT
        ).show();

        displayFavorites();
    }

    private void addFavoriteCard(String name) {

        String governorate;
        String description;
        int image;

        switch (name) {

            case "Sidi Bou Said":
                governorate = "Tunis";
                description = "A coastal village known for its blue-and-white architecture and beautiful views over the Mediterranean Sea.";
                image = R.drawable.img_sidi_bou_said;
                break;

            case "Djerba":
                governorate = "Médenine";
                description = "An island in southern Tunisia known for its beaches, traditional villages and rich cultural heritage.";
                image = R.drawable.img_djerba;
                break;

            case "El Jem":
                governorate = "Mahdia";
                description = "El Jem is famous for its remarkably preserved Roman amphitheatre, one of Tunisia's most important archaeological sites.";
                image = R.drawable.img_el_jem;
                break;

            case "Tozeur":
                governorate = "Tozeur";
                description = "Tozeur is famous for its beautiful palm groves, traditional architecture and desert landscapes.";
                image = R.drawable.img_tozeur;
                break;

            case "Kairouan":
                governorate = "Kairouan";
                description = "Kairouan is famous for the Great Mosque of Uqba, its historic medina and traditional carpets.";
                image = R.drawable.img_kairouan;
                break;

            case "Mahdia":
                governorate = "Mahdia";
                description = "Mahdia is a beautiful coastal city known for its beaches, fishing port and historic old town.";
                image = R.drawable.img_mahdia;
                break;

            case "Sbeitla":
                governorate = "Kasserine";
                description = "Sbeitla is famous for its ancient Roman archaeological site, including impressive temples and monuments.";
                image = R.drawable.img_sbeitla;
                break;

            default:
                return;
        }

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setGravity(Gravity.CENTER_VERTICAL);
        card.setPadding(12, 12, 12, 12);

        GradientDrawable background = new GradientDrawable();
        background.setColor(Color.WHITE);
        background.setCornerRadius(16);

        card.setBackground(background);
        card.setElevation(3);

        LinearLayout.LayoutParams cardParams =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        cardParams.setMargins(0, 0, 0, 16);
        card.setLayoutParams(cardParams);

        ImageView destinationImage = new ImageView(this);
        destinationImage.setImageResource(image);
        destinationImage.setScaleType(ImageView.ScaleType.CENTER_CROP);

        LinearLayout.LayoutParams imageParams =
                new LinearLayout.LayoutParams(90, 90);

        destinationImage.setLayoutParams(imageParams);
        card.addView(destinationImage);

        LinearLayout information = new LinearLayout(this);
        information.setOrientation(LinearLayout.VERTICAL);
        information.setGravity(Gravity.CENTER_VERTICAL);
        information.setPadding(12, 0, 0, 0);

        LinearLayout.LayoutParams informationParams =
                new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.WRAP_CONTENT,
                        1
                );

        information.setLayoutParams(informationParams);

        TextView txtDestinationName = new TextView(this);
        txtDestinationName.setText(name);
        txtDestinationName.setTextColor(Color.rgb(16, 27, 53));
        txtDestinationName.setTextSize(16);
        txtDestinationName.setTypeface(null, Typeface.BOLD);

        TextView txtLocation = new TextView(this);
        txtLocation.setText(governorate);
        txtLocation.setTextColor(Color.rgb(37, 99, 235));
        txtLocation.setTextSize(13);

        information.addView(txtDestinationName);
        information.addView(txtLocation);

        card.addView(information);

        TextView btnRemove = new TextView(this);
        btnRemove.setText(R.string.remove);
        btnRemove.setTextColor(Color.WHITE);
        btnRemove.setTextSize(12);
        btnRemove.setTypeface(null, Typeface.BOLD);
        btnRemove.setGravity(Gravity.CENTER);
        btnRemove.setPadding(10, 10, 10, 10);

        GradientDrawable removeBackground = new GradientDrawable();
        removeBackground.setColor(Color.rgb(220, 53, 69));
        removeBackground.setCornerRadius(10);

        btnRemove.setBackground(removeBackground);
        btnRemove.setClickable(true);
        btnRemove.setFocusable(true);

        card.addView(btnRemove);

        card.setClickable(true);
        card.setFocusable(true);

        card.setOnClickListener(v -> {

            Intent intent = new Intent(
                    FavoritesActivity.this,
                    DestinationDetailsActivity.class
            );

            intent.putExtra("name", name);
            intent.putExtra("governorate", governorate);
            intent.putExtra("description", description);
            intent.putExtra("image", image);

            startActivity(intent);
        });

        btnRemove.setOnClickListener(v -> removeFavorite(name));

        favoritesContainer.addView(card);
    }
}
