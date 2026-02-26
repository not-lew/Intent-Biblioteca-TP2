package com.novaexperiencia.biblioteca.ui.resumo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.novaexperiencia.biblioteca.R
import com.novaexperiencia.biblioteca.databinding.TelaResumoLivroLayoutBinding

/**
 * Tela que apresenta um resumo simples das informações do livro encaminhadas pela tela anterior.
 * Valores nulos ou em branco são substituídos por mensagens padrão para manter a interface coerente.
 */
class LivroResumoActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_TITULO_LIVRO = "EXTRA_TITULO_LIVRO"
        const val EXTRA_AUTOR_LIVRO = "EXTRA_AUTOR_LIVRO"
    }

    private lateinit var binding: TelaResumoLivroLayoutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = TelaResumoLivroLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarInsets()
        configurarConteudo()
        binding.fabRetornarCadastro.setOnClickListener { finish() }
    }

    private fun configurarInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.containerTelaResumo) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            windowInsets
        }
    }

    /**
     * Preenche os textos com os extras recebidos, usando fallbacks seguros
     * para evitar exibição de "null" ou tela em branco em caso de Intent inválido.
     */
    private fun configurarConteudo() {
        val titulo = intent.getStringExtra(EXTRA_TITULO_LIVRO)
        val autor = intent.getStringExtra(EXTRA_AUTOR_LIVRO)

        binding.textoTituloLivroResumo.text =
            titulo.takeIf { !it.isNullOrBlank() } ?: getString(R.string.texto_titulo_nao_informado)
        binding.textoAutorLivroResumo.text =
            autor.takeIf { !it.isNullOrBlank() } ?: getString(R.string.texto_autor_nao_informado)
    }
}
