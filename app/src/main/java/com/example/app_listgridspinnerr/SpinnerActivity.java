package com.example.app_listgridspinnerr;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class SpinnerActivity extends AppCompatActivity implements AdapterView.OnItemSelectedListener {

    private final String[] villes = {
            "tanger", "asila", "laaraych",
            "chefchaouen", "fes", "marakech", "asfi",
            "sidi benour", "el jadida", "casablanca",
            "el hajeb", "agadir", "essaouira"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_spinner);

        MaterialToolbar toolbar = findViewById(R.id.spinnerToolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        Spinner spinner = findViewById(R.id.spinnerCities);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.item_spinner_collapsed,
                villes
        );
        adapter.setDropDownViewResource(R.layout.item_spinner_dropdown);
        spinner.setAdapter(adapter);
        spinner.setOnItemSelectedListener(this);
    }

    @Override
    public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
        Toast.makeText(this, villes[position], Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onNothingSelected(AdapterView<?> parent) {
        // No-op
    }
}

