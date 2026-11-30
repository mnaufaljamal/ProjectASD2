
public class EdgeNode {
    private final String kode;
    private final CustomLinkedList<String> tetangga;

    public EdgeNode(String kode) {
        this.kode = kode;
        this.tetangga = new CustomLinkedList<>();
    }

    public String getKode() {
        return kode;
    }

    public CustomLinkedList<String> getTetangga() {
        return tetangga;
    }

    public void addTetangga(String kodePrasyarat) {
        if (!tetangga.contains(kodePrasyarat)) {
            tetangga.add(kodePrasyarat);
        }
    }
}
