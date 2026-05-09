package com.example.solitaireinfosys;

import android.app.Dialog;
import android.os.Bundle;
import android.text.method.CharacterPickerDialog;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.solitaireinfosys.Models.FeedbackModel;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class ContactUs extends AppCompatActivity {

    AppCompatButton button;
    TextInputEditText name,phone,email,messege;
    FirebaseDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contact_us);
        button = findViewById(R.id.contact_us);

        name = findViewById(R.id.contact_name);
        email = findViewById(R.id.contact_email);
        phone = findViewById(R.id.contact_phone);
        messege = findViewById(R.id.contact_messege);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String userName = name.getText().toString();
                String userEmail = email.getText().toString();
                String userPhone = phone.getText().toString();
                String userMessage = messege.getText().toString();

                DatabaseReference reference = FirebaseDatabase.getInstance()
                        .getReference("Feedback");

                String id = reference.push().getKey();

                FeedbackModel feedback = new FeedbackModel(
                        userName,
                        userEmail,
                        userPhone,
                        userMessage
                );

                reference.child(id).setValue(feedback)
                        .addOnSuccessListener(unused -> {
                            AlertDialog.Builder dialog = new AlertDialog.Builder(ContactUs.this);
                            dialog.setTitle("Feedback Submitted");
                            dialog.setMessage("Your feedback has been sent successfully.");
                            dialog.show();
                        })
                        .addOnFailureListener(e -> {
                            Toast.makeText(ContactUs.this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                        });
            }
        });
    }
}