public class MataKuliah {
    private String kode;
    private String nama;
    private int sks;
    private int semester;
    private String ganjilGenap;

    public MataKuliah(String kode, String nama, int sks, int semester, String ganjilGenap) {
        this.kode = kode;
        this.nama = nama;
        this.sks = sks;
        this.semester = semester;
        this.ganjilGenap = ganjilGenap;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public int getSks() {
        return sks;
    }

    public int getSemester() {
        return semester;
    }

    public String getGanjilGenap() {
        return ganjilGenap;
    }

    @Override
    public String toString() {
        return kode + " | " + nama + " | " + sks + " SKS (Sem " + semester + " - " + ganjilGenap + ")";
    }
}
