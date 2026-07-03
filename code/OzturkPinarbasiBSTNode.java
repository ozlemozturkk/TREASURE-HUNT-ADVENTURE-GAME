package treasuregame;

public class OzturkPinarbasiBSTNode<T extends Comparable<T>> {
    
    T data;    // Düğümün verisi
    OzturkPinarbasiBSTNode<T> left;    // Sol alt düğüm
    OzturkPinarbasiBSTNode<T> right;    // Sağ alt düğüm
    
     //Yeni bir düğüm oluşturur ve verilen veriyi atarız.
    public OzturkPinarbasiBSTNode(T data) {
        this.data = data;  // Veriyi düğüme atarız
    }
}
