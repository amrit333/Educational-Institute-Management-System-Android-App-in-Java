package com.example.solitaireinfosys;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.solitaireinfosys.Adapters.CourseDetailsAdapter;
import com.example.solitaireinfosys.Adapters.NotificationDetailsAdapter;
import com.example.solitaireinfosys.Models.CourseDetailsModel;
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

public class dashboard extends AppCompatActivity {

    Toolbar toolbar;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    FirebaseDatabase database;
    FirebaseAuth auth;
    DatabaseReference reference,courseReference;
    AutoCompleteTextView search;
    TextView greetTv;
    StudentModel modelStu;
    ArrayList<CourseDetailsModel> courseDetail_list = new ArrayList<>();

    String[] courses = {"MERN","JAVA","PYTHON","PHP","ANDROID","DIGITAL MARKETING","FINANCE","BASIC COMPUTER ","DATA SCIENCE","ML/AI"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard);

        toolbar = findViewById(R.id.toolbar);
        drawerLayout = findViewById(R.id.main);
        navigationView = findViewById(R.id.nav);
        search = findViewById(R.id.search);
        greetTv = findViewById(R.id.greetTv);
        database = FirebaseDatabase.getInstance();
        auth = FirebaseAuth.getInstance();
        reference = database.getReference("students");
        courseReference = database.getReference("courses");
        setSupportActionBar(toolbar);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(dashboard.this,drawerLayout,toolbar,R.string.open_drawer,R.string.close_drawer);
        toggle.syncState();
        setToolBar();
        getUserData();
        getCourseData();




        if(auth.getCurrentUser()==null){
            startActivity(new Intent(dashboard.this,signup.class));
        }

        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem menuItem) {
                if(menuItem.getItemId()==R.id.notifications) {
                    startActivity(new Intent(dashboard.this, notificationsList.class));
                }
                if(menuItem.getItemId()==R.id.about)
                {
                    startActivity(new Intent(dashboard.this, AboutUs.class));
                }
                if(menuItem.getItemId()==R.id.conctact_us)
                {
                    startActivity(new Intent(dashboard.this, ContactUs.class));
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
    void  setToolBar(){

    }
    void getUserData(){
        reference.child(auth.getCurrentUser().getUid()).addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                modelStu = snapshot.getValue(StudentModel.class);
                greetTv.setText("Hello! "+modelStu.getName());
            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }
    void getCourseData(){
        courseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
               for(DataSnapshot dataSnapshot : snapshot.getChildren()){
                   CourseDetailsModel model = dataSnapshot.getValue(CourseDetailsModel.class);
                   courseDetail_list.add(model);
               }

                RecyclerView rv=findViewById(R.id.rvCourse);
                rv.setLayoutManager(new LinearLayoutManager(dashboard.this,LinearLayoutManager.HORIZONTAL,false));

                CourseDetailsAdapter adapter = new CourseDetailsAdapter(courseDetail_list,dashboard.this);
                rv.setAdapter(adapter);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

}