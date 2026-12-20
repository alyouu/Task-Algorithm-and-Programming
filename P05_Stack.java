public class P05_Stack {

    static class Node {
        int data;
        Node next;
        Node(int d, Node n) { data = d; next = n; }
    }

    static class Stack {
        Node top;

        boolean kosong() {
            return top == null;
        }

        void push(int d) {
            top = new Node(d, top);
        }

        int pop() {
            if (top == null) return -1;
            int d = top.data;
            top = top.next;
            return d;
        }

        int lihat() {
            if (top == null) return -1;
            return top.data;
        }

        void tampil() {
            for (Node cur = top; cur != null; cur = cur.next)
                System.out.print(cur.data + " ");
            System.out.println();
        }
    }

    static boolean cekKurung(String teks) {
        char[] stack = new char[teks.length()];
        int top = -1;

        for (char c : teks.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                top++;
                stack[top] = c;
            } else if (c == ')' || c == ']' || c == '}') {
                if (top == -1) return false;
                char buka = stack[top];
                top--;
                if (c == ')' && buka != '(') return false;
                if (c == ']' && buka != '[') return false;
                if (c == '}' && buka != '{') return false;
            }
        }
        return top == -1;
    }

    public static void main(String[] args) {
        Stack s = new Stack();
        for (int x : new int[]{25, 57, 48}) s.push(x);
        s.tampil();
        s.pop();
        s.pop();
        s.tampil();

        Stack t = new Stack();
        for (int x : new int[]{25, 57, 48, 37, 12}) t.push(x);
        while (!t.kosong()) System.out.print(t.pop() + " ");
        System.out.println();

        System.out.println(cekKurung("{25+(57-[48+37])}"));
        System.out.println(cekKurung("{25+(57-[48+37)]}"));
    }
}