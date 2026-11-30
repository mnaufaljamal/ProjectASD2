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

        } catch (IOException e) {
            System.out.println("Gagal baca file: " + e.getMessage());
        }
    }
}
