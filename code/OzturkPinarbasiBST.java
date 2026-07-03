package treasuregame;

public class OzturkPinarbasiBST<T extends Comparable<T>> {
    
    OzturkPinarbasiBSTNode<T> root; // Ağacın kök düğümü

  
     //Yeni bir veriyi ikili arama ağacına ekleriz.
    public void insert(T newData) {
        OzturkPinarbasiBSTNode<T> newNode = new OzturkPinarbasiBSTNode<>(newData);  // Yeni düğüm oluştururuz
        if (root == null) {  // Kök boşsa, yeni düğüm kök olur
            root = newNode;
        } else {
            OzturkPinarbasiBSTNode<T> temp = root;
            while (true) {
                if (newData.compareTo(temp.data) < 0) {  // Veri küçükse sola gideriz
                    if (temp.left == null) {
                        temp.left = newNode;  // Sol alt dal boşsa yeni düğümü oraya ekleriz
                        return;
                    }
                    temp = temp.left;  // Sol alt dala geçeriz
                } else {  // Veri büyükse sağa gideriz
                    if (temp.right == null) {
                        temp.right = newNode;  // Sağ alt dal boşsa yeni düğümü oraya ekleriz
                        return;
                    }
                    temp = temp.right;  // Sağ alt dala geçeriz
                }
            }
        }
    }

    
     // Ağacın en küçük değerini buluruz.
    public T findMin() {
        if (root == null) return null;  // Kök boşsa, null döneriz
        OzturkPinarbasiBSTNode<T> temp = root;
        while (temp.left != null) {  // Sol alt dala giderek en küçük değeri buluruz
            temp = temp.left;
        }
        return temp.data;  // En küçük değeri döneriz
    }

   
     // Ağacın en büyük değerini buluruz.
    public T findMax() {
        if (root == null) return null;  // Kök boşsa, null döneriz
        OzturkPinarbasiBSTNode<T> temp = root;
        while (temp.right != null) {  // Sağ alt dala giderek en büyük değeri buluruz
            temp = temp.right;
        }
        return temp.data;  // En büyük değeri döneriz
    }

    
     //İnorder (sıralı) travers işlemi ile ağacın elemanlarını yazdırırız.
    public void inOrder() {
        inOrder(root);  // Kökten başlayarak in-order yaparız
        System.out.println();
    }

   
     //Verilen düğümden başlayarak in-order traversal işlemi yaparız.
    private void inOrder(OzturkPinarbasiBSTNode<T> node) {
        if (node != null) {
            inOrder(node.left);  // Sol alt ağaca gideriz
            System.out.println(node.data);  // Düğümü yazdırırız
            inOrder(node.right);  // Sağ alt ağaca gideriz
        }
    }

    
     // Ağacın kök düğümünü döneriz.
    public OzturkPinarbasiBSTNode<T> getRoot() {
        return root;  // Kök düğümü döneriz
    }
}
