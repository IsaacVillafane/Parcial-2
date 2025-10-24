package com.example.parcial2;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PokemonAdapter adapter;
    private List<Pokemon> listaPokemones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.rcv_pokemones);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        listaPokemones = obtenerPokemones();
        adapter = new PokemonAdapter(this, listaPokemones);
        recyclerView.setAdapter(adapter);
    }

    private List<Pokemon> obtenerPokemones() {
        List<Pokemon> pokemones = new ArrayList<>();

        pokemones.add(new Pokemon(
                "Pikachu",
                "Eléctrico",
                "Pikachu almacena electricidad en sus mejillas y puede liberar potentes rayos eléctricos.",
                R.drawable.v_img_pikachu));

        pokemones.add(new Pokemon(
                "Charizard",
                "Fuego / Volador",
                "Charizard lanza fuego tan caliente que puede derretir rocas. Le gusta enfrentarse a rivales fuertes.",
                R.drawable.v_img_charizard));

        pokemones.add(new Pokemon(
                "Bulbasaur",
                "Planta / Veneno",
                "Desde que nace, lleva una semilla en su lomo que crece a medida que él también lo hace.",
                R.drawable.v_img_bulbasaur));

        pokemones.add(new Pokemon(
                "Squirtle",
                "Agua",
                "Squirtle dispara chorros de agua con precisión. Su caparazón le sirve como defensa.",
                R.drawable.v_img_squirtle));

        pokemones.add(new Pokemon(
                "Jigglypuff",
                "Normal / Hada",
                "Jigglypuff canta una melodía tan dulce que adormece a cualquiera que la escuche.",
                R.drawable.v_img_jigglypuff));

        pokemones.add(new Pokemon(
                "Snorlax",
                "Normal",
                "Snorlax duerme la mayor parte del tiempo y solo se despierta para comer en grandes cantidades.",
                R.drawable.v_img_snorlax));

        pokemones.add(new Pokemon(
                "Eevee",
                "Normal",
                "Eevee posee un código genético inestable que le permite evolucionar de muchas maneras distintas.",
                R.drawable.v_img_eevee));

        pokemones.add(new Pokemon(
                "Gengar",
                "Fantasma / Veneno",
                "Gengar se esconde en las sombras de la gente y roba su calor para alimentarse.",
                R.drawable.v_img_gengar));

        pokemones.add(new Pokemon(
                "Lucario",
                "Lucha / Acero",
                "Lucario puede detectar las ondas de aura y anticipar los movimientos del enemigo.",
                R.drawable.v_img_lucario));

        pokemones.add(new Pokemon(
                "Mewtwo",
                "Psíquico",
                "Mewtwo fue creado mediante manipulación genética y posee un poder psíquico abrumador.",
                R.drawable.v_img_mewtwo));

        return pokemones;
    }
}

