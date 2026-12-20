public class P04_CircularLinkedList {

    static class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    static class CircularList {
        Node head;

        void tambah(int data) {
            Node baru = new Node(data);
            if (head == null) {
                head = baru;
                baru.next = head;
                return;
            }
            Node cur = head;
            while (cur.next != head) cur = cur.next;
            cur.next = baru;
            baru.next = head;
        }

        void tampil() {
            if (head == null) return;
            Node cur = head;
            do {
                System.out.print(cur.data + " -> ");
                cur = cur.next;
            } while (cur != head);
            System.out.println("kembali " + head.data + ");");
        }

        void putar(int jumlah) {
            if (head == null) return;
            Node cur = head;
            int i = 0;
            while (i < jumlah) {
                System.out.print(cur.data + " ");
                cur = cur.next;
                i++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        CircularList c = new CircularList();
        for (int x : new int[]{25, 57, 48, 37}) c.tambah(x);
        c.tampil();
        c.putar(10);
    }
}