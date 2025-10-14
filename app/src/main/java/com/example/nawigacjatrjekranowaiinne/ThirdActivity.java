package com.example.nawigacjatrjekranowaiinne;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class ThirdActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third);

        TextView text = findViewById(R.id.textThird);
        text.setText("To jest trzeci ekran (ThirdActivity)");
    }
}
