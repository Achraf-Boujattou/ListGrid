package com.example.app_listgridspinnerr;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textview.MaterialTextView;

import java.util.HashMap;
import java.util.Map;

public class MapActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    private MaterialCardView infoCard;
    private MaterialTextView cityNameText;
    private MaterialTextView cityDescriptionText;
    private final Map<Marker, CityMarker> markerCityMap = new HashMap<>();

    // Coordonnées des 4 villes principales du Maroc
    private static class CityMarker {
        String name;
        LatLng position;
        String description;

        CityMarker(String name, double lat, double lng, String description) {
            this.name = name;
            this.position = new LatLng(lat, lng);
            this.description = description;
        }
    }

    private final CityMarker[] cities = {
            new CityMarker("Casablanca", 33.5731, -7.5898, "Plus grande ville du Maroc, capitale économique"),
            new CityMarker("Marrakech", 31.6295, -7.9811, "Ville impériale, célèbre pour ses souks et jardins"),
            new CityMarker("Fès", 34.0331, -5.0003, "Capitale culturelle et spirituelle du Maroc"),
            new CityMarker("Tanger", 35.7595, -5.8340, "Ville portuaire stratégique sur le détroit de Gibraltar")
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        MaterialToolbar toolbar = findViewById(R.id.mapToolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        infoCard = findViewById(R.id.infoCard);
        cityNameText = findViewById(R.id.cityNameText);
        cityDescriptionText = findViewById(R.id.cityDescriptionText);

        // Obtenir le SupportMapFragment et être notifié lorsque la carte est prête
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.mapFragment);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Configuration de la carte
        mMap.getUiSettings().setZoomControlsEnabled(true);
        mMap.getUiSettings().setCompassEnabled(true);
        mMap.getUiSettings().setMapToolbarEnabled(true);
        mMap.getUiSettings().setMyLocationButtonEnabled(false);

        // Ajouter les marqueurs pour chaque ville
        for (CityMarker city : cities) {
            Marker marker = mMap.addMarker(new MarkerOptions()
                    .position(city.position)
                    .title(city.name)
                    .snippet(city.description)
                    .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE)));

            if (marker != null) {
                markerCityMap.put(marker, city);
            }
        }

        // Gérer le clic sur les marqueurs
        mMap.setOnMarkerClickListener(marker -> {
            CityMarker city = markerCityMap.get(marker);
            if (city != null) {
                // Afficher les informations de la ville dans la carte d'information
                updateInfoCard(city);
                // Centrer la carte sur le marqueur
                mMap.animateCamera(CameraUpdateFactory.newLatLngZoom(city.position, 12f));
            }
            return false; // Permet aussi l'affichage de l'info window
        });

        // Gérer le clic sur la carte pour masquer la carte d'information
        mMap.setOnMapClickListener(latLng -> {
            if (infoCard.getVisibility() == View.VISIBLE) {
                infoCard.setVisibility(View.GONE);
            }
        });

        // Positionner la caméra pour voir toutes les villes
        // Centrer sur le Maroc avec un zoom approprié
        LatLng moroccoCenter = new LatLng(32.5, -6.0);
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(moroccoCenter, 6f));
    }

    private void updateInfoCard(CityMarker city) {
        // Mettre à jour le contenu de la carte d'information
        cityNameText.setText(city.name);
        cityDescriptionText.setText(city.description);
        infoCard.setVisibility(View.VISIBLE);
    }
}

