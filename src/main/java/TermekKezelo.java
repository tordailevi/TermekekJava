import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class TermekKezelo {

    private List<Termek> termekLista = new ArrayList<>();

    public void fileBeolvaso(String fajlNev) {
        try {
            List<String> sorok = Files.readAllLines(Path.of(fajlNev));
            for (String s : sorok) {
                String[] adatok = s.split(" ");
                termekLista.add(new Termek(adatok[0], Double.parseDouble(adatok[1])));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void valtoztatAr() {
        valtoztatAr(10);
    }

    public void valtoztatAr(double szazalek) {
        for (Termek t : termekLista) {
            double ujAr = t.getAr() * (1 + szazalek / 100);
            t.setAr(ujAr);
        }
    }

    public List<Termek> getTermekLista() {
        return termekLista;
    }

    public double legdragabb() {
        double max = termekLista.get(0).getAr();

        for (Termek t : termekLista) {
            if (t.getAr() > max) {
                max = t.getAr();
            }
        }
        return max;
    }

    public double legolcsobb() {
        double min = termekLista.get(0).getAr();

        for (Termek t : termekLista) {
            if (t.getAr() < min) {
                min = t.getAr();
            }
        }
        return min;
    }

    public Set<String> hanyKulonbozoTermekkodVan(String fajlNev) {
        Set<String> set = new TreeSet<>();

        try {
            List<String> sorok = Files.readAllLines(Path.of(fajlNev));
            for (String sor : sorok) {
                String[] reszek = sor.split(" ");
                set.add(reszek[0]);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return set;
    }

    public Map<String, Double> atlagArak(String fajlNev) {

        Map<String, Double> osszeg = new TreeMap<>();
        Map<String, Integer> darab = new TreeMap<>();

        try {
            List<String> sorok = Files.readAllLines(Path.of(fajlNev));
            for (String sor : sorok) {
                String[] reszek = sor.split(" ");
                String kod = reszek[0];
                double ar = Double.parseDouble(reszek[1]);

                osszeg.put(kod, osszeg.getOrDefault(kod, 0.0) + ar);
                darab.put(kod, darab.getOrDefault(kod, 0) + 1);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Map<String, Double> atlag = new TreeMap<>();
        for (String kod : osszeg.keySet()) {
            atlag.put(kod, osszeg.get(kod) / darab.get(kod));
        }

        return atlag;
    }


}