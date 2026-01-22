package com.example.tcim_theapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class HomeActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    private Button donateNowButton;
    private DrawerLayout drawerLayout;
    private RecyclerView recyclerView;
    private CommissionAdapter adapter;
    private List<CommissionModel> commissionList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);


        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        drawerLayout = findViewById(R.id.drawerLayout);
        NavigationView navigationView = findViewById(R.id.navigationView);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawerLayout, toolbar,
                R.string.open, R.string.close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        donateNowButton = findViewById(R.id.donate_button);
        donateNowButton.setOnClickListener(v -> startActivity(new Intent(HomeActivity.this, DonationActivity.class)));

        recyclerView = findViewById(R.id.commissionRecyclerView);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        commissionList = new ArrayList<>();
        commissionList.add(new CommissionModel("Internal Relations", R.drawable.internal_relations, InternalRelationsActivity.class));
        commissionList.add(new CommissionModel("Public Interest", R.drawable.public_interest, PublicInterestActivity.class));
        commissionList.add(new CommissionModel("Logistics", R.drawable.logistics, LogisticsActivity.class));
        commissionList.add(new CommissionModel("Communication", R.drawable.communication, CommunicationActivity.class));
        commissionList.add(new CommissionModel("Development", R.drawable.pp, PersonalProfessionalActivity.class));
        commissionList.add(new CommissionModel("Finances", R.drawable.finance, FinancesActivity.class));

        adapter = new CommissionAdapter(this, commissionList);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.nav_home) {

        } else if (id == R.id.nav_profile) {
            startActivity(new Intent(this, ProfileActivity.class));
        } else if (id == R.id.nav_events) {
            startActivity(new Intent(this, EventsActivity.class));
        } else if (id == R.id.nav_donate) {
            startActivity(new Intent(this, DonationActivity.class));
        } else if (id == R.id.nav_new) {
            startActivity(new Intent(this, FormActivity.class));
        }
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        }
    }


