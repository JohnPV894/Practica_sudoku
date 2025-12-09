package com.example.practica_sudoku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity {
    Button opcion1;
    Button opcion2;
    Button opcion3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.menu_inicial);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        /// BOTONES
        opcion1 = findViewById(R.id.boton_nuevaPartida);
        opcion2 = findViewById(R.id.boton_puntuaciones);
        opcion3 = findViewById(R.id.boton_salir);

        opcion1.setOnClickListener(new View.OnClickListener(){///Ir a Nueva partida
            @Override
            public void onClick (View vista){
                Intent intent = new Intent(MainActivity.this, NuevaPartidaActivity.class);//De donde vengo y hacia donde voy
                startActivity(intent);
            }
        });
        opcion2.setOnClickListener(new View.OnClickListener(){///Ir a Puntuaciones
            @Override
            public void onClick (View vista){
                Intent intent = new Intent(MainActivity.this, PuntuacionesActivity.class);
                startActivity(intent);
            }
        });
        opcion3.setOnClickListener(v -> {///Ir a Salir
                finishAndRemoveTask();
            }
        );
    }
}