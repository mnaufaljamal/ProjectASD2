import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CourseGraph {

    private final CustomLinkedList<EdgeNode> vertices = new CustomLinkedList<>();


    private EdgeNode findVertex(String kode) {
        for (int i = 0; i < vertices.size(); i++) {
            EdgeNode v = vertices.get(i);
            if (v.getKode().equalsIgnoreCase(kode)) return v;
        }
        return null;
    }

    private EdgeNode getOrCreateVertex(String kode) {
        EdgeNode v = findVertex(kode);
        if (v == null) {
            v = new EdgeNode(kode);
            vertices.add(v);
        }
        return v;
    }

    public void addEdge(String matakuliah, String prasyarat) {
        matakuliah = matakuliah.trim().toUpperCase();
        prasyarat = prasyarat.trim().toUpperCase();
        EdgeNode from = getOrCreateVertex(matakuliah);
        getOrCreateVertex(prasyarat); 
        from.addTetangga(prasyarat); 
    }

    public void loadPrasyarat(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean pertama = true;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] kolom = line.split(";");
                if (kolom.length < 2) continue;

                String prasyarat = kolom[0].trim();
                String matakuliah = kolom[1].trim();

                if (pertama) {
                    pertama = false;
                    if (prasyarat.equalsIgnoreCase("prasyarat")
                            && matakuliah.equalsIgnoreCase("matakuliah")) {
                        continue;
                    }
                }
                if (prasyarat.isEmpty() || matakuliah.isEmpty()) continue;

                addEdge(matakuliah, prasyarat);
            }
        } catch (IOException e) {
            System.out.println("Gagal membaca file " + filePath + ": " + e.getMessage());
        }
    }

    public CustomLinkedList<String> getPrasyaratBelumLulus(String kodeMK, MahasiswaData mhs) {
        kodeMK = kodeMK.trim().toUpperCase();
        CustomLinkedList<String> hasil = new CustomLinkedList<>();
        CustomLinkedList<String> sedangDikunjungi = new CustomLinkedList<>(); // guard siklus
        dfs(kodeMK, mhs, hasil, sedangDikunjungi);
        return hasil;
    }

    private void dfs(String kode, MahasiswaData mhs,
                     CustomLinkedList<String> hasil,
                     CustomLinkedList<String> sedangDikunjungi) {
        EdgeNode v = findVertex(kode);
        if (v == null) return;

        sedangDikunjungi.add(kode);

        for (int i = 0; i < v.getTetangga().size(); i++) {
            String p = v.getTetangga().get(i);

            if (sedangDikunjungi.contains(p)) continue; 

            if (!mhs.isLulus(p)) {
                dfs(p, mhs, hasil, sedangDikunjungi);
                if (!hasil.contains(p)) {
                    hasil.add(p);
                }
            }
        }
    }
}
