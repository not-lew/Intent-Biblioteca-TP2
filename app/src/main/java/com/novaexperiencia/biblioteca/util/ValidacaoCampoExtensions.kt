package com.novaexperiencia.biblioteca.util

import android.text.Editable
import android.text.TextWatcher
import com.google.android.material.textfield.TextInputLayout

/**
 * Resultado da validação de um campo: mensagem de erro ou null se válido.
 */
typealias ResultadoValidacao = String?

/**
 * Adiciona um [TextWatcher] que valida o conteúdo em tempo real e exibe o erro
 * no [TextInputLayout] (borda e texto de erro abaixo do campo).
 * [validar] é chamada após cada alteração de texto; retorne null quando válido.
 */
fun TextInputLayout.validarEmTempoReal(validar: (String) -> ResultadoValidacao) {
    editText?.addTextChangedListener(object : TextWatcher {
        override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
        override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        override fun afterTextChanged(s: Editable?) {
            val texto = s?.toString()?.trim().orEmpty()
            val erro = validar(texto)
            isErrorEnabled = erro != null
            error = erro
        }
    })
}
