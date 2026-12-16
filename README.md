# LIVRO VOZ — projeto Android inicial

Projeto-base Android em Kotlin + Jetpack Compose.

## Recursos planejados
- Importação local de EPUB e PDF (Storage Access Framework).
- Leitura EPUB com Readium Kotlin Toolkit.
- Leitura de PDF e extração de texto.
- OCR offline com ML Kit empacotado no APK.
- Leitura em voz alta com Android TextToSpeech.
- Preferência de tema claro/escuro e progresso local.

## Requisitos
- Android Studio compatível com Android Gradle Plugin 8.7.3.
- JDK 17.
- Android SDK 35.
- Internet apenas para baixar dependências na primeira compilação.
- Android 7.0 (API 24) ou superior.

## Gerar APK
Abra a pasta no Android Studio, aguarde a sincronização do Gradle e use:
Build > Build Bundle(s) / APK(s) > Build APK(s).

O APK de depuração ficará em `app/build/outputs/apk/debug/app-debug.apk`.

## Observação importante
Este é o esqueleto inicial do projeto, não um APK compilado nem uma versão final funcional. A integração completa dos navegadores EPUB/PDF, extração de texto, OCR por página e serviço de áudio em segundo plano ainda precisa ser implementada e testada em aparelho Android.


## Compilar sem computador (pelo celular)
1. Crie uma conta no GitHub, se ainda não tiver.
2. No navegador do celular, crie um repositório novo e envie o conteúdo deste ZIP.
3. Abra a aba **Actions** do repositório.
4. Se solicitado, habilite os workflows e execute **Build LIVRO VOZ APK**.
5. Quando terminar, abra a execução concluída e baixe o artefato `LIVRO-VOZ-debug-apk`.
6. Extraia o ZIP do artefato e instale `app-debug.apk` no Android.

A compilação ocorre nos servidores do GitHub. O primeiro build pode revelar ajustes de dependências que precisem ser feitos.
