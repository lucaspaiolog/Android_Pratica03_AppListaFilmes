package br.edu.fatecpg.applistafilmes.model

data class Filme(
    val titulo: String,
    val genero: List<String>,
    val avaliacao: MutableList<String>
)
