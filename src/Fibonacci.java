public class Fibonacci {

    public static long calcolaFibonacci(int posizione) {
        if (posizione <= 0) {
            return 0;
        } else if (posizione == 1 || posizione == 2) {
            return 1;
        }

        long primo = 1;
        long secondo = 1;
        long risultato = 0;

        for (int i = 3; i <= posizione; i++) {
            risultato = primo + secondo;
            primo = secondo;
            secondo = risultato;
        }

        return risultato;
    }

    public static String generaSequenza(int posizione) {
        if (posizione <= 0) {
            return "";
        }

        StringBuilder sequenza = new StringBuilder();
        long primo = 1;
        long secondo = 1;

        if (posizione >= 1) {
            sequenza.append("1");
        }
        if (posizione >= 2) {
            sequenza.append(", 1");
        }

        for (int i = 3; i <= posizione; i++) {
            long successivo = primo + secondo;
            sequenza.append(", ").append(successivo);
            primo = secondo;
            secondo = successivo;
        }

        return sequenza.toString();
    }
}
