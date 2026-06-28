public class Konyv {

    private String cim;
    private String szerzo;
    private int ar;

    public Konyv(String cim, String szerzo, int ar) {
        this.cim = cim;
        this.szerzo = szerzo;
        this.ar = ar;
    }

    public String getCim() {
        return cim;
    }

    public void setCim(String cim) {
        this.cim = cim;
    }

    public String getSzerzo() {
        return szerzo;
    }

    public void setSzerzo(String szerzo) {
        this.szerzo = szerzo;
    }

    public int getAr() {
        return ar;
    }


    public void setAr(int ar) {
        if (ar < 0) {
            System.out.println("Hibás árat adtál meg!");
        } else {
            this.ar = ar;
        }
    }

    public void akcioztat(int szazalek) {
        // Az új ár egyenlő a régi ár mínusz a kedvezmény összege
        this.ar = this.ar - (this.ar * szazalek / 100);
    }


    @Override
    public String toString() {
        return "Konyv:" +
                "\ncim: " + cim +
                "\nszerzo: " + szerzo +
                "\nár: " + ar + "\n";
    }
}
