package treasuregame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class OzturkPinarbasiSecondLevelPanel extends JPanel {

    ImageIcon diceIcon;
    Image diceStatic, background, playerIcon;
    JButton rollButton;
    String username, level;
    int score = 0;
    OzturkPinarbasiSecondLevelNode currentNode;
    OzturkPinarbasiSecondLevelBoard board;
    JPanel dicePanel;
    JLabel feedbackLabel;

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

    public OzturkPinarbasiSecondLevelPanel(String username, String level) {
        this.username = username; // Kullanıcı adını aldık
        this.level = level; // Seviye bilgisini aldık

        JFrame frame = (JFrame) SwingUtilities.getWindowAncestor(this);
        if (frame != null) {
            frame.setTitle("Treasure Hunt Adventure Game - Second Level"); // Pencere başlığını ayarladık
        }

        board = new OzturkPinarbasiSecondLevelBoard(xPoints, yPoints); // 2. seviye tahtasını oluşturduk
        currentNode = board.head; // Başlangıç düğümünü belirledik

        setLayout(null); // Düzenleme tarzını null yaptık
        setPreferredSize(new Dimension(800, 800)); // Panel boyutlarını ayarladık

        diceIcon = new ImageIcon(getClass().getResource("/treasuregame/dice.png")); // Zar ikonu
        diceStatic = diceIcon.getImage(); // Zar resmini alıyoruz
        background = new ImageIcon(getClass().getResource("/treasuregame/arkaPlan.png")).getImage(); // Arka plan resmini aldık
        playerIcon = new ImageIcon(getClass().getResource("/treasuregame/player.png")).getImage(); // Oyuncu simgesini aldık

        rollButton = new JButton("ROLL"); // Zar butonunu oluşturduk
        rollButton.setBounds(0, 80, 80, 30); // Buton konumunu ayarladık
        rollButton.setBackground(Color.BLACK); // Buton rengini ayarladık
        rollButton.setForeground(Color.WHITE); // Buton yazı rengini ayarladık

        dicePanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.drawImage(diceStatic, 10, 10, 60, 60, this); // Zar resmi çizdik
            }
        };
        dicePanel.setLayout(null); // İç düzeni ayarladık
        dicePanel.setBounds(30, 300, 80, 120); // Panel konumunu ve boyutunu ayarladık
        dicePanel.setBackground(new Color(220, 220, 220, 200)); // Arka plan rengini ayarladık

        rollButton.setBounds(0, 80, 80, 30); // Zar butonunun konumunu ayarladık
        rollButton.setBackground(Color.BLACK); // Zar butonunun rengini ayarladık
        rollButton.setForeground(Color.WHITE); // Zar butonunun yazı rengini ayarladık

        dicePanel.add(rollButton); // Butonu panel içine ekledik
        add(dicePanel); // Paneli ana panele ekledik

        feedbackLabel = new JLabel("", SwingConstants.CENTER); // Geri bildirim label'ı oluşturduk
        feedbackLabel.setBounds(200, 700, 400, 30); // Geri bildirim konumu ve boyutunu ayarladık
        feedbackLabel.setFont(new Font("Segoe UI Emoji", Font.BOLD, 16)); // 
        feedbackLabel.setForeground(Color.WHITE); 
        feedbackLabel.setOpaque(true); 
        feedbackLabel.setBackground(new Color(0, 0, 0, 180)); 
        feedbackLabel.setVisible(false);
        add(feedbackLabel); //

        rollButton.addActionListener(e -> {
            int roll = (int) (Math.random() * 6) + 1; // Zar değeri 1 ile 6 arasında rastgele seçilmesini sağladık

            diceIcon = new ImageIcon(getClass().getResource("/treasuregame/dice" + roll + ".png")); // Zar resmini değiştirdik
            diceStatic = diceIcon.getImage(); // Yeni zar resmini aldık
            repaint(); // Paneli yeniden çizdik

            Timer timer = new Timer(500, ev -> { // ikon 0.5 saniye sonra hareket etmeye başlamasını sağladık
                for (int i = 0; i < roll && currentNode.next != null; i++) { // Zarı atıp, belirtilen adımlar kadar ilerlemesini sağladık
                    currentNode = currentNode.next;
                }

                switch (currentNode.type) { // Düğüm türüne göre işlemi yaptık
                    case "treasure" -> {
                        score += 10; 
                        showMessage("💰 You reached the treasure! +10 points");
                    }
                    case "trap" -> {
                        score -= 5; 
                        showMessage("⚠ Trap! -5 points");
                    }
                    // "forward" komutu için zamanlayıcı başlattık
                    case "forward" -> {
                        // 300 milisaniyelik bir gecikme ekleyerek hareket komutunu almayı başlattık
                        Timer delayTimer = new Timer(300, evt -> {
                            // Kullanıcıdan ileri gitmek için kaç adım atmak istediğini sorduk
                            askForSteps("Forward", "How many steps would you like to move forward?");
                        });
                        // Zamanlayıcının sadece bir kez çalışmasını sağladık
                        delayTimer.setRepeats(false);
                        // Zamanlayıcıyı başlattık
                        delayTimer.start();
                    }

                    // "backward" komutu için zamanlayıcı başlattık
                    case "backward" -> {
                        // 300 milisaniyelik bir gecikme ekleyerek hareket komutunu almayı başlattık
                        Timer delayTimer = new Timer(300, evt -> {
                            // Kullanıcıdan geri gitmek için kaç adım atmak istediğini sorduk
                            askForSteps("Backward", "How many steps would you like to move backward?");
                        });
                        // Zamanlayıcının sadece bir kez çalışmasını sağladık
                        delayTimer.setRepeats(false);
                        // Zamanlayıcıyı başlattık
                        delayTimer.start();
                    }

                    case "bigTreasure" -> { // Büyük hazine durumu kontrol ettik
                        score += 50; 
                        showMessage("💎 You reached the Big Treasure! +50 points");
                    }
                }

                repaint(); // Paneli yeniden çizdik

                if (currentNode.type.equals("finish")) { // Finish noktasına gelindiğinde
                    saveScore(); // Skoru kaydettik
                    showFinalMessageAndReturnToMenu(); // Son mesajı gösterip ana menüye dönmesini sağladık
                }
            });

            timer.setRepeats(false); 
            timer.start(); 
        });
    }

    private void askForSteps(String direction, String message) {
        int steps = -1; // Başlangıçta adım sayısı -1 olarak ayarladık

        while (steps == -1) { 
            String input = JOptionPane.showInputDialog(this, message); 

            if (input == null || input.trim().isEmpty()) { 
                JOptionPane.showMessageDialog(this, "You didn't enter any number. Please enter a number.");
                continue;
            }

            try {
                steps = Integer.parseInt(input); 
                if (steps < 1 || steps > 6) { 
                    JOptionPane.showMessageDialog(this, "Please enter a number between 1 and 6.");
                    steps = -1;
                }
            } catch (NumberFormatException e) { 
                JOptionPane.showMessageDialog(this, "Invalid input! Please enter a valid number.");
            }
        }

        // Adım sayısı kadar ilerleme veya geri gitme
        for (int i = 0; i < steps; i++) {
            if ("Forward".equals(direction) && currentNode.next != null) {
                currentNode = currentNode.next; // İleri doğru hareket etmesini sağladık
            } else if ("Backward".equals(direction) && currentNode.prev != null) {
                currentNode = currentNode.prev; // Geriye doğru hareket etmesini sağladık
            }
        }

        // Şimdi, geldiğimiz kutuyu kontrol etmeliyiz
        switch (currentNode.type) {
            case "treasure" -> {
                score += 10; 
                showMessage("💰 You reached the treasure! +10 points");
            }
            case "trap" -> {
                score -= 5; 
                showMessage("⚠ Trap! -5 points");
            }
            case "bigTreasure" -> {
                score += 50; 
                showMessage("💎 You reached the Big Treasure! +50 points");
            }
            // "forward" komutu için zamanlayıcı başlattık
            case "forward" -> {
                // 300 milisaniyelik bir gecikme ekleyerek hareket komutunu almayı başlattık
                Timer delayTimer = new Timer(300, evt -> {
                    // Kullanıcıdan ileri gitmek için kaç adım atmak istediğini sor
                    askForSteps("Forward", "How many steps would you like to move forward?");
                });
                // Zamanlayıcının sadece bir kez çalışmasını sağladık
                delayTimer.setRepeats(false);
                // Zamanlayıcıyı başlattık
                delayTimer.start();
            }

// "backward" komutu için zamanlayıcı başlattık
            case "backward" -> {
                // 300 milisaniyelik bir gecikme ekleyerek hareket komutunu almayı başlattık
                Timer delayTimer = new Timer(300, evt -> {
                    // Kullanıcıdan geri gitmek için kaç adım atmak istediğini sor
                    askForSteps("Backward", "How many steps would you like to move backward?");
                });
                // Zamanlayıcının sadece bir kez çalışmasını sağladık
                delayTimer.setRepeats(false);
                // Zamanlayıcıyı başlat
                delayTimer.start();
            }

        }

        repaint(); // Paneli yeniden çizdik

        if (currentNode.type.equals("finish")) { // Finish noktasına gelindiğinde
            saveScore(); // Skoru kaydettik
            showFinalMessageAndReturnToMenu(); // Son mesajı gösterip ana menüye döndük
        }
    }

    private void showMessage(String message) {
        JLabel messageLabel = new JLabel(message, SwingConstants.CENTER); // Mesaj label'ı oluşturduk
        messageLabel.setFont(new Font("Arial", Font.BOLD, 16));
        messageLabel.setBounds(200, 350, 400, 50); 
        messageLabel.setForeground(Color.BLACK); 
        messageLabel.setBackground(new Color(255, 255, 255, 180)); 
        messageLabel.setOpaque(true); 
        add(messageLabel); 

        // Timer ile mesajın 1.5 saniye sonra kaldırılmasını sağladık
        Timer messageTimer = new Timer(1500, e -> {
            remove(messageLabel); // Mesajı kaldırdık
            repaint(); 
        });
        messageTimer.setRepeats(false); // Timer sadece bir kez çalışacak şekilde ayarladık
        messageTimer.start(); // Timer başlattık
    }

    private void showFinalMessageAndReturnToMenu() {
        int option = JOptionPane.showConfirmDialog(
                this,
                "🎉 You finished the game! Your score: " + score + "\nWould you like to play again?", // Oyun sonu mesajı
                "Game Over",
                JOptionPane.YES_NO_OPTION
        );

        if (option == JOptionPane.YES_OPTION) { // Eğer tekrar oynamak istenirse
            JFrame secondFrame = new JFrame("Treasure Hunt Adventure Game - Second Level");
            secondFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
            secondFrame.setResizable(false); 
            secondFrame.add(new OzturkPinarbasiSecondLevelPanel(username, "2")); 
            secondFrame.pack(); 
            secondFrame.setLocationRelativeTo(null); 
            secondFrame.setVisible(true); 

            SwingUtilities.getWindowAncestor(this).dispose(); // Önceki pencereyi kapattık
        } else { // Eğer tekrar oynamak istenmezse
            showMainMenu(); // Ana menüyü gösterdik
        }
    }

    private void saveScore() {
        String levelFormatted = level.matches("\\d+") ? "level" + level : level; // Seviye formatını oluşturduk

        try (FileWriter file = new FileWriter("src/treasuregame/score.txt", true)) {
            file.write(username + "," + levelFormatted + "," + score + "\n"); // Skoru dosyaya kaydettik
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Score could not be saved:\n" + ex.getMessage()); 
        }
    }

    private void showMainMenu() {
        SwingUtilities.invokeLater(() -> {
            new OzturkPinarbasiMainMenu().setVisible(true); // Ana menüyü gösterdik
            SwingUtilities.getWindowAncestor(this).dispose(); // Bu pencereyi kapattık
        });
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(background, 0, 0, getWidth(), getHeight(), this); // Arka planı çizdik

        OzturkPinarbasiSecondLevelNode current = board.head;

        // Bağlantı çizgilerini çizdik
        g.setColor(Color.GRAY);
        while (current != null && current.next != null) {
            g.drawLine(current.x + 25, current.y + 25, current.next.x + 25, current.next.y + 25); // Bağlantıları çizdik
            current = current.next;
        }
// Her bir kutuyu ve sembolünü çizdik
        current = board.head;
        while (current != null) {
            // Düğüm türüne göre renkleri belirliyoruz
            switch (current.type) {
                case "start" ->
                    g.setColor(Color.GREEN); // Başlangıç noktası
                case "finish" ->
                    g.setColor(Color.BLUE); // Bitiş noktası
                case "treasure" ->
                    g.setColor(new Color(255, 223, 0)); // Hazine
                case "trap" ->
                    g.setColor(new Color(255, 102, 102)); // Tuzak
                case "forward" ->
                    g.setColor(new Color(153, 255, 153)); // İleri gitme
                case "backward" ->
                    g.setColor(new Color(204, 153, 255)); // Geri gitme
                case "bigTreasure" ->
                    g.setColor(new Color(0, 255, 255)); // Büyük Hazine
                default ->
                    g.setColor(Color.WHITE); // Diğer durumlar
            }

            // Daire olarak kutu çizimi
            g.fillOval(current.x, current.y, 50, 50);
            g.setColor(Color.BLACK);
            g.drawOval(current.x, current.y, 50, 50);

            String icon = switch (current.type) {
                case "start" ->
                    "🚩";
                case "finish" ->
                    "🏁";
                case "treasure" ->
                    "💰";
                case "trap" ->
                    "⚠";
                case "forward" ->
                    "⏩";
                case "backward" ->
                    "⏪";
                case "bigTreasure" ->
                    "💎"; // Büyük Hazine ikonu
                default ->
                    String.valueOf(current.position); // Diğer durumlar için pozisyon
            };

            g.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 18));
            FontMetrics fm = g.getFontMetrics();
            int tw = fm.stringWidth(icon);
            g.drawString(icon, current.x + (50 - tw) / 2, current.y + 30); // İkonu çiziyoruz

            current = current.next;//sıradaki kutuya geçilir
        }

        // Oyuncunun ikonunu mevcut konumuna çizdik
        g.drawImage(playerIcon, currentNode.x + 10, currentNode.y + 10, 30, 30, this);
    }

}
