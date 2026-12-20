public class P12_BinaryTreeSort {
    static class Node {
        int data;
        Node left, right;
        Node(int d) { data = d; }
    }
    
    static Node tambah(Node t, int d) {
        if (t == null) return new Node(d);
        if (d < t.data) t.left = tambah(t.left, d);
        else t.right = tambah(t.right, d);
        return t;
    }
    static void urut(Node t) {
        if (t == null) return;
        urut(t.left);
        System.out.print(t.data + " ");
        urut(t.right);
    }
    public static void main(String[] args) {
        Node root = null;
        for (int x : new int[]{25, 57, 48, 37, 12, 92, 86, 33}) {
            root = tambah(root, x);
        }
        urut(root);
        System.out.println();
    }
}