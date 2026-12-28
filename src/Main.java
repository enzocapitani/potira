import token.Tokenizer;

public class Main {

    public static void main(String[] args) {

        Tokenizer tokenizer = new Tokenizer("banana");

        int[] codified = tokenizer.codify("banana");

        for(int i : codified){
            System.out.print(i+" ");
        }

        System.out.println();

        System.out.println(tokenizer.decodify(codified));

    }

}
