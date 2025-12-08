package com.example.app_listgridspinnerr;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            v.setPadding(
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).left,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).top,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).right,
                    insets.getInsets(WindowInsetsCompat.Type.systemBars()).bottom
            );
            return insets;
        });

        // Toolbar & drawer
        MaterialToolbar toolbar = findViewById(R.id.mainToolbar);
        setSupportActionBar(toolbar);

        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        NavigationView navigationView = findViewById(R.id.navigationView);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.app_name, R.string.app_name
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        Button listButton = findViewById(R.id.btnList);
        Button spinnerButton = findViewById(R.id.btnSpin);
        Button gridButton = findViewById(R.id.btnGrid);
        Button imageListButton = findViewById(R.id.btnImageList);

        listButton.setOnClickListener(v -> openScreen(ListActivity.class));
        spinnerButton.setOnClickListener(v -> openScreen(SpinnerActivity.class));
        gridButton.setOnClickListener(v -> openScreen(GridActivity.class));
        imageListButton.setOnClickListener(v -> openScreen(ImageListActivity.class));
    }

    private void openScreen(Class<?> destination) {
        Intent intent = new Intent(this, destination);
        startActivity(intent);
    }

    // 3/4 : menu d’options (vertical puis horizontal avec icônes)
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_test, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_contact) {
            openScreen(ContactActivity.class);
            return true;
        } else if (id == R.id.action_about) {
            openScreen(AboutActivity.class);
            return true;
        } else if (id == R.id.action_map) {
            openScreen(MapActivity.class);
            return true;
        } else if (id == R.id.action_quit) {
            finishAffinity();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    // Navigation Drawer
    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.nav_contact) {
            openScreen(ContactActivity.class);
        } else if (id == R.id.nav_about) {
            openScreen(AboutActivity.class);
        } else if (id == R.id.nav_map) {
            openScreen(MapActivity.class);
        } else if (id == R.id.nav_quit) {
            finishAffinity();
        }

        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        drawerLayout.closeDrawer(GravityCompat.START);
        return true;
    }
}