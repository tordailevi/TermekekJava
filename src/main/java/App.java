import java.util.Map;
import java.util.Set;

public class App {
    public static void main(String[] args) {

        TermekKezelo tk = new TermekKezelo();

        tk.fileBeolvaso("termekek.txt");

        /////////////////////////////////////////////
        System.out.println("A legmagasabb ár: " + (int) tk.legdragabb());

        /////////////////////////////////////////////
        Set<String> kodok = tk.hanyKulonbozoTermekkodVan("termekek.txt");
        System.out.print("A különböző termékkódok ABC szerint: ");

        int i = 0;
        for (String kod : kodok) {
            System.out.print(kod);
            if (i < kodok.size() - 1) System.out.print(", ");
            i++;
        }
        System.out.println();

        /////////////////////////////////////////////
        Map<String, Double> atlagok = tk.atlagArak("termekek.txt");

        System.out.print("Az átlagárak ABC szerint: ");

        int j = 0;
        for (String kod : atlagok.keySet()) {

            double v = atlagok.get(kod);

            if (v == (int) v) {
                System.out.print(kod + ":" + (int) v);
            } else {
                System.out.print(kod + ":" + String.format("%.1f", v));
            }

            if (j < atlagok.size() - 1) {
                System.out.print("; ");
            }
            j++;
        }
        System.out.println();

        /////////////////////////////////////////////
        tk.valtoztatAr();

        System.out.println("A 10%-kal növelt árak:");

        for (Termek t : tk.getTermekLista()) {
            System.out.println(t.getNev() + " -> " + String.format("%.1f", t.getAr()));
        }
    }
}

