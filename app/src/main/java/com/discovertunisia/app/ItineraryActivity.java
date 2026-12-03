
package com.discovertunisia.app;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ItineraryActivity extends AppCompatActivity {

    private CheckBox[] destinationChecks;
    private TextView txtSavedItinerary;
    private SharedPreferences preferences;

    private final String[] destinations = {
            "Sidi Bou Said",
            "Djerba",
            "El Jem",
            "Tozeur",
            "Kairouan",
            "Mahdia",
            "Sbeitla"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_itinerary);

        preferences = getSharedPreferences(
                "DiscoverTunisiaPrefs",
                MODE_PRIVATE
        );

        destinationChecks = new CheckBox[]{
                findViewById(R.id.checkSidiBouSaid),
                findViewById(R.id.checkDjerba),
                findViewById(R.id.checkElJem),
                findViewById(R.id.checkTozeur),
                findViewById(R.id.checkKairouan),
                findViewById(R.id.checkMahdia),
                findViewById(R.id.checkSbeitla)
        };

        Button btnSaveItinerary =
                findViewById(R.id.btnSaveItinerary);

        txtSavedItinerary =
                findViewById(R.id.txtSavedItinerary);

        loadItinerary();

        btnSaveItinerary.setOnClickListener(
                v -> saveItinerary()
        );
    }

    private void saveItinerary() {

        List<String> selectedDestinations = new ArrayList<>();

        for (int i = 0; i < destinationChecks.length; i++) {
            if (destinationChecks[i].isChecked()) {
                selectedDestinations.add(destinations[i]);
            }
        }

        if (selectedDestinations.isEmpty()) {
            Toast.makeText(
                    this,
                    "Please select at least one destination.",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Set<String> savedSet =
                new HashSet<>(selectedDestinations);

        preferences.edit()
                .putStringSet("saved_itinerary", savedSet)
                .apply();

        displayItinerary(selectedDestinations);

        Toast.makeText(
                this,
                "Your itinerary has been saved!",
                Toast.LENGTH_SHORT
        ).show();
    }

    private void loadItinerary() {

        Set<String> savedSet = new HashSet<>(
                preferences.getStringSet(
                        "saved_itinerary",
                        new HashSet<>()
                )
        );

        if (savedSet.isEmpty()) {
            txtSavedItinerary.setText(
                    R.string.no_itinerary
            );
            return;
        }

        List<String> savedList = new ArrayList<>();

        for (String destination : destinations) {
            if (savedSet.contains(destination)) {
                savedList.add(destination);
            }
        }

        for (int i = 0; i < destinationChecks.length; i++) {
            destinationChecks[i].setChecked(
                    savedSet.contains(destinations[i])
            );
        }

        displayItinerary(savedList);
    }

    private void displayItinerary(
            List<String> selectedDestinations) {

        StringBuilder result = new StringBuilder();

        result.append("Your Saved Itinerary:\n\n");

        for (int i = 0; i < selectedDestinations.size(); i++) {
            result.append(i + 1)
                    .append(". ")
                    .append(selectedDestinations.get(i))
                    .append("\n");
        }

        txtSavedItinerary.setText(result.toString());
    }
}
