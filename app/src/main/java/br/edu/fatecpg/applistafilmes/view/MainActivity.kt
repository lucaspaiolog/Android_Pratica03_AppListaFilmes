package br.edu.fatecpg.applistafilmes.view

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.edu.fatecpg.applistafilmes.R
import br.edu.fatecpg.applistafilmes.model.Filme
import br.edu.fatecpg.applistafilmes.model.FilmeDaoImpl
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(R.layout.activity_main) {

    private val dao = FilmeDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtNomeFilme = findViewById<EditText>(R.id.edt_nome_filme)
        val btnCadastrar = findViewById<Button>(R.id.btn_cadastrar)
        val cbxComedia = findViewById<CheckBox>(R.id.cbx_comedia)
        val cbxAcao = findViewById<CheckBox>(R.id.cbx_acao)
        val cbxTerror = findViewById<CheckBox>(R.id.cbx_terror)
        val cbxRomance = findViewById<CheckBox>(R.id.cbx_romance)
        val skbAvaliacao = findViewById<SeekBar>(R.id.skb_avaliacao)
        val fabAvanca = findViewById<FloatingActionButton>(R.id.fab_avanca)

        val tvValorAvaliacao = findViewById<TextView>(R.id.txv_valor_avaliacao)

        skbAvaliacao.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                val nota = progress / 10.0
                tvValorAvaliacao.text = "$nota / 10"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnCadastrar.setOnClickListener {
            val generos = mutableListOf<String>()
            if (cbxComedia.isChecked) generos.add(cbxComedia.text.toString())
            if (cbxAcao.isChecked) generos.add(cbxAcao.text.toString())
            if (cbxTerror.isChecked) generos.add(cbxTerror.text.toString())
            if (cbxRomance.isChecked) generos.add(cbxRomance.text.toString())

            val nomeFilme = edtNomeFilme.text.toString()

            val avaliacao = skbAvaliacao.progress / 10.0

            if (nomeFilme.isBlank()) {
                Toast.makeText(this, "Digite o nome do filme!", Toast.LENGTH_SHORT).show()
            } else {
                val filme = Filme(nomeFilme, generos, avaliacao)
                dao.salvar(filme)

                AlertDialog.Builder(this)
                    .setTitle("Sucesso")
                    .setMessage("Filme cadastrado com sucesso!")
                    .setPositiveButton("OK", null)
                    .show()

                edtNomeFilme.text.clear()
                cbxComedia.isChecked = false
                cbxAcao.isChecked = false
                cbxTerror.isChecked = false
                cbxRomance.isChecked = false
                skbAvaliacao.progress = 0
                tvValorAvaliacao.text = "0.0 / 10"
            }
        }

        fabAvanca.setOnClickListener {
            startActivity(Intent(this, ListaFilmesActivity::class.java))
        }
    }
}