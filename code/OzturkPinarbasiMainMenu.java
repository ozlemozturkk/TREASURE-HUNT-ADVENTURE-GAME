package treasuregame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.util.Scanner;
import treasuregame.OzturkPinarbasiBST;
import treasuregame.OzturkPinarbasiBSTNode;
import treasuregame.OzturkPinarbasiFDemo;
import treasuregame.OzturkPinarbasiPlayer;

public class OzturkPinarbasiMainMenu extends JFrame {
    JButton startButton, scoreButton;

    OzturkPinarbasiMainMenu() {
        // Ana menü başlığı ve pencere ayarları
        setTitle("Treasure Hunt Adventure Game - Main Menu");
        setLayout(null); // Bu, özel buton yerleşimlerini yapabilmek için
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Pencereyi ekranda ortala
        
        // Arka plan görseli
        ImageIcon backgroundImage = new ImageIcon(getClass().getResource("backGround.jpg"));
        JLabel backgroundLabel = new JLabel(backgroundImage);
        backgroundLabel.setBounds(0, 0, getWidth(), getHeight());
        add(backgroundLabel);

        // Start Butonu
        startButton = new JButton("Start Game");
        startButton.setBounds(200, 100, 200, 50); // Butonun boyutu ve konumu
        startButton.setBackground(new Color(255, 223, 0)); // Altın rengi
        startButton.setForeground(Color.BLACK);
        startButton.setFont(new Font("Arial", Font.BOLD, 20));
        startButton.setFocusPainted(false);
        backgroundLabel.add(startButton); // Arka plana ekle

        startButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = JOptionPane.showInputDialog(null, "Enter your username:", "User Login", JOptionPane.PLAIN_MESSAGE);
                if (username != null && !username.trim().isEmpty()) {
                    OzturkPinarbasiFDemo game = new OzturkPinarbasiFDemo(username);
                    game.setVisible(true);
                    dispose(); // Menü kapanıyor
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter a username.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Score Butonu
        scoreButton = new JButton("Scoreboard");
        scoreButton.setBounds(200, 200, 200, 50); // Butonun boyutu ve konumu
        scoreButton.setBackground(new Color(139, 69, 19)); // Kahverengi
        scoreButton.setForeground(Color.WHITE);
        scoreButton.setFont(new Font("Arial", Font.BOLD, 20));
        scoreButton.setFocusPainted(false);
        backgroundLabel.add(scoreButton); // Arka plana ekle

        scoreButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Skor tablosu için yeni pencere aç
                showScoreOptions();
            }
        });
    }

    private void showScoreOptions() {
        // Skor seçenekleri için yeni bir pencere oluştur
        JDialog scoreDialog = new JDialog(this, "Scoreboard", true);
        scoreDialog.setSize(300, 300);
        scoreDialog.setLocationRelativeTo(this);

        // Dikey yerleşim için BoxLayout kullanıyoruz
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // Kullanıcıya özel skor butonu
        JButton userScoresButton = new JButton("User-Specific Score");
        userScoresButton.setAlignmentX(Component.CENTER_ALIGNMENT); // Ortala
        userScoresButton.setMaximumSize(new Dimension(200, 40)); // Buton genişlik ayarı
        userScoresButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = JOptionPane.showInputDialog(null, "Enter your username:", "User Login", JOptionPane.PLAIN_MESSAGE);
                if (username != null && !username.trim().isEmpty()) {
                    showUserScore(username.trim());
                } else {
                    JOptionPane.showMessageDialog(null, "Please enter a username.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Tüm skorlar butonu
        JButton allScoresButton = new JButton("All Scores");
        allScoresButton.setAlignmentX(Component.CENTER_ALIGNMENT); // Ortala
        allScoresButton.setMaximumSize(new Dimension(200, 40)); // Buton genişlik ayarı
        allScoresButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                showAllScores();
            }
        });

        // Butonları panel'e ekliyoruz
        panel.add(Box.createVerticalGlue()); // Üstten boşluk
        panel.add(userScoresButton);
        panel.add(Box.createRigidArea(new Dimension(0, 20))); // Butonlar arası boşluk
        panel.add(allScoresButton);
        panel.add(Box.createVerticalGlue()); // Alttan boşluk

        // Paneli skor dialog'a ekliyoruz
        scoreDialog.add(panel);
        scoreDialog.setVisible(true);
    }

    private void showAllScores() {
        try {
            FileWriter file = new FileWriter("src/treasuregame/score.txt", true);
            file.close();

            Scanner sc = new Scanner(new java.io.File("src/treasuregame/score.txt"));
            StringBuilder sb = new StringBuilder();
            sb.append("All Scores:\n");

            while (sc.hasNextLine()) {
                String line = sc.nextLine();// dosyadaki  bir satırı okur
                if (line.trim().isEmpty()) continue; // Boş satırları atla
                sb.append(line).append("\n");
            }

            sc.close();

            JTextArea textArea = new JTextArea(sb.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 300));
            JOptionPane.showMessageDialog(null, scrollPane, "All Scores", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showUserScore(String username) {
        try {
            Scanner sc = new Scanner(new java.io.File("src/treasuregame/score.txt"));
            OzturkPinarbasiBST<OzturkPinarbasiPlayer> bst = new OzturkPinarbasiBST<>(); // Player tipi ile BST oluşturuyoruz
            boolean found = false;

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String user = parts[0].trim();
                    String level = parts[1].trim();
                    int score = Integer.parseInt(parts[2].trim());

                    // kullanıcının girdiği ad(username) ile mevcut kullanıcı adı(user) karşılaştırır.
                    if (user.toLowerCase().equals(username.toLowerCase())) {
                        // Player nesnesi oluşturuluyor
                        OzturkPinarbasiPlayer player = new OzturkPinarbasiPlayer(score, user, level);
                        // Player nesnesi BST'ye ekleniyor
                        bst.insert(player);
                        found = true;
                    }
                }
            }
            sc.close();

            if (!found) {
                JOptionPane.showMessageDialog(null, "No score found for this user.", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Skorları sıralı şekilde almak için
            StringBuilder allScores = new StringBuilder();
            collectScoresInOrder(bst.getRoot(), allScores); // in-order traversal yapıyoruz

            // Best ve Worst skorları buluyoruz
            OzturkPinarbasiPlayer bestPlayer = bst.findMax(); // En yüksek skoru bul
            OzturkPinarbasiPlayer worstPlayer = bst.findMin(); // En düşük skoru bul

            // Kullanıcıya özel skorları güzel formatta göstereceğiz
            StringBuilder finalResult = new StringBuilder();
            finalResult.append("User: ").append(username).append("\n");
            finalResult.append("All the scores: ").append(allScores.toString()).append("\n");
            finalResult.append("Best Score: ").append(bestPlayer.score).append(" (").append(bestPlayer.level).append(")\n");
            finalResult.append("Worst Score: ").append(worstPlayer.score).append(" (").append(worstPlayer.level).append(")\n");

            // Kullanıcıya gösteriyoruz (DOSYAYA YAZMIYORUZ!)
            JTextArea textArea = new JTextArea(finalResult.toString());
            textArea.setEditable(false);
            JScrollPane scrollPane = new JScrollPane(textArea);
            scrollPane.setPreferredSize(new Dimension(400, 300));
            JOptionPane.showMessageDialog(null, scrollPane, "User-Specific Score", JOptionPane.INFORMATION_MESSAGE);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // BST içindeki skorları sırayla toplayıp formatlıyoruz
    private void collectScoresInOrder(OzturkPinarbasiBSTNode<OzturkPinarbasiPlayer> node, StringBuilder sb) {
        if (node != null) {
            collectScoresInOrder(node.left, sb);// sol alt ağaca git 
            if (sb.length() > 0) sb.append(", ");// skorlar arasına virgül ekle 
            sb.append(node.data.score).append(" (").append(node.data.level).append(")"); // skoru ve seviyeyi ekle
            collectScoresInOrder(node.right, sb);//salt ağaca git
        }
    }

    public static void main(String[] args) {
        OzturkPinarbasiMainMenu menu = new OzturkPinarbasiMainMenu();
        menu.setVisible(true);
    }
}
