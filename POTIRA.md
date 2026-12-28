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

A primeira peça, a classe `Tokenizer`, já funciona: `decodify(codify("banana"))` devolve `banana`. Falta melhorar a busca da letra ao número.

Pronto:

1. O construtor recebe o texto e monta o vocabulário uma vez só (letras únicas, em ordem). Depois disso ele fica congelado: `codify` só consulta.
2. `codify`: de texto para `int[]`. Com o vocabulário de `banana` (`a=0, b=1, n=2`), `banana` vira `[1, 0, 2, 0, 2, 0]`.
3. `decodify`: de `int[]` de volta para texto.
4. Letra ou número fora do vocabulário lança `NotInVocabularyException`. Mais tarde, na conversa, talvez vire um token reservado para "desconhecido"; não está decidido.

Próximo passo (eu escrevo):

- O mapa atual (`characters`) vai do número à letra, e o `getKey` percorre tudo para ir da letra ao número. Concluí que preciso de um segundo `HashMap`, da letra ao número, preenchido no mesmo lugar que o outro. O `stream` do `getKey` some, a exception continua, e os mapas ganham nomes que digam a direção.

Em aberto (não me dê a resposta de cara):

- As chaves do mapa da volta são `0, 1, 2, 3...`, sem buracos. Existe uma estrutura mais simples para isso?
- Renomear `codify`/`decodify` para `encode`/`decode`?

Depois vem o bigrama, que conta qual letra segue qual e sorteia a próxima conforme essas contagens.

## Sugestões ainda não confirmadas

São ideias que o Claude me deu. Não trate como decisão; pergunte quando o assunto chegar.

- **Etapas:** tokens, bigrama, classe de matriz, derivadas, rede neural, mini Transformer.
- **Treino:** nomes amazônicos no bigrama, textos sobre a Amazônia no Transformer e, por fim, diálogos `Pessoa:` / `Potira:`. Temas iniciais: lendas, animais e plantas. Usar só textos com uso permitido.
- **Organização:** `Tokenizador`, matrizes e modelo sem `System.out.println`, sem leitura de teclado e sem depender da CPL, que ficaria só na interface de terminal.
- **Full-stack, depois do bigrama:** `potira-core` (Java puro), `potira-api` (Spring Boot) e `potira-web` (Angular). O `core` nunca dependeria do Spring.
- **Visual:** pitaya `#D81E68`, rosa-flor `#FF7FAE`, verde-mata `#0E4634`, creme `#FBEFE2`, miolo `#F7B52C`; fonte Gabarito.
- **README público:** avisar que a Potira pode errar fatos, sobretudo sobre plantas medicinais e povos indígenas.
