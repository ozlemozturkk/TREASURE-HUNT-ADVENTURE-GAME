package treasuregame;

public class OzturkPinarbasiPlayer implements Comparable<OzturkPinarbasiPlayer> {

    int score;    // Oyuncunun puanı
    String username;    // Oyuncunun kullanıcı adı
    String level;    // Oyuncunun seviyesi

     //Oyuncuyu başlatmak için puan, kullanıcı adı ve seviye alır.
    public OzturkPinarbasiPlayer(int score, String username, String level) {
        this.score = score;   // Puanı atar
        this.username = username; // Kullanıcı adını atar
        this.level = level; // Seviyeyi atar
    }
   
     //İki oyuncuyu puanlarına göre sıralamasını sağladık.
    public int compareTo(OzturkPinarbasiPlayer other) {
        return Integer.compare(this.score, other.score);  // Puanları karşılaştırır
    }

    //Oyuncu bilgisini string olarak dönmesini sağladık.
    public String toString() {
        return "User: " + username + ", Level: " + level + ", Score: " + score;  // Bilgileri döner
    }
}
