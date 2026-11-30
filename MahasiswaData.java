public class MahasiswaData {
    private String semesterBerikutnya;
    private CustomLinkedList<String> daftarLulus;

    public MahasiswaData(String semesterBerikutnya, CustomLinkedList<String> daftarLulus) {
        this.semesterBerikutnya = semesterBerikutnya;
        this.daftarLulus = daftarLulus;
    }

    public String getSemesterBerikutnya() {
        return semesterBerikutnya;
    }

    public CustomLinkedList<String> getDaftarLulus() {
        return daftarLulus;
    }

    public boolean isLulus(String kodeMK) {
        if (kodeMK == null) {
            return false;
        }
        String target = kodeMK.trim();
        Node<String> current = daftarLulus.getHead();
        while (current != null) {
            if (current.data.equalsIgnoreCase(target)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }
}
