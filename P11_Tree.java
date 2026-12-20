public class P11_Tree {
    static class Node {
        char data;
        Node left, right;
        Node(char d, Node l, Node r) {
            data = d;
            left = l;
            right = r;
        }
    }
    static class Tree {
        Node root;
        Node makeTree(char d, Node kiri, Node kanan) {
            return new Node(d, kiri, kanan);
        }
        void tampil(Node node, String spasi) {
            if (node == null) return;
            System.out.println(spasi + node.data);
            tampil(node.left, spasi + "  ");
            tampil(node.right, spasi + "  ");
        }
    }
    public static void main(String[] args) {
        Tree t = new Tree();
        Node d = t.makeTree('D', null, null);
        Node e = t.makeTree('E', null, null);
        Node b = t.makeTree('B', d, e);
        Node c = t.makeTree('C', null, null);
        t.root = t.makeTree('A', b, c);
        t.tampil(t.root, "");
    }
}