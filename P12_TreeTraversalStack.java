public class P12_TreeTraversalStack {
    static class Node {
        char data;
        Node left, right;
        Node(char d, Node l, Node r) { data = d; left = l; right = r; }
    }
    static void preOrder(Node root) {
        if (root == null) return;
        Node[] stack = new Node[20];
        int top = 0;
        stack[top] = root;

        while (top >= 0) {
            Node cur = stack[top];
            top--;
            System.out.print(cur.data + " ");
            if (cur.right != null) { top++; stack[top] = cur.right; }
            if (cur.left != null)  { top++; stack[top] = cur.left; }
        }
    }
    static void inOrder(Node root) {
        Node[] stack = new Node[20];
        int top = -1;
        Node cur = root;
        while (cur != null || top >= 0) {
            while (cur != null) {
                top++;
                stack[top] = cur;
                cur = cur.left;
            }
            cur = stack[top];
            top--;
            System.out.print(cur.data + " ");
            cur = cur.right;
        }
    }
    public static void main(String[] args) {
        Node d = new Node('D', null, null);
        Node b = new Node('B', d, null);
        Node c = new Node('C', null, null);
        Node root = new Node('A', b, c);

        preOrder(root);  System.out.println();
        inOrder(root);   System.out.println();
    }
}