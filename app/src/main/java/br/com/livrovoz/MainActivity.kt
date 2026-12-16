package br.com.livrovoz

import android.os.Bundle
import android.speech.tts.TextToSpeech
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.util.Locale

class MainActivity : ComponentActivity(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var ttsReady = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)
        setContent { LivroVozApp(
            onSpeak = { text -> if (ttsReady) tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "livrovoz") },
            onStop = { tts?.stop() }
        ) }
    }

    override fun onInit(status: Int) {
        ttsReady = status == TextToSpeech.SUCCESS
        if (ttsReady) {
            tts?.language = Locale("pt", "BR")
        }
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        super.onDestroy()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun LivroVozApp(onSpeak: (String) -> Unit, onStop: () -> Unit) {
    var dark by remember { mutableStateOf(false) }
    var selectedName by remember { mutableStateOf("Nenhum livro selecionado") }
    var sampleText by remember {
        mutableStateOf("Bem-vindo ao LIVRO VOZ. Aqui você poderá importar seus livros digitais e ouvi-los em português, mesmo sem conexão com a internet.")
    }
    val imported = remember { mutableStateListOf<String>() }
    val picker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri ->
        uri?.let {
            selectedName = it.lastPathSegment ?: "Documento selecionado"
            if (!imported.contains(selectedName)) imported.add(selectedName)
            // Próxima etapa: resolver o documento, extrair texto e abrir o navegador EPUB/PDF.
        }
    }

    MaterialTheme(colorScheme = if (dark) darkColorScheme() else lightColorScheme()) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("LIVRO VOZ") },
                    actions = {
                        TextButton(onClick = { dark = !dark }) {
                            Text(if (dark) "Modo claro" else "Modo escuro")
                        }
                    }
                )
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding).padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                item {
                    Text("Sua biblioteca", style = MaterialTheme.typography.headlineSmall)
                    Text("Leia e escute seus livros offline.", style = MaterialTheme.typography.bodyMedium)
                }
                item {
                    Button(
                        onClick = { picker.launch(arrayOf("application/epub+zip", "application/pdf")) },
                        modifier = Modifier.fillMaxWidth()
                    ) { Text("Importar EPUB ou PDF") }
                }
                item {
                    ElevatedCard {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("Leitura por voz", style = MaterialTheme.typography.titleLarge)
                            Text(selectedName)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Button(onClick = { onSpeak(sampleText) }) { Text("Ouvir demonstração") }
                                OutlinedButton(onClick = onStop) { Text("Parar") }
                            }
                            Text(
                                "A voz utilizada será a instalada no Android. Para uso sem internet, configure e baixe uma voz português (Brasil) no mecanismo de síntese de voz do aparelho.",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
                item { Text("Livros adicionados", style = MaterialTheme.typography.titleMedium) }
                if (imported.isEmpty()) {
                    item { Text("Sua biblioteca ainda está vazia.") }
                } else {
                    items(imported) { name ->
                        ListItem(headlineContent = { Text(name) }, supportingContent = { Text("Importado localmente — leitor em integração") })
                        HorizontalDivider()
                    }
                }
                item {
                    Text(
                        "Versão inicial de interface. A abertura completa de EPUB/PDF, OCR por página, salvamento de progresso e áudio em segundo plano serão implementados nas próximas etapas.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}
