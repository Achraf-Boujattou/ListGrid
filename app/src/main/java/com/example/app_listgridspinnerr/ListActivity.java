package com.example.app_listgridspinnerr;

import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class ListActivity extends AppCompatActivity {

    private final String[] villes = {
            "tanger", "asila", "laaraych",
            "chefchaouen", "fes", "marakech", "asfi",
            "sidi benour", "el jadida", "casablanca",
            "el hajeb", "agadir", "essaouira"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list);

        MaterialToolbar toolbar = findViewById(R.id.topAppBar);
        toolbar.setNavigationOnClickListener(v -> finish());

        ListView listView = findViewById(R.id.list);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.item_city_list,
                R.id.cityName,
                villes
        );
        listView.setAdapter(adapter);

        listView.setOnItemClickListener(this::onCityClicked);
    }

    private void onCityClicked(AdapterView<?> parent, android.view.View view, int position, long id) {
        TextView cityTextView = view.findViewById(R.id.cityName);
        String city = cityTextView.getText().toString();
        Intent intent = new Intent(this, CityDetailActivity.class);
        intent.putExtra("CITY_NAME", city);
        startActivity(intent);
    }
}

