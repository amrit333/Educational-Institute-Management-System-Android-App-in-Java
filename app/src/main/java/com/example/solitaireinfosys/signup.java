package com.example.solitaireinfosys;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.airbnb.lottie.LottieAnimationView;
import com.example.solitaireinfosys.Models.StudentModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.lang.reflect.Method;

public class signup extends AppCompatActivity {

    TextInputEditText name,email,mobile,college, pass;
    Spinner spinnerCourse;
    AppCompatButton submit;
    String[] courses = {"SELECT YOUR COURSE","MERN","JAVA","PYTHON","PHP","ANDROID","DIGITAL MARKETING","FINANCE","BASIC COMPUTER ","DATA SCIENCE","ML/AI"};
    LottieAnimationView animationView;
    FirebaseDatabase database;
    DatabaseReference reference;
    FirebaseAuth auth;
    TextView loginTV;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signup);

        auth= FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();
        reference = database.getReference("students");
        spinnerCourse = findViewById(R.id.spinner);
        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        mobile = findViewById(R.id.phone);
        college = findViewById(R.id.college);
        pass = findViewById(R.id.pass);
        submit = findViewById(R.id.submit);
        loginTV = findViewById(R.id.loginTV);

        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,courses);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCourse.setAdapter(spinnerAdapter);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                StudentModel model = new StudentModel();
                model.setName(name.getText().toString());
                model.setEmail(email.getText().toString());
                model.setMobile(mobile.getText().toString());
                model.setCollege(college.getText().toString());
                model.setPassword(pass.getText().toString());
                model.setCourse(spinnerCourse.getSelectedItem().toString());

                //trim() → extra spaces hta dinda
                String emailText = email.getText().toString().trim();
                String passText = pass.getText().toString().trim();
                String phoneText = mobile.getText().toString().trim();

                if(name.getText().toString().isEmpty() || email.getText().toString().isEmpty() || mobile.getText().toString().isEmpty()
                        || college.getText().toString().isEmpty() || pass.getText().toString().isEmpty()){
                    Toast.makeText(signup.this, "Please fill all the fields!", Toast.LENGTH_SHORT).show();
                }
                if(spinnerCourse.getSelectedItem().toString().equals("SELECT YOUR COURSE")){
                    Toast.makeText(signup.this, "Please select a course!", Toast.LENGTH_SHORT).show();
                }
                if(!android.util.Patterns.EMAIL_ADDRESS.matcher(emailText).matches()){
                    email.setError("Valid email required");
                    return;
                }
                if(passText.length() < 6){
                    pass.setError("Password should be at least 6 characters");
                    return;
                }
                //[0-9] → sirf numbers allowed
                //{10} → exactly 10 digits hone chahide
                if(!phoneText.matches("[0-9]{10}")){
                    mobile.setError("Enter valid phone");
                }
                else{
                    auth.createUserWithEmailAndPassword(emailText,passText).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {

//                            Dialog dialogBox = new Dialog(signup.this);

//                            dialogBox.setContentView(R.layout.loading);
//                            animationView = dialogBox.findViewById(R.id.loading);
//                            animationView.setAnimation(R.raw.loading);
//                            animationView.playAnimation();
//                            dialogBox.show();

                            if(task.isSuccessful()){
                                reference.child(auth.getCurrentUser().getUid()).setValue(model).addOnCompleteListener(new OnCompleteListener<Void>() {
                                    @Override
                                    public void onComplete(@NonNull Task<Void> task) {
                                      //  dialogBox.dismiss();
                                        Toast.makeText(signup.this, "Registration Successful! Please Login", Toast.LENGTH_SHORT).show();
                                        startActivity(new Intent(signup.this, login.class));
                                        finish();
                                    }
                                });

                            }
                        }
                    });
                }

            }
        });

        loginTV.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(signup.this, login.class));
                finish();
            }
        });
    }
}