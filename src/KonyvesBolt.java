import java.util.ArrayList;

public class KonyvesBolt {

    private ArrayList<Konyv> konyvek = new ArrayList<>();

    public ArrayList<Konyv> getKonyvek() {
        return konyvek;
    }

    public void setKonyvek(ArrayList<Konyv> konyvek) {
        this.konyvek = konyvek;
    }

       public void konyvHozaadas(Konyv konyvek){
            this.konyvek.add(konyvek);

        }
    public void konyvekListaja() {
        int sorszam = 1;
        for (int i = 0; i < konyvek.size(); i++) {
            Konyv aktualisKonyv = konyvek.get(i);
            System.out.println(sorszam + ". "+ aktualisKonyv);
            sorszam++;
        }
    }

}


