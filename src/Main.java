import java.util.Scanner;

//@ADM_07JUN2026 Exercicio Módulo 1: JAVA. Tema 8 - Tarefa1: CharSequenceTokio
public class Main {
    public static void main(String[] args) {
        //String
        Scanner in = new Scanner(System.in);
        System.out.println("Introduza uma palavra: ");
        String txt = in.nextLine();

        StringCharSequenceTokio s = new StringCharSequenceTokio(txt);

        System.out.println("Tamanho da palavra: "+ s.length());
        System.out.println("Caracter no indice 1: "+s.charAt(1));
        System.out.println("Subsequencia entre os indices 1, 4: "+s.subSequence(1, 4));
        System.out.println("Palavra introduzida: "+ s.toString());

        System.out.println("\n +++++++++");
        //Array
        System.out.println("Introduza uma sequencia de caracteres: ");
        char[] txtArray = in.nextLine().toCharArray();

        CharSequenceTokio s2 = new ArrayCharSequenceTokio(txtArray);
        //System.out.println(s2);
        System.out.println("Tomanho do array: "+ s2.length());
        System.out.println("Caracter no indice 2: " +s2.charAt(1));
        System.out.println("Subsequencia entre os indices 1, 4: "+s2.subSequence(1, 4));
        System.out.println("Palavra introduzida: "+ s2.toString());
    }
}