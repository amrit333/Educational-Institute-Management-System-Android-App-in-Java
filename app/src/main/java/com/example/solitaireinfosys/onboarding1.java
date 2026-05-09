package com.example.solitaireinfosys;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import com.airbnb.lottie.LottieAnimationView;

public class onboarding1 extends AppCompatActivity {
    LottieAnimationView lottie1;
    AppCompatButton next1;
    TextView skip1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_onboarding1);

        lottie1= findViewById(R.id.lottie1);
        next1 = findViewById(R.id.next1);
        skip1 = findViewById(R.id.skip1);


        lottie1.setAnimation(R.raw.lottie1);
        lottie1.playAnimation();


        next1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
            startActivity(new Intent(onboarding1.this, onboarding2.class));
                finish();
            }
        });
        skip1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(onboarding1.this, signup.class));
            }
        });
    }
}