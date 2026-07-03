package treasuregame;

import java.util.Random;

public class OzturkPinarbasiFirstLevelBoard {
    OzturkPinarbasiFirstLevelNode head; // Başlangıç noktası

    // Harita boyutu ve olasılık değerleri
    private static final int BOARD_SIZE = 39; // Harita üzerindeki toplam hücre sayısı
    private static final double TREASURE_PROBABILITY = 0.4; // Hazine olma olasılığı (40%)
    private static final double TRAP_PROBABILITY = 0.2; // Tuzak olma olasılığı (20%)

    public OzturkPinarbasiFirstLevelBoard(int[] xPoints, int[] yPoints) {
        head = new OzturkPinarbasiFirstLevelNode(xPoints[0], yPoints[0], "start", 0);        // Başlangıç noktasını oluşturuyoruz
        OzturkPinarbasiFirstLevelNode current = head;
        Random rand = new Random(); // Rastgele sayılar oluşturmak için

        // Rastgele bir yer seçiyoruz, burada büyük hazineyi yerleştireceğiz
        int bigTreasureIndex = rand.nextInt(xPoints.length - 2) + 1; // 1'den başlar, son node'da olmasın

        // Haritadaki her bir nokta için bir "node" ekliyoruz
        for (int i = 1; i < xPoints.length; i++) {
            String nodeType = "normal"; // Başlangıçta tüm node'lar normal

            // Son noktayı "finish" olarak işaretliyoruz
            if (i == xPoints.length - 1) {
                nodeType = "finish"; // Son nokta bitiş olacak
            }
            // Rastgele seçilen yere "bigTreasure" yerleştiriyoruz
            else if (i == bigTreasureIndex) {
                nodeType = "bigTreasure";
            } else {
                // Her diğer nokta için rastgele hazine veya tuzak yerleştiriyoruz
                double randomValue = rand.nextDouble(); // 0 ile 1 arasında rastgele bir sayı
                if (randomValue < TREASURE_PROBABILITY) {
                    nodeType = "treasure"; // Hazine
                } else if (randomValue < TREASURE_PROBABILITY + TRAP_PROBABILITY) {
                    nodeType = "trap"; // Tuzak
                }
            }

            // Yeni node'u ekliyoruz
            OzturkPinarbasiFirstLevelNode newNode = new OzturkPinarbasiFirstLevelNode(xPoints[i], yPoints[i], nodeType, i);
            current.next = newNode; // Öncekine bağlama
            current = newNode; // Şu anki node'u güncelleme
        }
    }
}
