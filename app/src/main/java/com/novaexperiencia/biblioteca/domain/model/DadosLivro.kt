package com.novaexperiencia.biblioteca.domain.model

/**
 * Representa os dados mínimos de um livro capturados pelo formulário de cadastro.
 * Uso imutável para evitar estado inconsistente entre telas.
 */
data class DadosLivro(
    val titulo: String,
    val autor: String
) {
    companion object {
        val VAZIO = DadosLivro(titulo = "", autor = "")
    }
}
