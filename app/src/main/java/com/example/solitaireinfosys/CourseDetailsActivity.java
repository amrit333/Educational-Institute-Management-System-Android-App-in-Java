package com.example.solitaireinfosys;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CourseDetailsActivity extends AppCompatActivity {

    TextView courseTitle, courseTrainer, courseDuration, courseDescription;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_details);

        courseTitle = findViewById(R.id.courseTitle);
        courseTrainer = findViewById(R.id.courseTrainer);
        courseDuration = findViewById(R.id.courseDuration);
        courseDescription = findViewById(R.id.courseDescription);

        String title = getIntent().getStringExtra("title");
        String trainer = getIntent().getStringExtra("trainer");
        String duration = getIntent().getStringExtra("duration");

        courseTitle.setText(title);
        courseTrainer.setText(trainer);
        courseDuration.setText(duration);

        Button applyNow = findViewById(R.id.applyNow);

        applyNow.setOnClickListener(view -> {

            Intent intent = new Intent(Intent.ACTION_VIEW);

            intent.setData(Uri.parse(
                    "https://wa.me/82880-37883?text=Hello%20Solitaire%20Infosystems,%20I%20want%20to%20apply%20for%20this%20course."
            ));

            startActivity(intent);

        });
    }
}