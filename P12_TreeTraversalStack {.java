public class P12_TreeTraversalStack {

    static class Node {
        char data;
        Node left, right;
        Node(char d, Node l, Node r) { data = d; left = l; right = r; }
    }

    // 1. Pre-Order dengan Stack: Node -> Kiri -> Kanan
    static void preOrder(Node root) {
        if (root == null) return;
        Node[] stack = new Node[20];
        int top = 0;
        stack[top] = root;

        while (top >= 0) {
            Node cur = stack[top];
            top--;
            System.out.print(cur.data + " ");

            // Kanan masuk dulu supaya Kiri keluar lebih awal
            if (cur.right != null) { top++; stack[top] = cur.right; }
            if (cur.left != null)  { top++; stack[top] = cur.left; }
        }
    }

    // 2. In-Order dengan Stack: Kiri -> Node -> Kanan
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

    // 3. Post-Order dengan Stack: Kiri -> Kanan -> Node
    static void postOrder(Node root) {
        if (root == null) return;
        Node[] stack = new Node[20];
        int[] state = new int[20]; // 1 = belum dicek anaknya, 2 = siap dicetak
        int top = 0;
        stack[top] = root;
        state[top] = 1;

        while (top >= 0) {
            Node cur = stack[top];
            int st = state[top];
            top--;

            if (st == 1) {
                top++; stack[top] = cur; state[top] = 2;
                if (cur.right != null) { top++; stack[top] = cur.right; state[top] = 1; }
                if (cur.left != null)  { top++; stack[top] = cur.left;  state[top] = 1; }
            } else {
                System.out.print(cur.data + " ");
            }
        }
    }

    public static void main(String[] args) {
        Node d = new Node('D', null, null);
        Node b = new Node('B', d, null);
        Node c = new Node('C', null, null);
        Node root = new Node('A', b, c);

        preOrder(root);  System.out.println();
        inOrder(root);   System.out.println();
        postOrder(root); System.out.println();
    }
}