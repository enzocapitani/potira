package token;

import exception.NotInVocabularyException;

import java.util.*;

public class Tokenizer {

    private String vocabulary;
    
    // The index is the token of the respective character
    ArrayList<Character> characters;


    public Tokenizer(String vocabulary){
        this.vocabulary = vocabulary;
        characters = new ArrayList<>();

        for(int i = 0; i < vocabulary.length(); i++){
            char c = vocabulary.charAt(i);

            if(!characters.contains(c)) characters.add(c);
        }

        Collections.sort(characters);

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
            sb.append(decodifySingleToken(i));
        }

        return sb.toString();
    }

    public char decodifySingleToken(int token){
        if(token >= getVocabularySize() || token < 0 ) throw new NotInVocabularyException("Token "+token+" not in vocabulary");
        return characters.get(token);
    }

    public int getToken(char value){

        if(characters.indexOf(value) == -1) throw new NotInVocabularyException("Value '"+value+ "' not in vocabulary");
        return characters.indexOf(value);

    }

    public int getVocabularySize(){
        return characters.size();
    }

    public String getVocabulary(){
        return vocabulary;
    }

    public boolean isInVocabulary(char c){
        return characters.contains(c);
    }

}
