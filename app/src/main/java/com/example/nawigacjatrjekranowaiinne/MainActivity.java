package com.example.nawigacjatrjekranowaiinne;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnNext = findViewById(R.id.btnNext);
        Button btnDial = findViewById(R.id.btnDial);
        Button btnMap = findViewById(R.id.btnMap);
        Button btnEmail = findViewById(R.id.btnEmail);
        Button btnGallery = findViewById(R.id.btnGallery);

        // Zadanie 1 – Nawigacja
        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            startActivity(intent);
        });

        // Zadanie 2 – Uruchamianie aplikacji telefonu
        btnDial.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:123456789"));
            startActivity(intent);
        });

        // Zadanie 3 – Pokazanie lokalizacji na mapie
        btnMap.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setData(Uri.parse("geo:52.2318,21.0060"));
            startActivity(intent);
        });

        // Zadanie 4 – Wysyłanie e-maila
        btnEmail.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO);
            intent.setData(Uri.parse("mailto:test@example.com"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Wiadomość z mojej aplikacji");
            startActivity(intent);
        });

        // Zadanie 5 – Otwieranie galerii zdjęć
        btnGallery.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(Uri.parse(""), "image/*");
            startActivity(intent);
        });
    }
}
