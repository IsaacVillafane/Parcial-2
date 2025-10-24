package com.example.parcial2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class DetalleActivity extends AppCompatActivity {

    private Button btnCerrarSesion;
    ImageView imgDetalle;
    TextView txtNombreDetalle, txtTipoDetalle, txtDescripcionDetalle;

    public static final String DATA_USER_CACHE = "DataUser";
    private static final int MODO_PRIVADO = Context.MODE_PRIVATE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle);

        imgDetalle = findViewById(R.id.imgDetalle);
        txtNombreDetalle = findViewById(R.id.txtNombreDetalle);
        txtTipoDetalle = findViewById(R.id.txtTipoDetalle);
        txtDescripcionDetalle = findViewById(R.id.txtDescripcionDetalle);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String nombre = extras.getString("nombre");
            String tipo = extras.getString("tipo");
            String descripcion = extras.getString("descripcion");
            int imagen = extras.getInt("imagen");

            txtNombreDetalle.setText(nombre);
            txtTipoDetalle.setText("Tipo: " + tipo);
            txtDescripcionDetalle.setText(descripcion);
            imgDetalle.setImageResource(imagen);
        }

        btnCerrarSesion = findViewById(R.id.btnCerrarSesion);

        SharedPreferences prefs = getSharedPreferences(DATA_USER_CACHE, Context.MODE_PRIVATE);

        btnCerrarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                SharedPreferences.Editor editor = prefs.edit();
                editor.clear();
                editor.apply();

                Toast.makeText(DetalleActivity.this, "Sesión cerrada correctamente", Toast.LENGTH_SHORT).show();

                Intent i = new Intent(DetalleActivity.this, LoginActivity.class);
                i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(i);

                finish();
            }
        });

    }
}
