package com.example.rejestracja;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText email = findViewById(R.id.email);
        EditText haslo = findViewById(R.id.haslo);
        EditText powtorzoneHaslo = findViewById(R.id.powtorzoneHaslo);
        Button zatwierdz = findViewById(R.id.zatwierdz);
        TextView komunikat = findViewById(R.id.komunikat);

        zatwierdz.setOnClickListener(v -> {
            String adres = email.getText().toString();
            String pierwszeHaslo = haslo.getText().toString();
            String drugieHaslo = powtorzoneHaslo.getText().toString();

            if (!adres.contains("@")) {
                komunikat.setText("Nieprawidłowy adres e-mail");
            } else if (!pierwszeHaslo.equals(drugieHaslo)) {
                komunikat.setText("Hasła się różnią");
            } else {
                komunikat.setText("Witaj " + adres);
            }
        });
    }
}
