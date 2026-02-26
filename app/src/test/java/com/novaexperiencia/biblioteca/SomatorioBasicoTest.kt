package com.novaexperiencia.biblioteca

import org.junit.Test
import org.junit.Assert.assertEquals

/**
 * Conjunto mínimo de testes locais apenas para validar operações simples de cálculo.
 * Esses testes rodam na máquina de desenvolvimento e ajudam a garantir o comportamento esperado.
 */
class SomatorioBasicoTest {

    @Test
    fun soma_basica_deve_retornar_valor_esperado() {
        val resultado = 2 + 2
        assertEquals(4, resultado)
    }
}

