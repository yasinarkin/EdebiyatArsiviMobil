package com.example.edebiyatarsivimobil;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class OkumaActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Bu satır tasarımı ekrana bağlar
        setContentView(R.layout.activity_okuma);

        // XML'deki bileşenleri tanımlıyoruz
        TextView baslik = findViewById(R.id.txtBaslik);
        TextView sair = findViewById(R.id.txtSair);
        TextView icerik = findViewById(R.id.txtIcerik);

        // Ana ekrandan gelen eser adını alıyoruz
        String gelenEser = getIntent().getStringExtra("eserAdi");
        baslik.setText(gelenEser);

        // Seçilen esere göre içeriği dolduruyoruz
        if (gelenEser != null) {
            if (gelenEser.equals("Ahmak Islatan")) {
                sair.setText("Özdemir Asaf");
            } else if (gelenEser.equals("Leyl")) {
                sair.setText("Yasin");
            } else {
                sair.setText("Bilinmeyen Şair");
                icerik.setText("Eser içeriği bulunamadı.");
            }
        }
    }
}