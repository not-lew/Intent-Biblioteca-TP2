package com.novaexperiencia.biblioteca.util

import com.google.android.material.textfield.TextInputLayout

/**
 * Retorna o texto digitado no campo de forma segura, nunca nulo.
 * Evita NPE quando o EditText interno ainda não foi inflado ou foi destruído.
 */
fun TextInputLayout.textoOuVazio(): String =
    editText?.text?.toString()?.trim().orEmpty()
