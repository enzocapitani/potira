package token;

import exception.NotInVocabularyException;

import java.util.*;

public class Tokenizer {


    HashMap<Character, Integer> tokenPerCharacter;
    HashMap<Integer, Character> characterPerToken;

    private String vocabulary;

    public Tokenizer(String vocabulary){
        this.vocabulary = vocabulary;
        characterPerToken = new HashMap<>();
        tokenPerCharacter = new HashMap<>();
        ArrayList<Character> wordCharacters = new ArrayList<>();

        for(int i = 0; i < vocabulary.length(); i++){
            char c = vocabulary.charAt(i);

            if(!wordCharacters.contains(c)) wordCharacters.add(c);
        }

        Collections.sort(wordCharacters);

        for(int i = 0; i < wordCharacters.size(); i++){
            this.characterPerToken.put(i, wordCharacters.get(i));
            tokenPerCharacter.put(wordCharacters.get(i), i);
        }

    }

    public int[] codify(String word){
        int[] tokens = new int[word.length()];

        for(int i = 0; i < word.length(); i++){
            tokens[i] = getToken(word.charAt(i));
        }

        return tokens;
    }

    public String decodify(int[] codified){
        StringBuilder sb = new StringBuilder();

        for(int i : codified){

            if(characterPerToken.get(i) == null) throw new NotInVocabularyException("Token "+i+" not in vocabulary");
            sb.append(characterPerToken.get(i));
        }

        return sb.toString();
    }

    public char decodifySingleToken(int token){
        return characterPerToken.get(token);
    }

    public int codifySingleToken(char c){
        return tokenPerCharacter.get(c);
    }

    private int getToken(char value){

        if(tokenPerCharacter.get(value) == null) throw new NotInVocabularyException("Value '"+value+ "' not in vocabulary");
        return tokenPerCharacter.get(value);

    }

    public int getVocabularySize(){
        return characterPerToken.size();
    }

    public String getVocabulary(){
        return vocabulary;
    }

}
