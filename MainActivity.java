package com.example.lab4;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private Context kontekst;
    private final int czas = Toast.LENGTH_SHORT;

    private Button wyjscie;
    private EditText pole;
    private TextView podglad;
    private LinearLayout ekran;

    private static final String PLIK = "ustawienia";
    private static final String KLUCZ = "kolor";

    @Override
    protected void onCreate(Bundle stan) {
        super.onCreate(stan);
        setContentView(R.layout.activity_main);

        kontekst = this;

        pole = findViewById(R.id.editText1);
        wyjscie = findViewById(R.id.button1);
        podglad = findViewById(R.id.textView1);
        ekran = findViewById(R.id.myScreen1);

        wyjscie.setOnClickListener(v -> finish());

        pole.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) { }

            @Override
            public void afterTextChanged(Editable s) {
                String kolor = s.toString().toLowerCase(Locale.US);
                podglad.setText(kolor);
                ustawKolor(kolor);
            }
        });

        Toast.makeText(kontekst, "onCreate", czas).show();
    }

    @Override
    protected void onStart() {
        super.onStart();
        wczytaj();
        Toast.makeText(kontekst, "onStart", czas).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Toast.makeText(kontekst, "onResume", czas).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        zapisz(podglad.getText().toString());
        Toast.makeText(kontekst, "onPause", czas).show();
    }

    @Override
    protected void onStop() {
        super.onStop();
        Toast.makeText(kontekst, isFinishing() ? "zamykanie" : "onStop", czas).show();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Toast.makeText(kontekst, "onRestart", czas).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Toast.makeText(kontekst, "onDestroy", czas).show();
    }

    @Override
    protected void onSaveInstanceState(Bundle stan) {
        super.onSaveInstanceState(stan);
        Toast.makeText(kontekst, "onSaveInstanceState", czas).show();
    }

    private void ustawKolor(String kolor) {
        if (kolor.contains("red"))
            ekran.setBackgroundColor(0xffff0000);
        else if (kolor.contains("green"))
            ekran.setBackgroundColor(0xff00ff00);
        else if (kolor.contains("blue"))
            ekran.setBackgroundColor(0xff0000ff);
        else
            ekran.setBackgroundColor(0xffffffff);
    }

    private void zapisz(String kolor) {
        SharedPreferences prefs = getSharedPreferences(PLIK, MODE_PRIVATE);
        prefs.edit().putString(KLUCZ, kolor).apply();
    }

    private void wczytaj() {
        SharedPreferences prefs = getSharedPreferences(PLIK, MODE_PRIVATE);
        String kolor = prefs.getString(KLUCZ, "white");
        ustawKolor(kolor);
        podglad.setText(kolor);
    }
}
