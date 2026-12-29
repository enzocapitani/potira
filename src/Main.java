import token.Tokenizer;

public class Main {

    public static void main(String[] args) {

        Tokenizer tokenizer = new Tokenizer("balaclava na ana");

        int[] codified = tokenizer.codify("balaclava na ana");

        for(int i : codified){
            System.out.print(i+" ");
        }

        System.out.println();

        System.out.println(tokenizer.decodify(codified));

    }

}
