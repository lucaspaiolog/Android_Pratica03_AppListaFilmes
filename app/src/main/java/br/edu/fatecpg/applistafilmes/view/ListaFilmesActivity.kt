package br.edu.fatecpg.applistafilmes.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.edu.fatecpg.applistafilmes.R
import br.edu.fatecpg.applistafilmes.adapter.FilmeAdapter
import br.edu.fatecpg.applistafilmes.model.FilmeDaoImpl

class ListaFilmesActivity : AppCompatActivity(R.layout.activity_lista_filmes) {
    private val dao = FilmeDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val rvFilmes = findViewById<RecyclerView>(R.id.rv_filmes)
        rvFilmes.layoutManager = LinearLayoutManager(this)
        rvFilmes.adapter = FilmeAdapter(dao.obterFilmes())
    }
}
