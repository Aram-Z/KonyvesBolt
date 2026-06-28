import java.util.Scanner;

public class Main {
    public Main() {
    }

    public static void main(String[] args) {
        // 1. Létrehozzuk a Könyveket
        Konyv regiKonyv = new Konyv("Classok és pédányok", "Google Gemin", 4750);
        Konyv ujKonyv = new Konyv("Harry Potter","J.K. Rowling", 5500);

        // 2. Létrehozzuk a szerepöt(ket)
        Vasarlo vasarlo = new Vasarlo("Gábor", 10000);

        // 3.Létrehozzuk a boltot
        KonyvesBolt bolt = new KonyvesBolt();
        bolt.konyvHozaadas(regiKonyv);
        bolt.konyvHozaadas(ujKonyv);
       // kinyomtatjuk a könyvek listáját
        System.out.println("Konyvek listája: \n");
        // konyvesboltba csináltam metodust ami megcsinája a sorszámot
        bolt.konyvekListaja();

        // Scanner ami bekéri a konyv számát
        Scanner scanner = new Scanner(System.in);
        System.out.println("Válaszd ki a megvásárolandó könyv sorszámát");
         int konyvSorsz = scanner.nextInt();

         // index muszály mert a sorszám az nem a lista értéke igy -1
         int index = konyvSorsz - 1;

         // if elenörzés valos számot adott meg a user
        if (index >= 0 && index < bolt.getKonyvek().size()) {
            // egy objektum ( vagyis az adot objektumra mutato)
            Konyv valasztottKonyv = bolt.getKonyvek().get(index);
            // Meghívjuk a vásárlást
            vasarlo.vasarol(valasztottKonyv);

        } else {
            System.out.println("Sajnos nincs ilyen sorszámú könyv!");
        }



   }
}