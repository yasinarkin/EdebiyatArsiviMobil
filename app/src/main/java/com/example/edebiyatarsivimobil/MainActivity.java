package com.example.edebiyatarsivimobil;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // Şiir başlıklarını bir diziye ekliyoruz
    String[] eserler = {"Ahmak Islatan", "Leyl", "Etiler Koğuşu", "Beklenen"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView liste = findViewById(R.id.listeEserler);

        // Listeyi ekranda göstermek için bir aracı (Adapter) kullanıyoruz
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, eserler);
        liste.setAdapter(adapter);

        // Listeden bir esere tıklandığında ne olacağını belirliyoruz
        liste.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Tıklanan eserin adını alıyoruz
                String secilenEser = eserler[position];

                // İkinci ekrana (OkumaActivity) geçiş yapıyoruz
                Intent gecis = new Intent(MainActivity.this, OkumaActivity.class);
                gecis.putExtra("eserAdi", secilenEser); // Eser adını diğer ekrana gönderiyoruz
                startActivity(gecis);
            }
        });
    }
}