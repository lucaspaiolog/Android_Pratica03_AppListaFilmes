package br.edu.fatecpg.applistafilmes.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.applistafilmes.R
import br.edu.fatecpg.applistafilmes.model.Filme

class FilmeAdapter(private val filmes: List<Filme>) :
    RecyclerView.Adapter<FilmeAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo = itemView.findViewById<TextView>(R.id.txv_nome_filme)
        val genero = itemView.findViewById<TextView>(R.id.txv_genero_filme)
        val avaliacao = itemView.findViewById<TextView>(R.id.txv_avaliacao_filme)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_filme, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val filme = filmes[position]
        holder.titulo.text = filme.titulo
        holder.genero.text = filme.genero.joinToString(", ")
        holder.avaliacao.text = "Avaliação: ${filme.avaliacao}/10"
    }

    override fun getItemCount(): Int = filmes.size
}