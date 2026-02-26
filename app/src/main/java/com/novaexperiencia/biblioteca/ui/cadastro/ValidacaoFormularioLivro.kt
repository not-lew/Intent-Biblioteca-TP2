package com.novaexperiencia.biblioteca.ui.cadastro

import com.novaexperiencia.biblioteca.R
import com.novaexperiencia.biblioteca.util.ResultadoValidacao

/**
 * Regras de validação do formulário de cadastro de livro.
 * Título e autor são obrigatórios e devem ter no mínimo 2 caracteres.
 */
object ValidacaoFormularioLivro {

    private const val TAMANHO_MINIMO = 2

    fun validarTitulo(titulo: String, getString: (Int) -> String): ResultadoValidacao = when {
        titulo.isBlank() -> getString(R.string.erro_titulo_obrigatorio)
        titulo.length < TAMANHO_MINIMO -> getString(R.string.erro_titulo_curto)
        else -> null
    }

    fun validarAutor(autor: String, getString: (Int) -> String): ResultadoValidacao = when {
        autor.isBlank() -> getString(R.string.erro_autor_obrigatorio)
        autor.length < TAMANHO_MINIMO -> getString(R.string.erro_autor_curto)
        else -> null
    }
}
