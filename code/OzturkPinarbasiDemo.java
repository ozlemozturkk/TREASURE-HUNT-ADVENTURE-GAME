package treasuregame;

public class OzturkPinarbasiDemo {//Demo sınıfı , oyunun giriş noktası olarak oluşturduk . 

    public static void main(String[] args) {    //program çalıştırıldığında ilk olarak bu main metodu çalışır.

        OzturkPinarbasiMainMenu menu = new OzturkPinarbasiMainMenu();  //Ana menüyü temsil eden MainMenu pencerisini oluşturduk.
        menu.setVisible(true);//MainMenuyu görünür hale getirdik.
    }
}
