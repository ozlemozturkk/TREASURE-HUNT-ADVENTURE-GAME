package treasuregame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

// Rastgele sayı üretmek için Random sınıfını ekledik
import java.util.Random;

public class OzturkPinarbasiFirstLevelPanel extends JPanel {

    Image diceIcon;// zar görseli
    Image arkaPlan, playerIcon; // arka plan ve oyuncu görseli
    JButton rollButton; // zar butonu 
    String username, level; // oyuncu adı ve seviye bilgisi
    int score = 0;// puan tutmasını sağlar . 

    OzturkPinarbasiFirstLevelNode currentNode; // oyuncunun bulunduğu konum
    OzturkPinarbasiFirstLevelBoard board; // tüm kutuların bulunduğu tahta 
    JPanel dicePanel; // zarın panelini oluşturduk
    JLabel feedbackLabel; // tuzak ve altına geldiğinde feedback vermesi için oluşturduk

    // Tahtadaki kutuların X ve Y koordinatlarını tanımladık
    int[] xPoints = {
        200, 260, 320, 380, 440, 500,
        500, 500,
        440, 380, 320, 260, 200,
        200, 200,
        260, 320, 380, 440, 440,
        500, 500, 500,
        440, 380, 320, 260, 200,
        200, 200,
        260, 320, 380, 440,
        440, 440,
        380, 320, 260, 200
    };
    int[] yPoints = {
        70, 70, 70, 70, 70, 70,
        130, 190,
        190, 190, 190, 190, 190,
        250, 310,
        310, 310, 310, 310, 310,
        310, 370, 430,
        430, 430, 430, 430, 430,
        490, 550,
        550, 550, 550, 550,
        610, 670,
        670, 670, 670, 670
    };

