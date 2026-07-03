package treasuregame;

import java.util.Random;

public class OzturkPinarbasiSecondLevelBoard {
    OzturkPinarbasiSecondLevelNode head; // Başlangıç noktası

    // Harita boyutu ve olasılık değerleri
    private static final int BOARD_SIZE = 39; // Harita üzerindeki toplam hücre sayısı
    private static final double TREASURE_PROBABILITY = 0.4; // Hazine olma olasılığı (40%)
    private static final double TRAP_PROBABILITY = 0.2; // Tuzak olma olasılığı (20%)
    private static final double BIG_TREASURE_PROBABILITY = 0.1; // Büyük hazine olma olasılığı (10%)
    private static final double FORWARD_PROBABILITY = 0.1; // Forward olma olasılığı (10%)
    private static final double BACKWARD_PROBABILITY = 0.1; // Backward olma olasılığı (10%)

    public OzturkPinarbasiSecondLevelBoard(int[] xPoints, int[] yPoints) {
        head = new OzturkPinarbasiSecondLevelNode(xPoints[0], yPoints[0], "start", 0); // Başlangıç noktasını oluşturduk
        OzturkPinarbasiSecondLevelNode current = head;
        Random rand = new Random(); // Rastgele sayılar oluşturmak için

        // Rastgele bir yer seçiyoruz, burada büyük hazineyi yerleştireceğiz
        int bigTreasureIndex = rand.nextInt(xPoints.length - 2) + 1; // 1'den başlar, son node'da olmasın

        // Haritadaki her bir nokta için bir "node" ekledik
        for (int i = 1; i < xPoints.length; i++) {
            String nodeType = "normal"; // Başlangıçta tüm node'lar normal

            // Son noktayı "finish" olarak işaretledik
            if (i == xPoints.length - 1) {
                nodeType = "finish"; // Son nokta bitiş olacak
            }
            // Rastgele seçilen yere "bigTreasure" yerleştirdik
            else if (i == bigTreasureIndex) {
                nodeType = "bigTreasure";
            } else {
                // Forward olma olasılığına göre belirli düğümlere 'forward' yerleştirdik
                if (i % 5 == 0) {
                    nodeType = "forward"; // 5. düğüm 'forward' olacak
                }
                // Backward olma olasılığına göre belirli düğümlere 'backward' yerleştirdik
                else if (i % 4 == 0) {
                    nodeType = "backward"; // 4. düğüm 'backward' olacak
                } else {
                    // Her diğer nokta için rastgele hazine veya tuzak yerleştirdik
                    double randomValue = rand.nextDouble(); // 0 ile 1 arasında rastgele bir sayı
                    if (randomValue < TREASURE_PROBABILITY) {
                        nodeType = "treasure"; // Hazine
                    } else if (randomValue < TREASURE_PROBABILITY + TRAP_PROBABILITY) {
                        nodeType = "trap"; // Tuzak
                    }
                }
            }

            // Yeni node'u ekledik
            OzturkPinarbasiSecondLevelNode newNode = new OzturkPinarbasiSecondLevelNode(xPoints[i], yPoints[i], nodeType, i);
            current.next = newNode; // Öncekine bağlama
            newNode.prev = current; // Geri bağlantıyı kurma
            current = newNode; // Şu anki node'u güncelleme
        }
    }
}
