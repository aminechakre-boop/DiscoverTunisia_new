
package com.discovertunisia.app;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.Normalizer;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private EditText edtSearch;
    private GridLayout destinationsGrid;

    private Button btnBeaches, btnHistory, btnNature;

    private String selectedCategory = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars()
                    );

                    v.setPadding(
                            systemBars.left,
                            systemBars.top,
                            systemBars.right,
                            systemBars.bottom
                    );

                    return insets;
                }
        );

        edtSearch = findViewById(R.id.edtSearch);
        destinationsGrid = findViewById(R.id.destinationsGrid);

        btnBeaches = findViewById(R.id.btnBeaches);
        btnHistory = findViewById(R.id.btnHistory);
        btnNature = findViewById(R.id.btnNature);

        // Favorites button
        TextView btnFavorites = findViewById(R.id.btnFavorites);

        btnFavorites.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    FavoritesActivity.class
            );
            startActivity(intent);
        });

        // My Itinerary button
        TextView btnItinerary = findViewById(R.id.btnItinerary);

        btnItinerary.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    ItineraryActivity.class
            );
            startActivity(intent);
        });

        // Search
        edtSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {
                filterDestinations();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Category buttons
        btnBeaches.setOnClickListener(v -> selectCategory("beaches"));
        btnHistory.setOnClickListener(v -> selectCategory("history"));
        btnNature.setOnClickListener(v -> selectCategory("nature"));

        // Sidi Bou Said
        findViewById(R.id.cardSidiBouSaid).setOnClickListener(v ->
                openDestination(
                        "Sidi Bou Said",
                        "Tunis",
                        "A coastal village known for its blue-and-white architecture and beautiful views over the Mediterranean Sea.",
                        R.drawable.img_sidi_bou_said
                )
        );

        // Djerba
        findViewById(R.id.cardDjerba).setOnClickListener(v ->
                openDestination(
                        "Djerba",
                        "Médenine",
                        "An island in southern Tunisia known for its beaches, traditional villages and rich cultural heritage.",
                        R.drawable.img_djerba
                )
        );

        // El Jem
        findViewById(R.id.cardElJem).setOnClickListener(v ->
                openDestination(
                        "El Jem",
                        "Mahdia",
                        "El Jem is famous for its remarkably preserved Roman amphitheatre, one of Tunisia's most important archaeological sites.",
                        R.drawable.img_el_jem
                )
        );

        // Tozeur
        findViewById(R.id.cardTozeur).setOnClickListener(v ->
                openDestination(
                        "Tozeur",
                        "Tozeur",
                        "Tozeur is famous for its beautiful palm groves, traditional architecture and desert landscapes.",
                        R.drawable.img_tozeur
                )
        );

        // Kairouan
        findViewById(R.id.cardKairouan).setOnClickListener(v ->
                openDestination(
                        "Kairouan",
                        "Kairouan",
                        "Kairouan is famous for the Great Mosque of Uqba, its historic medina and traditional carpets.",
                        R.drawable.img_kairouan
                )
        );

        // Mahdia
        findViewById(R.id.cardMahdia).setOnClickListener(v ->
                openDestination(
                        "Mahdia",
                        "Mahdia",
                        "Mahdia is a beautiful coastal city known for its beaches, fishing port and historic old town.",
                        R.drawable.img_mahdia
                )
        );

        // Sbeitla
        findViewById(R.id.cardSbeitla).setOnClickListener(v ->
                openDestination(
                        "Sbeitla",
                        "Kasserine",
                        "Sbeitla is famous for its ancient Roman archaeological site, including impressive temples and monuments.",
                        R.drawable.img_sbeitla
                )
        );
    }

    // Normalize text to ignore accents
    private String normalizeText(String text) {
        return Normalizer.normalize(text, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT)
                .trim();
    }

    // Select category
    private void selectCategory(String category) {

        if (selectedCategory.equals(category)) {
            selectedCategory = "";
        } else {
            selectedCategory = category;
        }

        filterDestinations();
    }

    // Filter by destination name, governorate and category
    private void filterDestinations() {

        String query = normalizeText(
                edtSearch.getText().toString()
        );

        for (int i = 0; i < destinationsGrid.getChildCount(); i++) {

            View card = destinationsGrid.getChildAt(i);

            TextView name = (TextView)
                    ((LinearLayout) card).getChildAt(1);

            String destinationName = normalizeText(
                    name.getText().toString()
            );

            // Get governorate
            String governorate = "";

            if (card.getId() == R.id.cardSidiBouSaid) {
                governorate = "Tunis";

            } else if (card.getId() == R.id.cardDjerba) {
                governorate = "Médenine";

            } else if (card.getId() == R.id.cardElJem
                    || card.getId() == R.id.cardMahdia) {
                governorate = "Mahdia";

            } else if (card.getId() == R.id.cardTozeur) {
                governorate = "Tozeur";

            } else if (card.getId() == R.id.cardKairouan) {
                governorate = "Kairouan";

            } else if (card.getId() == R.id.cardSbeitla) {
                governorate = "Kasserine";
            }

            String normalizedGovernorate = normalizeText(governorate);

            // Search by destination name or governorate
            boolean matchesSearch =
                    query.isEmpty()
                            || destinationName.contains(query)
                            || normalizedGovernorate.contains(query);

            // Filter by category
            boolean matchesCategory = true;

            if (selectedCategory.equals("beaches")) {

                matchesCategory =
                        card.getId() == R.id.cardSidiBouSaid ||
                                card.getId() == R.id.cardDjerba ||
                                card.getId() == R.id.cardMahdia;

            } else if (selectedCategory.equals("history")) {

                matchesCategory =
                        card.getId() == R.id.cardElJem ||
                                card.getId() == R.id.cardKairouan ||
                                card.getId() == R.id.cardSbeitla;

            } else if (selectedCategory.equals("nature")) {

                matchesCategory =
                        card.getId() == R.id.cardTozeur;
            }

            if (matchesSearch && matchesCategory) {
                card.setVisibility(View.VISIBLE);
            } else {
                card.setVisibility(View.GONE);
            }
        }
    }

    // Open destination details
    private void openDestination(
            String name,
            String governorate,
            String description,
            int image) {

        Intent intent = new Intent(
                MainActivity.this,
                DestinationDetailsActivity.class
        );

        intent.putExtra("name", name);
        intent.putExtra("governorate", governorate);
        intent.putExtra("description", description);
        intent.putExtra("image", image);

        startActivity(intent);
    }
}
