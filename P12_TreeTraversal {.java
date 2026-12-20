public class P12_TreeTraversal {

    static class Node {
        char data;
        Node left, right, parent;
        Node(char d) { data = d; }
    }

    static void inOrderParent(Node root) {
        Node cur = root;
        Node prev = null;

        while (cur != null) {
            Node next;
            if (prev == cur.parent) {
                if (cur.left != null) {
                    next = cur.left;
                } else {
                    System.out.print(cur.data + " ");
                    if (cur.right != null) next = cur.right;
                    else next = cur.parent;
                }
            } else if (prev == cur.left) {
                System.out.print(cur.data + " ");
                if (cur.right != null) next = cur.right;
                else next = cur.parent;
            } else {
                next = cur.parent;
            }
            prev = cur;
            cur = next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node('A');
        Node b = new Node('B');
        Node c = new Node('C');
        Node d = new Node('D');

        a.left = b;  b.parent = a;
        a.right = c; c.parent = a;
        b.left = d;  d.parent = b;

        inOrderParent(a);
        System.out.println();
    }
}