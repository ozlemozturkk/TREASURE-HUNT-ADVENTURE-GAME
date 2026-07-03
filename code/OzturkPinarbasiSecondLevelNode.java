package treasuregame;

public class OzturkPinarbasiSecondLevelNode {
    public int x, y, position; // Koordinatlar (x, y) ve pozisyon numarası
    public String type; // Düğüm türü (örneğin 'start', 'treasure', 'trap' vb.)
    public OzturkPinarbasiSecondLevelNode next, prev; // Sonraki ve önceki düğümlere bağlantılar

    // Yapıcı metod (constructor): Yeni bir düğüm oluşturduk
    public OzturkPinarbasiSecondLevelNode(int x, int y, String type ,int position) {
        this.x = x; // x koordinatını atadık
        this.y = y; // y koordinatını atadık
        this.position = position; // Pozisyon numarasını atadık
        this.type = type; // Türü atadık (örneğin 'treasure', 'trap' vb.)
        this.next = null; // İlk başta 'next' (sonraki düğüm) yok
        this.prev = null; // İlk başta 'prev' (önceki düğüm) yok
    }
}
