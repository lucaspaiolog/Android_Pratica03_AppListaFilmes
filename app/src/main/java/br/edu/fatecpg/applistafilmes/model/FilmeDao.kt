package br.edu.fatecpg.applistafilmes.model

interface FilmeDao {
    fun adicionarFilme(filme: Filme)
    fun obterFilmes(): List<Filme>
    fun salvar(filme: br.edu.fatecpg.applistafilmes.model.Filme)
}