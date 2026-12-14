public class KsztaltyDodatk {

    public static void main(String[] args) {
        System.out.println("1. Wypełniony romb:");
        rysujWypelnionyRomb();

        System.out.println("\n2. Pusty romb (obrys):");
        rysujPustyRomb();

        System.out.println("\n3. Litera X:");
        rysujX();

        System.out.println("\n4. Litera X w ramce:");
        rysujXWRamce();
    }

    // 1. Wypełniony romb (siatka 7x7)
    public static void rysujWypelnionyRomb() {
        int n = 7;          // Rozmiar siatki
        int srodek = n / 2; // Indeks środka to 3

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Suma odległości od środka w pionie i poziomie <= 3 rysuje wnętrze rombu
                if (Math.abs(i - srodek) + Math.abs(j - srodek) <= srodek) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // Nowa linia po każdym wierszu
        }
    }

    // 2. Pusty romb (obrys)
    public static void rysujPustyRomb() {
        int n = 7;
        int srodek = n / 2;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Odległość od środka równa dokładnie 3 rysuje samą krawędź rombu
                if (Math.abs(i - srodek) + Math.abs(j - srodek) == srodek) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    // 3. Litera X
    public static void rysujX() {
        int n = 7;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Główna przekątna (i == j) oraz druga przekątna (i + j == n - 1)
                if (i == j || i + j == n - 1) {
                    System.out.print("X");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    // 4. Litera X w ramce z '#'
    public static void rysujXWRamce() {
        int n = 7;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // Krawędzie ramki (pierwszy/ostatni wiersz lub pierwsza/ostatnia kolumna)
                if (i == 0 || i == n - 1 || j == 0 || j == n - 1) {
                    System.out.print("#");
                } 
                // Przekątne wewnątrz ramki
                else if (i == j || i + j == n - 1) {
                    System.out.print("X");
                } 
                // Puste tło
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}