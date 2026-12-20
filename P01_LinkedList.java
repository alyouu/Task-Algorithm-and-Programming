public class P01_LinkedList {

    static class Node {
        int data;
        Node next;
        Node(int d, Node n) { data = d; next = n; }
    }

    static class LinkedList {
        Node head;

        void tampil() {
            Node cur = head;
            while (cur != null) {
                System.out.print(cur.data + " -> ");
                cur = cur.next;`
            }
            System.out.println("null");
        }

        void depan(int d) {
            head = new Node(d, head);
        }

        void belakang(int d) {
            if (head == null) {
                head = new Node(d, null);
                return;
            }
            Node cur = head;
            while (cur.next != null) cur = cur.next;
            cur.next = new Node(d, null);
        }

        void sisip(int target, int d) {
            Node cur = head;
            while (cur != null && cur.data != target) cur = cur.next;
            if (cur != null) cur.next = new Node(d, cur.next);
        }

        void hapus(int d) {
            if (head == null) return;
            if (head.data == d) {
                head = head.next;
                return;
            }
            Node cur = head;
            while (cur.next != null && cur.next.data != d) cur = cur.next;
            if (cur.next != null) cur.next = cur.next.next;
        }

        int cari(int d) {
            Node cur = head;
            int pos = 0;
            while (cur != null) {
                if (cur.data == d) return pos;
                cur = cur.next;
                pos++;
            }
            return -1;
        }

        int ambil(int nomor) {
            Node cur = head;
            for (int i = 0; i < nomor && cur != null; i++) cur = cur.next;
            if (cur == null) return -1;
            return cur.data;
        }

        void sisipUrut(int d) {
            if (head == null || d <= head.data) {
                head = new Node(d, head);
                return;
            }
            Node cur = head;
            while (cur.next != null && cur.next.data < d) cur = cur.next;
            cur.next = new Node(d, cur.next);
        }
    }

    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.depan(48);
        list.depan(57);
        list.depan(25);
        list.belakang(37);
        list.sisip(57, 99);
        list.tampil();

        list.hapus(99);
        list.hapus(25);
        list.tampil();

        LinkedList urut = new LinkedList();
        for (int x : new int[]{25, 57, 48, 37, 12}) urut.sisipUrut(x);
        urut.tampil();
    }
}