package com.novaexperiencia.biblioteca.ui.cadastro

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.novaexperiencia.biblioteca.databinding.TelaCadastroLivroLayoutBinding
import com.novaexperiencia.biblioteca.domain.model.DadosLivro
import com.novaexperiencia.biblioteca.ui.resumo.LivroResumoActivity
import com.novaexperiencia.biblioteca.util.textoOuVazio
import com.novaexperiencia.biblioteca.util.validarEmTempoReal

/**
 * Tela responsável por capturar os dados básicos do livro que o usuário deseja registrar.
 * Os campos usam [TextInputLayout] no estilo OutlinedBox com ícones e validação em tempo real
 * via [validarEmTempoReal]; a navegação só ocorre quando o formulário está válido.
 */
class LivroCadastroActivity : AppCompatActivity() {

    private lateinit var binding: TelaCadastroLivroLayoutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = TelaCadastroLivroLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarInsets()
        configurarValidacaoEmTempoReal()
        configurarBotoes()
    }

    private fun configurarInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(binding.containerTelaCadastro) { view, windowInsets ->
            val insets = windowInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(insets.left, insets.top, insets.right, insets.bottom)
            windowInsets
        }
    }

    /**
     * TextWatcher implícito: a cada alteração de texto, o campo exibe erro (borda vermelha e mensagem)
     * quando a validação falha, e limpa o erro quando o conteúdo fica válido.
     */
    private fun configurarValidacaoEmTempoReal() {
        binding.tituloLivroInputLayout.validarEmTempoReal { texto ->
            ValidacaoFormularioLivro.validarTitulo(texto) { getString(it) }
        }
        binding.autorLivroInputLayout.validarEmTempoReal { texto ->
            ValidacaoFormularioLivro.validarAutor(texto) { getString(it) }
        }
    }

    private fun configurarBotoes() {
        binding.botaoRegistrarLivro.setOnClickListener {
            atualizarExibicaoDeErros()
        }

        binding.fabAvancarParaDetalhes.setOnClickListener {
            if (formularioValido()) {
                abrirTelaResumo(lerDadosDoFormulario())
            } else {
                atualizarExibicaoDeErros()
            }
        }
    }

    /**
     * Força a exibição do estado de erro em todos os campos conforme as regras atuais,
     * para que o usuário veja o que corrigir ao tentar avançar ou registrar.
     */
    private fun atualizarExibicaoDeErros() {
        val titulo = binding.tituloLivroInputLayout.textoOuVazio()
        val autor = binding.autorLivroInputLayout.textoOuVazio()

        ValidacaoFormularioLivro.validarTitulo(titulo) { getString(it) }.let { erro ->
            binding.tituloLivroInputLayout.isErrorEnabled = erro != null
            binding.tituloLivroInputLayout.error = erro
        }
        ValidacaoFormularioLivro.validarAutor(autor) { getString(it) }.let { erro ->
            binding.autorLivroInputLayout.isErrorEnabled = erro != null
            binding.autorLivroInputLayout.error = erro
        }
    }

    private fun formularioValido(): Boolean {
        val titulo = binding.tituloLivroInputLayout.textoOuVazio()
        val autor = binding.autorLivroInputLayout.textoOuVazio()
        return ValidacaoFormularioLivro.validarTitulo(titulo) { getString(it) } == null &&
            ValidacaoFormularioLivro.validarAutor(autor) { getString(it) } == null
    }

    private fun lerDadosDoFormulario(): DadosLivro = DadosLivro(
        titulo = binding.tituloLivroInputLayout.textoOuVazio(),
        autor = binding.autorLivroInputLayout.textoOuVazio()
    )

    private fun abrirTelaResumo(dados: DadosLivro) {
        startActivity(
            Intent(this, LivroResumoActivity::class.java).apply {
                putExtra(LivroResumoActivity.EXTRA_TITULO_LIVRO, dados.titulo)
                putExtra(LivroResumoActivity.EXTRA_AUTOR_LIVRO, dados.autor)
            }
        )
    }
}
