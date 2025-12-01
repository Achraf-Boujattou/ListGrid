package com.example.app_listgridspinnerr;

import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.GridView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class GridActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {

    private final String[] villes = {
            "tanger", "asila", "laaraych",
            "chefchaouen", "fes", "marakech", "asfi",
            "sidi benour", "el jadida", "casablanca",
            "el hajeb", "agadir", "essaouira"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid);

        MaterialToolbar toolbar = findViewById(R.id.gridToolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        GridView gridView = findViewById(R.id.gridCities);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.item_city_chip,
                villes
        );
        gridView.setAdapter(adapter);

        gridView.setOnItemClickListener(this);
    }

    @Override
    public void onItemClick(AdapterView<?> parent, android.view.View view, int position, long id) {
        String city = (String) parent.getItemAtPosition(position);
        Toast.makeText(this, city, Toast.LENGTH_SHORT).show();
    }
}

