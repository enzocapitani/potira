import java.util.Scanner;

import bigram.Bigram;
import token.Tokenizer;

public class Main {

    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);

        String vocabulary = "putz potira, ta complicado a situacao";

        Tokenizer tokenizer = new Tokenizer(vocabulary);

        Bigram bigram = new Bigram(tokenizer);
        
        while(true){
            System.out.print("Você: ");
            String prompt = scr.nextLine();
            System.out.println();
            System.out.println("Potira: "+bigram.response(prompt));
            System.out.println();
        } 

    }

}
