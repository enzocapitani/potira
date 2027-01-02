import java.io.IOException;
import java.util.Scanner;

import bigram.Bigram;
import exception.EmptyPromptException;
import exception.NotInVocabularyException;
import file.LoadString;
import token.Tokenizer;

public class Main {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        
        try {
            String vocabulary = LoadString.load("nomes.txt");
            potiraChat(vocabulary, scr);
        } catch (IOException e) {
            System.err.println("Sistema: Ocorreu uma falha na leitura de arquivo");
        }

    }

    private static void potiraChat(String vocabulary, Scanner scr){
        Tokenizer tokenizer = new Tokenizer(vocabulary);

        Bigram bigram = new Bigram(tokenizer);
        
        while(true){
            System.out.print("Você: ");
            String prompt = scr.nextLine();
            System.out.println();
            try {
                System.out.println("Potira: "+bigram.response(prompt));
            } catch (EmptyPromptException e){
                System.err.println("Sistema: "+e.getMessage());
            } catch (NotInVocabularyException e){
                System.err.println("Sistema: "+e.getMessage());
            }
            System.out.println();
        }
    }

}
