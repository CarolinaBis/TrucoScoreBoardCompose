# TrucoScoreBoardCompose

Aplicativo Android de placar eletrônico para partidas de Truco, o jogo de cartas brasileiro, implementado com **Jetpack Compose**. É a versão em Compose do projeto [TrucoScoreBoard](https://github.com/CarolinaBis/TrucoScoreBoard), reescrita para praticar gerenciamento de estado de interface sem uso de Views/XML.

## Funcionalidades

- Contagem de pontos independente para as equipes A e B.
- Botões para somar 1 ou 3 pontos a cada equipe.
- Aviso (via Toast) de "mão de 11" quando uma equipe atinge exatamente 11 pontos.
- Encerramento automático da partida ao atingir 12 pontos, com desabilitação dos botões e anúncio da equipe vencedora.
- Botão de reset que zera a pontuação e os sinalizadores de aviso.

## Tecnologias

- Kotlin
- Jetpack Compose (UI declarativa, sem Views/XML)
- Compose Material 3
- Android SDK (mínimo 26, compilação e alvo na versão mais recente configurada no projeto)
- Build: Gradle com Kotlin DSL (`build.gradle.kts`) e catálogo de versões (`libs.versions.toml`)

## Como executar

1. Clone o repositório:
2. Abra a pasta do projeto no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Execute o app em um emulador ou dispositivo físico com Android 8.0 (API 26) ou superior.

## Estrutura do projeto

```
TrucoScoreBoardCompose/
├── app/            # Código-fonte principal (Kotlin/Compose)
│   └── .../MainActivity.kt   # TrucoScoreBoardApp() e TeamScoreColumn()
├── gradle/         # Wrapper e catálogo de dependências do Gradle
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```
