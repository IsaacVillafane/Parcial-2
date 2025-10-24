package com.example.parcial2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PokemonAdapter extends RecyclerView.Adapter<PokemonAdapter.ViewHolder> {

    private Context context;
    private List<Pokemon> listaPokemones;

    public PokemonAdapter(Context context, List<Pokemon> listaPokemones) {
        this.context = context;
        this.listaPokemones = listaPokemones;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_pokemon, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Pokemon p = listaPokemones.get(position);
        holder.txtNombre.setText(p.getNombre());
        holder.txtTipo.setText("Tipo: " + p.getTipo());
        holder.imgPokemon.setImageResource(p.getImagen());

        holder.btnDetalle.setOnClickListener(v -> {
            Intent i = new Intent(context, DetalleActivity.class);
            i.putExtra("nombre", p.getNombre());
            i.putExtra("tipo", p.getTipo());
            i.putExtra("descripcion", p.getDescripcion());
            i.putExtra("imagen", p.getImagen());
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return listaPokemones.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPokemon;
        TextView txtNombre, txtTipo;
        Button btnDetalle;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPokemon = itemView.findViewById(R.id.imgPokemon);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtTipo = itemView.findViewById(R.id.txtTipo);
            btnDetalle = itemView.findViewById(R.id.btnDetalle);
        }
    }
}
