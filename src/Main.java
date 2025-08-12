import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
       Treugolnik treugolnik = new Treugolnik();
        treugolnik.a = new Scanner(System.in).nextDouble();
        treugolnik.b = new Scanner(System.in).nextDouble();
        treugolnik.c = new Scanner(System.in).nextDouble();
        treugolnik.ploshad();
    }
}