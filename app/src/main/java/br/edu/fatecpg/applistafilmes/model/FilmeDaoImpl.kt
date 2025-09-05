package br.edu.fatecpg.applistafilmes.model

class FilmeDaoImpl : FilmeDao {
    private val filmes = mutableListOf<Filme>()

    override fun adicionarFilme(filme: Filme) {
        filmes.add(filme)
    }

    override fun obterFilmes(): List<Filme> = filmes
}