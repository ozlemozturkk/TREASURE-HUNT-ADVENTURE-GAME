package treasuregame;

public class OzturkPinarbasiFirstLevelNode {
    int x, y;         // Node'un ekran üzerindeki koordinatları olarak oluşturduk
    String type;      // Node türü (örneğin, "start", "treasure" gibi)oluşturduk
    int position;     // Node'un sıra numarası veya pozisyonu için oluşturduk
    OzturkPinarbasiFirstLevelNode next; // Sonraki node'a işaretçi (bağlantı) oluşturduk

    // Yapıcı metod, node oluşturulurken gerekli bilgileri almasını sağladık.
    public OzturkPinarbasiFirstLevelNode(int x, int y, String type, int position) {
        this.x = x;           // Koordinat x
        this.y = y;           // Koordinat y
        this.type = type;     // Tür
        this.position = position; // Pozisyon
        this.next = null;     // Başlangıçta bir sonraki node yok
    }
}
