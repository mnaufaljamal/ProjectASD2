import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            // Pastiin nama file di folder proyekmu sesuai (matakuliah.csv)
            CustomLinkedList<MataKuliah> semuaMK = DataParser.parseMataKuliah("matakuliah.csv");
            MahasiswaData mhs = DataParser.parseMahasiswa("mhs_01.txt");

            System.out.println("Total MK terbaca: " + semuaMK.size());
            System.out.println("Semester berikutnya: " + mhs.getSemesterBerikutnya());
            System.out.println("Total MK sudah lulus: " + mhs.getDaftarLulus().size());

            MataKuliah cekSO = DataParser.cariMataKuliah(semuaMK, "SO");
            System.out.println("Info SO: " + cekSO);
            System.out.println("Apakah RPL lulus? " + mhs.isLulus("RPL"));
            System.out.println("Apakah SO lulus? " + mhs.isLulus("SO"));

            // ===== Bagian Orang 2: Graph Prasyarat =====
            System.out.println();
            System.out.println("=== Cek Prasyarat Belum Lulus ===");

            CourseGraph graph = new CourseGraph();
            graph.loadPrasyarat("prasyarat.csv");

            String[] cek = {"PAW", "IMK", "SO", "APS"};
            for (String kode : cek) {
                CustomLinkedList<String> belum = graph.getPrasyaratBelumLulus(kode, mhs);
                System.out.print(kode + ": ");
                if (belum.isEmpty()) {
                    System.out.println("semua prasyarat sudah lulus");
                } else {
                    System.out.print("belum lulus ");
                    for (int i = 0; i < belum.size(); i++) {
                        System.out.print(belum.get(i) + (i < belum.size() - 1 ? ", " : ""));
                    }
                    System.out.println();
                }
            }

        } catch (IOException e) {
            System.out.println("Gagal baca file: " + e.getMessage());
        }
    }
}
