package com.example.notatki;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> listaNotatek = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btn_dodaj = findViewById(R.id.btn_dodaj);
        ListView listaView = findViewById(R.id.listaView);
        TextView temat = findViewById(R.id.temat);
        TextView tresc = findViewById(R.id.tresc);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,R.layout.lista, listaNotatek);
        listaView.setAdapter(adapter);
        /*
            nazwa: btn_dodaj.setOnClickListener()
            opis: ustawia onClick do przycisku btn_dodaj. Pobiera temat i tresc notatki następnie dodaje je do tablicy i odświeża adapter listy
            parametry: btn_dodaj: przycisk Dodaj
            tematNotatki: pobrany teamt notatki od użytownika
            trescNotatki: pobrana tresc notatki od użytownika
            zwracany typ: "brak"
            autor: Kacper Węgrzynowicz
        */
        btn_dodaj.setOnClickListener(v->{
            String tematNotatki = temat.getText().toString();
            String trescNotatki = tresc.getText().toString();
            String notatka = tematNotatki + "\n" + trescNotatki;
            listaNotatek.add(notatka);
            adapter.notifyDataSetChanged();
        });

        /*
            nazwa: listaView.setOnItemClickListener()
            opis: ustawia OnItemclickListener do listy listaView. Pobiera pozycję klikniętego elementu listy i go usuwa
            parametry: parent listaView
            position: pozycja klikniętego elementu
            id: id klikniętego elementu
            zwracany typ: "brak"
            autor: Kacper Węgrzynowicz
        */

        listaView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                listaNotatek.remove(position);
                adapter.notifyDataSetChanged();
            }
        });

    }
}