import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class DataParser {

    public static CustomLinkedList<MataKuliah> parseMataKuliah(String filePath) throws IOException {
        CustomLinkedList<MataKuliah> daftarMK = new CustomLinkedList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isHeader = true;

            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                if (isHeader) {
                    isHeader = false;
                    continue;
                }

                String[] parts = line.split(";");
                if (parts.length >= 5) {
                    String kode = parts[0].trim();
                    String nama = parts[1].trim();
                    int sks = Integer.parseInt(parts[2].trim());
                    int semester = Integer.parseInt(parts[3].trim());
                    String ganjilGenap = parts[4].trim();

                    MataKuliah mk = new MataKuliah(kode, nama, sks, semester, ganjilGenap);
                    daftarMK.add(mk);
                }
            }
        }

        return daftarMK;
    }

    public static MahasiswaData parseMahasiswa(String filePath) throws IOException {
        String semesterBerikutnya = "";
        CustomLinkedList<String> daftarLulus = new CustomLinkedList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                if (line.startsWith("semester_berikutnya=")) {
                    semesterBerikutnya = line.substring("semester_berikutnya=".length()).trim();
                } else if (line.startsWith("lulus=")) {
                    String listStr = line.substring("lulus=".length()).trim();
                    if (!listStr.isEmpty()) {
                        String[] kodeArray = listStr.split(",");
                        for (int i = 0; i < kodeArray.length; i++) {
                            String kode = kodeArray[i].trim();
                            if (!kode.isEmpty()) {
                                daftarLulus.add(kode);
                            }
                        }
                    }
                }
            }
        }

        return new MahasiswaData(semesterBerikutnya, daftarLulus);
    }

    public static MataKuliah cariMataKuliah(CustomLinkedList<MataKuliah> daftarMK, String kode) {
        if (kode == null) {
            return null;
        }
        String target = kode.trim();
        Node<MataKuliah> current = daftarMK.getHead();
        while (current != null) {
            if (current.data.getKode().equalsIgnoreCase(target)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }
}
