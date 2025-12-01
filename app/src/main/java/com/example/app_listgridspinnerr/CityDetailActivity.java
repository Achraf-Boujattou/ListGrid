package com.example.app_listgridspinnerr;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;

public class CityDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_city_detail);

        MaterialToolbar toolbar = findViewById(R.id.detailToolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        ImageView cityImageView = findViewById(R.id.cityImageView);
        TextView cityNameTextView = findViewById(R.id.cityNameTextView);
        TextView cityDescriptionTextView = findViewById(R.id.cityDescriptionTextView);
        Button backButton = findViewById(R.id.backButton);

        City city = (City) getIntent().getSerializableExtra("city");
        String cityNameOnly = getIntent().getStringExtra("CITY_NAME");

        if (city != null) {
            toolbar.setTitle(city.getName());
            cityImageView.setImageResource(city.getImageResourceId());
            cityNameTextView.setText(city.getName());
            cityDescriptionTextView.setText(city.getDescription());
        } else if (cityNameOnly != null) {
            toolbar.setTitle(cityNameOnly);
            cityNameTextView.setText(cityNameOnly);
            cityDescriptionTextView.setText("Explorez " + cityNameOnly + " et découvrez ses secrets.");
            cityImageView.setImageResource(R.drawable.tanger);
        }

        backButton.setOnClickListener(v -> finish());
    }
}