        //oyun başladığında çalışır 
    public OzturkPinarbasiFirstLevelPanel(String username, String level) {
        // Kullanıcı adı ve seviye bilgisini sakladık
        this.username = username;
        this.level = level;

        // Oyun tahtasını ve başlangıç kutusunu oluşturduk
        board = new OzturkPinarbasiFirstLevelBoard(xPoints, yPoints);
        currentNode = board.head;

        // Panelin boyutunu ve düzenini ayarladık
        setLayout(null);
        setPreferredSize(new Dimension(800, 800));

        // Gerekli görselleri yükledik
        diceIcon = new ImageIcon(getClass().getResource("/treasuregame/dice.png")).getImage();
        arkaPlan = new ImageIcon(getClass().getResource("/treasuregame/arkaPlan.png")).getImage();
        playerIcon = new ImageIcon(getClass().getResource("/treasuregame/player.png")).getImage();

        // Zar atma butonunu oluşturduk
        rollButton = new JButton("ROLL");
        rollButton.setBounds(0, 80, 80, 30);
        rollButton.setBackground(Color.BLACK);
        rollButton.setForeground(Color.WHITE);

        // Zarı gösterecek küçük paneli oluşturduk
        dicePanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(diceIcon, 10, 10, 60, 60, this);
            }
        };
        dicePanel.setLayout(null);
        dicePanel.setBounds(30, 300, 80, 120);
        dicePanel.setBackground(new Color(220, 220, 220, 200));
        dicePanel.add(rollButton);
        add(dicePanel);

        // Oyuncuya bilgi verecek etiketi ekledik
        feedbackLabel = new JLabel("", SwingConstants.CENTER);
        feedbackLabel.setBounds(200, 700, 400, 30);
        feedbackLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 16));
        feedbackLabel.setForeground(Color.WHITE);
        feedbackLabel.setOpaque(true);
        feedbackLabel.setBackground(new Color(0, 0, 0, 180));
        feedbackLabel.setVisible(false);
        add(feedbackLabel);

        // Zar butonuna tıklanınca ne olacağını tanımladık
        rollButton.addActionListener(e -> {
            // 1-6 arasında rastgele bir sayı ürettik
            int roll = (int) (Math.random() * 6) + 1;

            // Zar görselini güncelledik
            diceIcon = new ImageIcon(getClass().getResource("/treasuregame/dice" + roll + ".png")).getImage();

            repaint();//Zar ekranını günceller , son durumu yeniden çizer . 

            // Oyuncunun hareketini kısa bir gecikmeyle yaptık
            Timer timer = new Timer(500, ev -> {
                // Zar kadar ilerledik
                for (int i = 0; i < roll && currentNode.next != null; i++) {
                    currentNode = currentNode.next;
                }

                // Oyuncunun geldiği kutunun türüne göre puanı güncelledik
                if (currentNode.type.equals("treasure")) {
                    score += 10;
                    showFeedback("💰 You landed on a treasure! +10 points");
                } else if (currentNode.type.equals("trap")) {
                    score -= 5;
                    showFeedback("⚠ Trap! -5 points");
                } else if (currentNode.type.equals("bigTreasure")) {
                    score += 50;
                    showFeedback("💎 You landed on the big treasure! +50 points");
                }

                repaint();//Zar ekranını günceller , son durumu yeniden çizer . 

                // Eğer bitiş kutusuna ulaşıldıysa oyunu bitirdik
                if (currentNode.type.equals("finish")) {
                    saveScore(); // Skoru kaydettik

                    // Oyuncuya devam etmek isteyip istemediğini sorduk
                    int option = JOptionPane.showOptionDialog(
                            this,
                            "🎉 Congratulations! You completed the game.\n\nYour score: " + score
                            + "\n\nWould you like to continue?",
                            "Game Over",
                            JOptionPane.YES_NO_OPTION,
                            JOptionPane.INFORMATION_MESSAGE,
                            null,
                            new String[]{"Yes, Proceed to Level 2", "No, Return to Main Menu"},
                            "Yes, Proceed to Level 2"
                    );

                    // Seçime göre ya 2. seviyeyi başlattık ya da ana menüye döndük
                    if (option == JOptionPane.YES_OPTION) {
                        JFrame secondFrame = new JFrame("Treasure Hunt Adventure Game - Second Level");
                        secondFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                        secondFrame.setResizable(false);
                        secondFrame.add(new OzturkPinarbasiSecondLevelPanel(username, "2"));
                        secondFrame.pack();
                        secondFrame.setLocationRelativeTo(null);
                        secondFrame.setVisible(true);

                        SwingUtilities.getWindowAncestor(this).dispose();//bu satır , level1 in penceresini kapatır .
                    } else {
                        showMainMenu();
                    }
                }
            });
            timer.setRepeats(false); 
            timer.start();
        });
    }

    // Kullanıcıya bilgi mesajı göstermek için metot oluşturduk
    private void showFeedback(String message) {
        feedbackLabel.setText(message);
        feedbackLabel.setVisible(true);
        Timer timer = new Timer(1500, e -> feedbackLabel.setVisible(false));
        timer.setRepeats(false);
        timer.start();
    }

    // Oyunun sonunda ana menüye dönen metodu yazdık
    private void showMainMenu() {
        JDialog dialog = new JDialog();
        dialog.setUndecorated(true);
        dialog.setLayout(new BorderLayout());
        dialog.add(new JLabel("🎉 You completed level 1! Your score: " + score + "  Returning to the main menu...", SwingConstants.CENTER), BorderLayout.CENTER);
        dialog.setSize(500, 100);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        Timer timer = new Timer(1500, e -> {
            dialog.dispose();
            new OzturkPinarbasiMainMenu().setVisible(true);
            SwingUtilities.getWindowAncestor(this).dispose();
        });
        timer.setRepeats(false);
        timer.start();
    }

    // Skoru dosyaya kaydetmek için metot yazdık
    private void saveScore() {
        try (FileWriter file = new FileWriter("src/treasuregame/score.txt", true)) {
            file.write(username + "," + level + "," + score + "\n");
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Score could not be saved:\n" + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Panelin nasıl çizileceğini belirledik
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Arka planı çizdik
        g.drawImage(arkaPlan, 0, 0, getWidth(), getHeight(), this);

        // Kutu bağlantı çizgilerini çizdik
        OzturkPinarbasiFirstLevelNode current = board.head;
        g.setColor(Color.GRAY);
        while (current != null && current.next != null) {
            g.drawLine(current.x + 25, current.y + 25, current.next.x + 25, current.next.y + 25);
            current = current.next;
        }

        // Her bir kutuyu ve sembolünü çizdik
        current = board.head;
        while (current != null) {
            switch (current.type) {
                case "start" ->
                    g.setColor(Color.GREEN);
                case "finish" ->
                    g.setColor(Color.BLUE);
                case "treasure" ->
                    g.setColor(new Color(255, 223, 0));
                case "trap" ->
                    g.setColor(new Color(255, 102, 102));
                case "bigTreasure" ->
                    g.setColor(new Color(255, 165, 0));
                default ->
                    g.setColor(Color.WHITE);
            }

            g.fillRect(current.x, current.y, 50, 50);
            g.setColor(Color.BLACK);
            g.drawRect(current.x, current.y, 50, 50);

            String icon = switch (current.type) {
                case "start" ->
                    "🚩";
                case "finish" ->
                    "🏁";
                case "treasure" ->
                    "💰";
                case "trap" ->
                    "⚠";
                case "bigTreasure" ->
                    "💎";
                default ->
                    String.valueOf(current.position);
            };

            g.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
            FontMetrics fm = g.getFontMetrics();
            int tw = fm.stringWidth(icon);
            g.drawString(icon, current.x + (50 - tw) / 2, current.y + 35);

            current = current.next;//sıradaki kutuya geçilir
        }

        // Oyuncunun ikonunu mevcut konumuna çizdik
        g.drawImage(playerIcon, currentNode.x + 10, currentNode.y + 10, 30, 30, this);
    }

    // Test etmek için ana metodu yazdık
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Perfect Pirate Treasure Game");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.add(new OzturkPinarbasiFirstLevelPanel("Player", "1"));
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
