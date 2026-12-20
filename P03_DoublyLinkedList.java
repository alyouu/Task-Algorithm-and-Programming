public class P03_DoublyLinkedList {

    static class Node {
        int data;
        Node prev, next;
        Node(int d, Node p, Node n) { data = d; prev = p; next = n; }
    }

    static class List {
        Node head, tail;

        Node cari(int x) {
            Node cur = head;
            while (cur != null && cur.data != x) cur = cur.next;
            return cur;
        }

        void tambah(int d) {
            Node baru = new Node(d, tail, null);
            if (head == null) head = baru;
            else tail.next = baru;
            tail = baru;
        }

        void maju() {
            for (Node cur = head; cur != null; cur = cur.next)
                System.out.print(cur.data + " ");
            System.out.println();
        }

        void mundur() {
            for (Node cur = tail; cur != null; cur = cur.prev)
                System.out.print(cur.data + " ");
            System.out.println();
        }

        void sisip(int target, int d) {
            Node cur = cari(target);
            if (cur == null) return;

            Node baru = new Node(d, cur, cur.next);
            if (cur.next != null) cur.next.prev = baru;
            else tail = baru;
            cur.next = baru;
        }

        void hapus(int d) {
            Node cur = cari(d);
            if (cur == null) return;

            if (cur == head) head = cur.next;
            else cur.prev.next = cur.next;

            if (cur == tail) tail = cur.prev;
            else cur.next.prev = cur.prev;
        }

        void indexGenap() {
            int i = 0;
            for (Node cur = head; cur != null; cur = cur.next) {
                if (i % 2 == 0) System.out.print(cur.data + " ");
                i++;
            }
            System.out.println();
        }

        void genapDanSebelum() {
            int i = 0;
            for (Node cur = head; cur != null; cur = cur.next) {
                if (i % 2 == 0) {
                    System.out.print(cur.data + " ");
                    if (cur.prev != null) System.out.print(cur.prev.data + " ");
                }
                i++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        List d = new List();
        for (int x : new int[]{25, 57, 48, 37}) d.tambah(x);
        d.maju();
        d.mundur();

        d.sisip(57, 99);
        d.maju();
        d.hapus(25);
        d.hapus(37);
        d.hapus(99);
        d.maju();
        d.mundur();

        List x = new List();
        for (int n : new int[]{25, 57, 48, 37, 12, 92, 86, 33}) x.tambah(n);
        x.indexGenap();
        x.genapDanSebelum();
    }
}