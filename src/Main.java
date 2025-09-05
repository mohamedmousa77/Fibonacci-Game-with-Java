import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continua = true;

        System.out.println("=== CALCOLATORE DI FIBONACCI ===");

        while(continua){
            System.out.print("A quale posizione sei interessato? -> ");
            int posizione = scanner.nextInt();

            if (posizione <= 0) {
                System.out.println("La posizione deve essere un numero positivo maggiore di zero!");
            } else {
                long valore = Fibonacci.calcolaFibonacci(posizione);

                String sequenza = Fibonacci.generaSequenza(posizione);

                System.out.println("\n- - -");
                System.out.println("Il valore in posizione " + posizione + " è: " + valore);
                System.out.println("La sequenza è: " + sequenza);
            }

            System.out.println("\n Vuoi provare un'altra posizione?");
            System.out.println("1. Sì, continua");
            System.out.println("2. No, esci dal programma");
            System.out.print("Scelta: ");

            int scelta = scanner.nextInt();

            if (scelta == 2) {
                continua = false;
                System.out.println("\nGrazie per aver usato il calcolatore di Fibonacci! Arrivederci! \n Operated By Mohamed Mousa ❤️");
            }
        }





        scanner.close();

    }
}