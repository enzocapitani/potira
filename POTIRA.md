# Potira

Mini modelo de linguagem em Java puro, projeto de portfólio do Enzo. O modelo aprende a prever a próxima letra e gera texto assim. A meta é conversar sobre temas amazônicos. "Potira" significa "flor" em tupi.

## Como trabalhar comigo

**Eu escrevo o código. Você ensina.** O objetivo do projeto é eu aprender construindo cada peça.

- Não crie nem edite código do projeto, e não entregue a solução pronta no chat, a menos que eu peça isso claramente.
- Explique o conceito, dê uma dica por vez e deixe o próximo passo comigo. Se eu continuar travado, dê uma dica mais direta.
- Para ilustrar, use exemplos pequenos com números ou palavras (como `banana`), diferentes do código que eu preciso escrever.
- Na revisão, leia o código, rode se ajudar, aponte onde está o problema e por quê. A correção é minha.
- Responda em português. Ao usar um termo técnico novo, explique em uma frase.
- Já vi derivadas. Não presuma que domino matrizes, probabilidade ou redes neurais: pergunte antes.

## Decidido

- Java puro: sem bibliotecas de terceiros para matemática ou IA.
- O nome é Potira (antes era Bloom).
- O tema das conversas é a Amazônia.
- Quero usar a [CPL](https://github.com/enzocapitani/CPL), minha biblioteca de console (Java 21, MIT, sem dependências).
- O símbolo é uma flor de 5 pétalas em forma de token, com miolo amarelo.

## Onde estou (31/12/2026)

Este trecho envelhece: confira o código antes de confiar nele.

O `Tokenizer` e o `Bigram` funcionam e estão commitados. O `Main` é um chat simples no terminal (`Você:` / `Potira:`), e os prompts que derrubavam o chat já estão resolvidos.

Pronto no `Tokenizer`:

1. O construtor recebe o texto e monta o vocabulário uma vez só (letras únicas, em ordem). Depois disso ele fica congelado: `codify` só consulta.
2. `codify`: de texto para `int[]`. Com o vocabulário de `banana` (`a=0, b=1, n=2`), `banana` vira `[1, 0, 2, 0, 2, 0]`. Letra fora do vocabulário lança `NotInVocabularyException`.
3. `decodify`: de `int[]` de volta para texto.
4. Uma lista só, `characters`, no lugar dos dois mapas: a posição da letra é o token dela. `indexOf` vai de letra para token (devolve `-1` se não achar) e `get` vai de token para letra (lança erro se a posição não existir).

Pronto no `Bigram`:

1. `count`: matriz `int[][]` em que a linha é o token atual, a coluna é o próximo e a casa é quantas vezes o par apareceu. O construtor já treina com o texto do `Tokenizer`.
2. `sortition`: sorteia o próximo token respeitando as contagens. Testado com 10 mil sorteios: `0 1 3` deu 26% e 74%. Quando nada vem depois da letra, devolve `-1` e a geração para. Testado com `tatu` e prompt `u`: resposta vazia, sem erro.
3. `response`: procura no prompt, da direita para a esquerda, a primeira letra conhecida e gera até 100 letras a partir dela, sempre usando a última sorteada. Prompt vazio lança `EmptyPromptException`; prompt sem nenhuma letra conhecida lança `NotInVocabularyException`. O `Main` captura as duas, mostra o aviso e o chat continua.

Pronto no treino com arquivo (commit `4fb13f8`): o `LoadString` lê o `nomes.txt` (um nome por linha) e só declara `throws IOException`. Quem captura é o `Main`, que avisa e encerra. O alfabeto reserva saiu. Testado sem o arquivo: aparece só a mensagem, sem stack trace.

Em andamento, ainda sem commit: tirar o `\r` do texto. **No momento o programa quebra ao abrir**, com `NotInVocabularyException`. O `if` com `c != '\r'` no construtor do `Tokenizer` tirou o `\r` da lista `characters`, mas o texto em `vocabulary` ainda tem `\r`, e o `Bigram` passa esse texto para o `codify`.

A fazer (eu escrevo), nesta ordem:

1. Tirar o `\r` do texto antes de qualquer classe usar, e voltar o `if` do `Tokenizer` como era. Falta eu decidir em qual classe (dica: qual delas lida com arquivo?). Procurar na `String` um método que troca um pedaço do texto; ele devolve uma `String` nova. Teste: o chat abre e o `getVocabularySize()` dá 26 (com `\r`, dava 27).
2. Limpeza: import de `FileNotFoundException` sem uso no `Main` e no `LoadString`; `String vocabulary = null` pode nascer dentro do `try`; a mensagem de erro diz "não foi encontrado" mesmo quando o arquivo existe, mas não pode ser lido.
3. Fazer o commit.
4. No `decodify`, a checagem de `null` não funciona mais: com token inválido, o `get` lança `IndexOutOfBoundsException` antes. O `decodifySingleToken` também não checa.

Refatoração futura (decidi deixar para depois):

- No `count`, a variável `probabilities` guarda contagens, não probabilidades: renomear.

Em aberto:

- Renomear `codify`/`decodify` para `encode`/`decode`?

## Sugestões ainda não confirmadas

São ideias que o Claude me deu. Não trate como decisão; pergunte quando o assunto chegar.

- **Etapas:** tokens, bigrama, classe de matriz, derivadas, rede neural, mini Transformer.
- **Treino:** nomes amazônicos no bigrama, textos sobre a Amazônia no Transformer e, por fim, diálogos `Pessoa:` / `Potira:`. Temas iniciais: lendas, animais e plantas. Usar só textos com uso permitido.
- **Organização:** `Tokenizador`, matrizes e modelo sem `System.out.println`, sem leitura de teclado e sem depender da CPL, que ficaria só na interface de terminal.
- **Full-stack, depois do bigrama:** `potira-core` (Java puro), `potira-api` (Spring Boot) e `potira-web` (Angular). O `core` nunca dependeria do Spring.
- **Visual:** pitaya `#D81E68`, rosa-flor `#FF7FAE`, verde-mata `#0E4634`, creme `#FBEFE2`, miolo `#F7B52C`; fonte Gabarito.
- **README público:** avisar que a Potira pode errar fatos, sobretudo sobre plantas medicinais e povos indígenas.
