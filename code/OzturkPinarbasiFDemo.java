package treasuregame;

import javax.swing.*;

public class OzturkPinarbasiFDemo extends JFrame {
    OzturkPinarbasiFirstLevelPanel jp1;

    OzturkPinarbasiFDemo(String username) {
        // Pencere başlığını ayarlıyoruz
        setTitle("Treasure Hunt Adventure Game - First Level");

        // İlk seviye panelini oluşturuyoruz ve ekliyoruz
        jp1 = new OzturkPinarbasiFirstLevelPanel(username, "level1"); // level1 bilgisi
        add(jp1);

        // Pencere boyutlarını ve konumunu ayarlıyoruz
        setBounds(100, 100, 700, 800);

        // Pencereyi kapattığında programın sonlanmasını sağlıyoruz
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
