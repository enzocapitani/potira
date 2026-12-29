<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="assets/potira-logo-fundo-escuro.svg">
    <img src="assets/potira-logo.svg" alt="Potira" width="380">
  </picture>
</p>

<p align="center">
  <strong>Um mini modelo de linguagem em Java puro, para conversar sobre a Amazônia.</strong>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-D81E68" alt="Java 21">
  <img src="https://img.shields.io/badge/depend%C3%AAncias-nenhuma-0E4634" alt="Nenhuma dependência">
  <img src="https://img.shields.io/badge/status-em%20constru%C3%A7%C3%A3o-F7B52C" alt="Em construção">
</p>

*Potira* significa "flor" em tupi. O projeto constrói um modelo de linguagem desde o começo, sem bibliotecas de matemática ou de IA: cada peça é escrita à mão, para entender como ela funciona por dentro.

Hoje a Potira aprende quais letras costumam vir depois de quais e gera texto uma letra por vez. A meta é que ela converse sobre temas amazônicos.

## Progresso

<p align="center">
  <img src="assets/progresso-2.svg" alt="Flor com uma pétala completa e a segunda em andamento" width="200">
</p>

<p align="center"><em>Cada etapa concluída preenche uma parte da flor. A última é o miolo.</em></p>

| | Etapa | O que entrega | Situação |
|:-:|---|---|---|
| 1 | **Tokenizer** | Transforma texto em números, e números em texto | ✅ Concluída |
| 2 | **Bigrama** | Prevê a próxima letra a partir da atual | 🌱 Em andamento |
| 3 | **Matrizes** | A base de cálculo da rede neural | Planejada |
| 4 | **Derivadas** | Como o modelo descobre para que lado melhorar | Planejada |
| 5 | **Rede neural** | Aprende padrões em vez de só contar pares | Planejada |
| 6 | **Mini Transformer** | Usa o contexto da conversa, não só a última letra | Planejada |

**Na etapa atual:**

- [x] Contar os pares de letras do texto de treino
- [x] Sortear a próxima letra respeitando as contagens
- [x] Conversar pelo terminal
- [ ] Responder a letras que ela não conhece sem encerrar o programa
- [ ] Aceitar uma mensagem vazia sem encerrar o programa
- [ ] Treinar com nomes de bichos e plantas da Amazônia

## Como rodar

Você precisa do Git e do JDK 21 ou mais recente.

```bash
git clone https://github.com/enzocapitani/potira.git
cd potira
javac -encoding UTF-8 -d out -sourcepath src src/Main.java
java -cp out Main
```

Uma conversa de hoje:

```text
Você: m
Potira: inha, minha minhefe.
Você: b
Potira: oa minhefe.
```

Ainda não faz sentido, e é o esperado: ela foi treinada com uma única frase, `boa, minha chefe.`. Como a resposta é sorteada, a sua será diferente.

Por enquanto, use só letras minúsculas que aparecem nessa frase. Qualquer outro caractere no fim da mensagem, ou uma mensagem vazia, encerra o programa. Para sair, use `Ctrl+C`.

## Como funciona

Um exemplo com a palavra `banana`:

**1. O texto vira números.** O `Tokenizer` dá um número a cada letra diferente, em ordem: `a=0`, `b=1`, `n=2`. Assim, `banana` vira `[1, 0, 2, 0, 2, 0]`.

**2. O modelo conta os pares.** O `Bigram` anota quantas vezes cada letra veio depois de outra:

| atual ↓ / próxima → | a | b | n |
|:-:|:-:|:-:|:-:|
| **a** | 0 | 0 | 2 |
| **b** | 1 | 0 | 0 |
| **n** | 2 | 0 | 0 |

**3. A próxima letra é sorteada.** Quanto mais um par apareceu, maior a chance de ele sair. A letra sorteada vira a atual, e o processo se repete até 100 letras, ou até chegar a uma letra que nunca teve sucessora.

## Estrutura

```text
src/
├── Main.java                            chat no terminal
├── token/Tokenizer.java                 texto ↔ números
├── bigram/Bigram.java                   contagem, sorteio e geração
└── exception/NotInVocabularyException.java
```

## Limites

A Potira é um projeto de estudo. Ela gera texto a partir de padrões e não sabe o que é verdade, então não a use como fonte de informação, principalmente sobre plantas medicinais e povos indígenas.

## Autor

Feito por [Enzo Capitani](https://github.com/enzocapitani).
