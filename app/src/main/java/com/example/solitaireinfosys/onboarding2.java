package com.example.solitaireinfosys;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.airbnb.lottie.LottieAnimationView;

public class onboarding2 extends AppCompatActivity {

    LottieAnimationView lottie2;
    AppCompatButton next2;
    TextView skip2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_onboarding2);

        lottie2= findViewById(R.id.lottie2);
        next2 = findViewById(R.id.next2);
        skip2 = findViewById(R.id.skip2);


        lottie2.setAnimation(R.raw.lottie2);
        lottie2.playAnimation();


        next2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(onboarding2.this, onboarding3.class));
                finish();
            }
        });
        skip2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(onboarding2.this, signup.class));
            }
        });
    }

}