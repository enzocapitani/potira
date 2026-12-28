package token;

import exception.NotInVocabularyException;

import java.util.*;

public class Tokenizer {

    HashMap<Integer, Character> characters;

    public Tokenizer(String word){
        characters = new HashMap<>();
        ArrayList<Character> wordCharacters = new ArrayList<>();

        for(int i = 0; i < word.length(); i++){
            char c = word.charAt(i);

            if(!wordCharacters.contains(c)) wordCharacters.add(c);
        }

        Collections.sort(wordCharacters);

        for(int i = 0; i < wordCharacters.size(); i++){
            characters.put(i, wordCharacters.get(i));
        }

    }

    public int[] codify(String word){
        int[] tokens = new int[word.length()];

        for(int i = 0; i < word.length(); i++){
            tokens[i] = getKey(word.charAt(i));
        }

        return tokens;
    }

    public String decodify(int[] codified){
        StringBuilder sb = new StringBuilder();

        for(int i : codified){

            if(characters.get(i) == null) throw new NotInVocabularyException("Token "+i+" not in vocabulary");
            sb.append(characters.get(i));
        }

        return sb.toString();
    }

    private int getKey(char value){

        int key = characters.entrySet().stream()
                .filter(e -> Objects.equals(e.getValue(), value))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElseThrow(() -> new NotInVocabularyException("Character '"+ value +"' not in vocabulary"));
        return key;

    }

}
