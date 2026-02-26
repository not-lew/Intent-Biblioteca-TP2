package com.novaexperiencia.biblioteca

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Verificações básicas executadas em um dispositivo ou emulador real
 * para confirmar se o contexto do aplicativo está configurado corretamente.
 */
@RunWith(AndroidJUnit4::class)
class AmbienteAplicacaoInstrumentadoTest {

    @Test
    fun pacote_da_aplicacao_deve_ser_valido() {
        val appContext = InstrumentationRegistry.getInstrumentation().targetContext
        assertEquals("com.novaexperiencia.biblioteca", appContext.packageName)
    }
}

