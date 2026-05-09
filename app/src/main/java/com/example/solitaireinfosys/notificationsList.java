package com.example.solitaireinfosys;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.solitaireinfosys.Adapters.NotificationDetailsAdapter;
import com.example.solitaireinfosys.Models.StudentModel;
import com.example.solitaireinfosys.Models.notificationDetailsModel;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class notificationsList extends AppCompatActivity {
    NavigationView navigationView;
    Toolbar toolbar;
    DrawerLayout drawerLayout;

    RecyclerView recyclerView;
    DatabaseReference notificationReference,studentReference;
    FirebaseDatabase database;
    FirebaseAuth auth;
    StudentModel modelStudent = new StudentModel();
    ArrayList<notificationDetailsModel> notificationDetail_list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_notifications_list);

        toolbar = findViewById(R.id.toolbar2);
        drawerLayout = findViewById(R.id.main);
        navigationView = findViewById(R.id.nav2);
        recyclerView = findViewById(R.id.rv2);
        database = FirebaseDatabase.getInstance();
        auth = FirebaseAuth.getInstance();
        notificationReference = database.getReference("notifications");
        studentReference = database.getReference("students");

        setSupportActionBar(toolbar);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(notificationsList.this,drawerLayout,toolbar,R.string.open_drawer,R.string.close_drawer);
        toggle.syncState();


        notificationReference.addValueEventListener(new ValueEventListener() {
           @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                    notificationDetailsModel model = dataSnapshot.getValue(notificationDetailsModel.class);
                    notificationDetail_list.add(model);
                }
                RecyclerView rv2=findViewById(R.id.rv2);
                rv2.setLayoutManager(new LinearLayoutManager(notificationsList.this,LinearLayoutManager.VERTICAL,false));

                NotificationDetailsAdapter adapter = new NotificationDetailsAdapter(notificationDetail_list);
                rv2.setAdapter(adapter);

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if(menuItem.getItemId()==R.id.notifications) {
                    startActivity(new Intent(notificationsList.this, notificationsList.class));
                }
                if(menuItem.getItemId()==R.id.about)
                {
                    startActivity(new Intent(notificationsList.this, AboutUs.class));
                }
                if(menuItem.getItemId()==R.id.conctact_us)
                {
                    startActivity(new Intent(notificationsList.this, ContactUs.class));
                }
                if(menuItem.getItemId()==R.id.logout)
                {
                    auth.signOut();;
                    finish();
                }  if(menuItem.getItemId()==R.id.delete)
                {
                    auth.getCurrentUser().delete();
                    finish();;
                }
                return false;
            }
        });

    }

}