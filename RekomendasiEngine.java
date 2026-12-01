public class RekomendasiEngine {
    public static final String KODE_SKRIPSI = "SKR";

    private static final String KEDUANYA = "Keduanya";

    public static class MKBelumBisa {
        private final MataKuliah mk;
        private final CustomLinkedList<String> prasyaratBelumLulus;
        private final String keterangan;                            

        MKBelumBisa(MataKuliah mk, CustomLinkedList<String> prasyaratBelumLulus, String keterangan) {
            this.mk = mk;
            this.prasyaratBelumLulus = prasyaratBelumLulus;
            this.keterangan = keterangan;
        }

        public MataKuliah getMk() {
            return mk;
        }

        public CustomLinkedList<String> getPrasyaratBelumLulus() {
            return prasyaratBelumLulus;
        }

        public String getAlasan() {
            if (prasyaratBelumLulus == null) {
                return keterangan;
            }
            StringBuilder sb = new StringBuilder("belum lulus ");
            for (int i = 0; i < prasyaratBelumLulus.size(); i++) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(prasyaratBelumLulus.get(i));
            }
            return sb.toString();
        }
    }

    public static class Hasil {
        private final CustomLinkedList<MataKuliah> bisaDiambil = new CustomLinkedList<>();
        private final CustomLinkedList<MKBelumBisa> belumBisa = new CustomLinkedList<>();

        public CustomLinkedList<MataKuliah> getBisaDiambil() {
            return bisaDiambil;
        }

        public CustomLinkedList<MKBelumBisa> getBelumBisa() {
            return belumBisa;
        }
    }

    private final CourseGraph graph;

    public RekomendasiEngine(CourseGraph graph) {
        this.graph = graph;
    }

    public Hasil buatRekomendasi(CustomLinkedList<MataKuliah> semuaMK, MahasiswaData mhs) {
        Hasil hasil = new Hasil();

        Node<MataKuliah> current = semuaMK.getHead();
        while (current != null) {
            MataKuliah mk = current.data;
            current = current.next;

            if (mhs.isLulus(mk.getKode())) {
                continue;
            }

            if (!jadwalCocok(mk, mhs)) {
                continue;
            }

            if (mk.getKode().equalsIgnoreCase(KODE_SKRIPSI)) {
                if (!semuaWajibLulus(semuaMK, mhs)) {
                    hasil.belumBisa.add(new MKBelumBisa(mk, null, "semua MK wajib harus lulus dulu"));
                } else {
                    hasil.bisaDiambil.add(mk);
                }
                continue;
            }

            CustomLinkedList<String> belumLulus = graph.getPrasyaratBelumLulus(mk.getKode(), mhs);
            if (belumLulus.isEmpty()) {
                hasil.bisaDiambil.add(mk);
            } else {
                hasil.belumBisa.add(new MKBelumBisa(mk, belumLulus, null));
            }
        }

        return hasil;
    }

    private boolean semuaWajibLulus(CustomLinkedList<MataKuliah> semuaMK, MahasiswaData mhs) {
        Node<MataKuliah> current = semuaMK.getHead();
        while (current != null) {
            String kode = current.data.getKode();
            if (!kode.equalsIgnoreCase(KODE_SKRIPSI) && !mhs.isLulus(kode)) {
                return false;
            }
            current = current.next;
        }
        return true;
    }

    private boolean jadwalCocok(MataKuliah mk, MahasiswaData mhs) {
        String jadwal = mk.getGanjilGenap().trim();
        return jadwal.equalsIgnoreCase(mhs.getSemesterBerikutnya().trim())
                || jadwal.equalsIgnoreCase(KEDUANYA);
    }
}