package com.example.campusevents;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EventDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_details);

        TextView eventTitle = findViewById(R.id.eventTitle);
        TextView seatCount = findViewById(R.id.seatCount);
        TextView venueText = findViewById(R.id.venueText);
        Button openMap = findViewById(R.id.openMap);

        // Read extras from the incoming intent
        Intent intent = getIntent();
        String title = null;
        int seats = -1;
        String venue = null;

        if (intent != null) {
            title = intent.getStringExtra(IntentKeys.TITLE);
            if (intent.hasExtra(IntentKeys.SEATS)) {
                seats = intent.getIntExtra(IntentKeys.SEATS, -1);
            }
            venue = intent.getStringExtra(IntentKeys.VENUE);
        }

        // Display values with fallback text if data is missing
        String trimmedTitle = (title != null) ? title.trim() : "";
        String cleanedTitle = trimmedTitle.replaceAll("[\"']", "").trim();
        String displayTitle = !cleanedTitle.isEmpty()
                ? trimmedTitle
                : "Untitled event";
        String displaySeats = (seats >= 0)
                ? ("Seats: " + seats)
                : "Seats unavailable";
        boolean hasValidVenue = (venue != null && !venue.trim().isEmpty());
        String displayVenue = hasValidVenue
                ? venue.trim()
                : "Venue unavailable";

        eventTitle.setText(displayTitle);
        seatCount.setText(displaySeats);
        venueText.setText(displayVenue);

        // Enable map button only when a valid venue is present
        openMap.setEnabled(hasValidVenue);

        // Safely launch implicit ACTION_VIEW intent for map navigation
        openMap.setOnClickListener(v -> {
            if (!hasValidVenue) {
                return;
            }
            Uri geoUri = Uri.parse("geo:0,0?q=" + Uri.encode(displayVenue));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, geoUri);
            try {
                startActivity(mapIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(
                        EventDetailsActivity.this,
                        "No map app available.",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }
}
