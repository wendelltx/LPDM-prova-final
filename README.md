# Lista de Compras - LPDM Prova Final (`LPDM-prova-final`)

## 1. Descrição do Projeto
Este aplicativo é uma **Lista de Compras** interativa desenvolvida em Android nativo utilizando **Jetpack Compose** e **Material 3** (sem XML de layout). Ele permite adicionar itens à lista ignorando entradas vazias, remover itens individualmente com animações suaves e acompanhar em tempo real a quantidade de itens cadastrados.

---

## 2. Tecnologias Utilizadas
- **Linguagem:** Kotlin (2.2.10)
- **UI Framework:** Jetpack Compose (Material 3)
- **Testes:** JUnit 4
- **IDE:** Android Studio 2026.2.2 (`AI-262.10968.63.2622.17032966`)
- **Gerenciador de Dependências:** Gradle (Kotlin DSL com Version Catalog)
- **Mínimo SDK:** 29 (Android 10)
- **Target SDK:** 37

---

## 3. Como Compilar e Executar o Projeto

1. **Clonar o Repositório:**
   ```bash
   git clone https://github.com/<SEU_USUARIO>/LPDM-prova-final.git
   ```
2. **Abrir no Android Studio:**
   - Abra o Android Studio, clique em `File > Open...` e selecione a pasta do projeto (`LPDM-prova-final`).
   - Aguarde o término da sincronização do Gradle (*Gradle Sync*).

3. **Executar o App:**
   - Conecte um dispositivo físico (com Depuração USB) ou inicie um emulador Android (API 29+).
   - Selecione o módulo `app` e clique em **Run** (`▶`) ou pressione `Shift + F10`.

---

## 4. Como Rodar os Testes

1. **Pelo Android Studio:**
   - Abra o arquivo `app/src/test/java/com/example/lpdm_prova_final/MensagemDoContadorTest.kt`.
   - Clique no ícone verde de execução (`▶`) ao lado da classe para rodar todos os testes JUnit.

2. **Pelo Terminal:**
   ```bash
   ./gradlew :app:testDebugUnitTest
   ```

---

## 5. Estrutura de Arquivos e Composables

### `MainActivity.kt`
- **`MainActivity`**: Activity principal responsável por aplicar o tema Material 3 (`LPDM_prova_finalTheme`) e carregar a tela principal `ListaDeComprasApp`.
- **`mensagemDoContador(quantidade: Int): String`**: Função top-level (pública e fora de composables) que utiliza `when` como expressão para retornar o texto do contador (`"Sua lista está vazia"`, `"1 item na lista"` ou `"$quantidade itens na lista"`).
- **`ListaDeComprasApp`**: Tela única com `Scaffold` e `TopAppBar`, gerenciamento de estado com `remember` (`mutableStateOf` para o texto e `mutableStateListOf` para a lista), cartão de entrada com validação (`isNotBlank()`), contador animado e `LazyColumn` com `items(itens)`.
- **`ItemCard`**: Composable reutilizável com *state hoisting* (`nome` e `onRemover`), exibindo cada item em um `Card` com `MaterialTheme.colorScheme.secondaryContainer` e botão `TextButton` para remoção.
- **`CounterBanner` e `EmptyListIllustration`**: Composables auxiliares para o banner animado do contador e a ilustração do estado vazio.

### `ui/theme/` (`Color.kt`, `Theme.kt`, `Type.kt`)
- Definição do tema **Material 3** (modos claro e escuro) e escala tipográfica utilizada via `MaterialTheme.colorScheme` e `MaterialTheme.typography`.

### `MensagemDoContadorTest.kt`
- Testes unitários em JUnit 4 validando os cenários da função `mensagemDoContador` (lista vazia, 1 item, 3 itens e múltiplos itens).

---

## 6. Diagrama Textual da Hierarquia de Composables

```text
MainActivity
└── LPDM_prova_finalTheme
    └── Scaffold
        ├── TopAppBar ("Lista de Compras" + ícone + badge numérico animado)
        └── Column (Conteúdo principal)
            ├── Surface (Cartão de entrada com animação de feedback)
            │   └── Row
            │       ├── OutlinedTextField ("Nome do item" + botão limpar)
            │       └── Button ("Adicionar")
            ├── CounterBanner (mensagemDoContador(itens.size) com AnimatedContent)
            └── Box
                ├── LazyColumn (items(itens))
                │   └── ItemCard (Card com inicial, nome e TextButton "Remover")
                └── EmptyListIllustration (exibida com AnimatedVisibility quando vazia)
```

---

## 👤 Identificação do Aluno

- **Nome**: Wendell Teixeira
- **Turma**: Informática 3º Período
- **Instituição**: UFCI-MG
