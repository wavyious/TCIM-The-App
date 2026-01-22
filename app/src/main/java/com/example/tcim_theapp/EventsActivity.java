package com.example.tcim_theapp;


import android.os.Bundle;
import android.widget.CalendarView;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.*;

public class EventsActivity extends AppCompatActivity {

    CalendarView calendarView;
    ListView eventsListView;
    TextView eventLabel;
    Map<String, List<String>> eventsMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_events);

        calendarView = findViewById(R.id.calendarView);
        eventsListView = findViewById(R.id.eventsListView);
        eventLabel = findViewById(R.id.eventLabel);

        eventsMap = new HashMap<>();
        eventsMap.put("2025-05-06", Arrays.asList("Blood Donation Drive", "Beach Cleanup"));
        eventsMap.put("2025-05-09", Arrays.asList("Tech for Good Workshop", "Guest Speaker: Climate Change"));
        eventsMap.put("2025-05-12", Arrays.asList("Fundraising Concert"));

        updateEventList(getFormattedDate(calendarView.getDate()));

        calendarView.setOnDateChangeListener((view, year, month, dayOfMonth) -> {
            Calendar cal = Calendar.getInstance();
            cal.set(year, month, dayOfMonth);
            String dateKey = getFormattedDate(cal.getTimeInMillis());
            updateEventList(dateKey);
        });
    }

    private void updateEventList(String dateKey) {
        List<String> events = eventsMap.get(dateKey);
        if (events == null || events.isEmpty()) {
            events = Collections.singletonList("No events on this day.");
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, events);
        eventsListView.setAdapter(adapter);
    }

    private String getFormattedDate(long millis) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        return sdf.format(new Date(millis));
    }
}
