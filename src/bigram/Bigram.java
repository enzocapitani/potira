package bigram;

import java.util.Random;

import token.Tokenizer;

import exception.EmptyPromptException;
import exception.NotInVocabularyException;

public class Bigram {

    Tokenizer tokenizer;
    int vocabularySize;

    int[][] count;

    Random rand = new Random();

    public Bigram(Tokenizer tokenizer){
        this.tokenizer = tokenizer;
        vocabularySize = tokenizer.getVocabularySize();
        count = count(tokenizer.getVocabulary());
    }

    public int[][] count(String message){
        int[] tokens = tokenizer.codify(message);
        int[][] probabilities = new int[vocabularySize][vocabularySize];

        for(int i = 0; i < tokens.length - 1; i++){
            probabilities[tokens[i]][tokens[i+1]]++;
        }

        return probabilities;
    }

    public String response(String message){
        if(message.isEmpty() || message.isBlank())
            throw new EmptyPromptException("Mensagem vazia, por favor coloque uma mensagem de pelo menos 1 caractere"); 

        int index = message.length() - 1;
        char selectedCharacter =  message.charAt(index);

        while(!tokenizer.isInVocabulary(message.charAt(index)) && index > 0){
            index--;
            selectedCharacter = message.charAt(index);
        }

        if(!tokenizer.isInVocabulary(selectedCharacter))
            throw new NotInVocabularyException("Nenhum caractere do prompt está no vocabulário da potira, coloque outro caractere diferente de: "+selectedCharacter);

        return createReponse(tokenizer.getToken(selectedCharacter));
    }

    private int sortition(int token){
        int numberSum = 0;
        int drawn = 1;

        //This count the ocurrencys
        for(int i = 0; i < vocabularySize; i++){
            numberSum += count[token][i];
        }

        if(numberSum <= 0) numberSum = 1;

        drawn += rand.nextInt(numberSum);

        // This find the drawn token
        for(int i = 0; i < vocabularySize; i++){
            if(count[token][i] == 0) continue;
            drawn -= count[token][i];
            if(drawn <= 0) return i;
        }

        return -1;
    }

    private String createReponse(int lastToken){
        System.out.println();
        StringBuilder sb = new StringBuilder();

        int actualToken = lastToken;

        for(int i = 0; i < 100; i++){
            int drawn = sortition(actualToken);
            if(drawn == -1) break;
            sb.append(tokenizer.decodifySingleToken(drawn));
            actualToken = drawn;
        }

        return sb.toString();
    }

}
