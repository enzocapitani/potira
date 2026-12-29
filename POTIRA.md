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

## Onde estou (28/12/2026)

Este trecho envelhece: confira o código antes de confiar nele.

O `Tokenizer` está pronto e o `Bigram` já gera texto. O `Main` virou um chat simples no terminal (`Você:` / `Potira:`).

Pronto no `Tokenizer`:

1. O construtor recebe o texto e monta o vocabulário uma vez só (letras únicas, em ordem). Depois disso ele fica congelado: `codify` só consulta.
2. `codify`: de texto para `int[]`. Com o vocabulário de `banana` (`a=0, b=1, n=2`), `banana` vira `[1, 0, 2, 0, 2, 0]`.
3. `decodify`: de `int[]` de volta para texto.
4. No `codify` e no `decodify`, letra ou número fora do vocabulário lança `NotInVocabularyException`. Mais tarde, na conversa, talvez vire um token reservado para "desconhecido"; não está decidido.
5. Dois mapas, um para cada direção: `tokenPerCharacter` (entra letra, sai token) e `characterPerToken` (entra token, sai letra). O nome diz primeiro o que sai.

Pronto no `Bigram`:

1. `count`: matriz `int[][]` em que a linha é o token atual, a coluna é o próximo e a casa é quantas vezes o par apareceu. O construtor já treina com o texto do `Tokenizer`.
2. `sortition`: sorteia o próximo token respeitando as contagens. Testado com 10 mil sorteios: `0 1 3` deu 26% e 74%.
3. `response`: pega a última letra do prompt e gera até 100 letras, sempre usando a última sorteada.

A fazer (eu escrevo), nesta ordem:

1. `NullPointerException` com letra fora do vocabulário no prompt (como `?`): o `codifySingleToken` não tem a checagem do `getToken`. Eu ia resolver em 28/12: confira no código.
2. Soma 0 no `sortition`: quando nada vem depois da letra, `nextInt(0)` lança erro. A checagem precisa vir antes do `nextInt`. Teste: treinar com `tatu` e mandar `u`.
3. Enter vazio no chat: não existe última letra, e o `charAt(-1)` quebra.
4. Decidir o que a Potira responde quando não entende o prompt.
5. Fazer o commit do bigrama.

Depois: treinar com mais texto do mesmo tipo, como uma lista de nomes de bichos e plantas da Amazônia.

Refatoração futura (decidi deixar para depois):

- Trocar o `characterPerToken` pela própria lista de letras em ordem (`wordCharacters`), que já responde a mesma coisa pela posição. Dois cuidados: a lista precisa virar campo da classe, e o `get` dela com posição inválida lança erro em vez de devolver `null`.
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
