public class Vasarlo {
    private String nev;
    private int egyenleg;

    public Vasarlo(String nev, int egyenleg) {
        this.nev = nev;
        this.egyenleg = egyenleg;
    }

    public String getNev() {
        return nev;
    }

    public int getEgyenleg() {
        return egyenleg;
    }

    public void vasarol(Konyv konyv) {
        if (this.egyenleg >= konyv.getAr()) {
            this.egyenleg = this.egyenleg - konyv.getAr();
            System.out.println(this.nev + " sikeresen megvásárolta könyvet!");
            System.out.println("Hátralévő egyenleg: " + this.egyenleg + " Ft");
        } else {
            System.out.println("Nincs elég fedezet a vásárláshoz!");
        }
    }
}
