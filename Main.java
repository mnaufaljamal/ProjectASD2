import java.io.IOException;

public class Main {

    private static final String DEFAULT_MK = "matakuliah.csv";
    private static final String DEFAULT_PRASYARAT = "prasyarat.csv";
    private static final String DEFAULT_MHS = "mhs_04.txt";
    // input mahasiswa ini bisa di ganti ya guys, jika file nya ada. dari 0-4

    public static void main(String[] args) {
        String fileMK = DEFAULT_MK;
        String filePrasyarat = DEFAULT_PRASYARAT;
        String fileMhs = DEFAULT_MHS;

        if (args.length == 1) {
            fileMhs = args[0];
        } else if (args.length >= 3) {
            fileMK = args[0];
            filePrasyarat = args[1];
            fileMhs = args[2];
        } else if (args.length == 2) {
            System.out.println("Penggunaan: java Main <matakuliah.csv> <prasyarat.csv> <mhs_xx.txt>");
            return;
        }

        try {
            CustomLinkedList<MataKuliah> semuaMK = DataParser.parseMataKuliah(fileMK);
            MahasiswaData mhs = DataParser.parseMahasiswa(fileMhs);

            CourseGraph graph = new CourseGraph();
            graph.loadPrasyarat(filePrasyarat);

            RekomendasiEngine engine = new RekomendasiEngine(graph);
            RekomendasiEngine.Hasil hasil = engine.buatRekomendasi(semuaMK, mhs);

            tampilkan(hasil);
        } catch (IOException e) {
            System.out.println("Gagal baca file: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Format data salah (angka tidak valid): " + e.getMessage());
        }
    }

    private static void tampilkan(RekomendasiEngine.Hasil hasil) {
        CustomLinkedList<MataKuliah> bisa = hasil.getBisaDiambil();
        CustomLinkedList<RekomendasiEngine.MKBelumBisa> belum = hasil.getBelumBisa();

        int lebarKode = 1;
        int lebarNama = 1;
        Node<MataKuliah> n = bisa.getHead();
        while (n != null) {
            lebarKode = Math.max(lebarKode, n.data.getKode().length());
            lebarNama = Math.max(lebarNama, n.data.getNama().length());
            n = n.next;
        }
        String format = "%2d. %-" + lebarKode + "s %-" + lebarNama + "s %d SKS%n";

        System.out.println("Daftar MK yang bisa diambil:");
        if (bisa.isEmpty()) {
            System.out.println("(tidak ada)");
        }
        int nomor = 1;
        n = bisa.getHead();
        while (n != null) {
            MataKuliah mk = n.data;
            System.out.printf(format, nomor++, mk.getKode(), mk.getNama(), mk.getSks());
            n = n.next;
        }

        System.out.println();
        System.out.println();
        System.out.println("Daftar MK yang belum bisa diambil semester depan:");
        if (belum.isEmpty()) {
            System.out.println("(tidak ada)");
        }
        Node<RekomendasiEngine.MKBelumBisa> b = belum.getHead();
        while (b != null) {
            System.out.println(b.data.getMk().getKode() + ": " + b.data.getAlasan());
            b = b.next;
        }
    }
}