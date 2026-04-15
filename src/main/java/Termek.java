public class Termek {

    private String nev;
    private double ar;
    private String leiras;
    private int afa;

    public Termek() {}

    public Termek(String nev, double ar) {
        this.nev = nev;
        this.ar = ar;
    }

    public Termek(String nev, double ar, String leiras, int afa) {
        this.nev = nev;
        this.ar = ar;
        this.leiras = leiras;
        this.afa = afa;
    }

    public String getNev() {
        return nev;
    }

    public double getAr() {
        return ar;
    }

    public void setAr(double ar) {
        this.ar = ar;
    }

    @Override
    public String toString() {
        return "Termek{" +
                "nev='" + nev + '\'' +
                ", ar=" + ar +
                '}';
    }
}