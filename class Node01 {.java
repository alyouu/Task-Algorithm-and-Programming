class Node01 {
    int data;
    Node01 next;
    Node01(int d) { data = d; }
}

class LinkedList01 {
    Node01 head;
    void tampilkan() {
        for (Node01 cur = head; cur != null; cur = cur.next)
            System.out.print(cur.data + " -> ");
        System.out.println("null");
    }

    void tambah_depan(int data) {
        Node01 baru = new Node01(data);
        baru.next = head;
        head = baru;
    }

    void tambah_belakang(int data) {
        Node01 baru = new Node01(data);
        if (head == null) { head = baru; return; }
        Node01 cur = head;
        while (cur.next != null) cur = cur.next;
        cur.next = baru;
    }

    void sisip_setelah(int target, int data) {
        Node01 cur = head;
        while (cur != null && cur.data != target) cur = cur.next;
        if (cur == null) { System.out.println(target + " tidak ada"); return; }
        Node01 baru = new Node01(data);
        baru.next = cur.next;
        cur.next = baru;
    }

    void hapus(int data) {
        if (head == null) return;
        if (head.data == data) { head = head.next; return; }
        Node01 prev = head;
        while (prev.next != null && prev.next.data != data) prev = prev.next;
        if (prev.next != null) prev.next = prev.next.next;
    }

    int cari(int data) {
        int pos = 0;
        for (Node01 cur = head; cur != null; cur = cur.next, pos++)
            if (cur.data == data) return pos;
        return -1;
    }

    int ambil_ke(int nomor) {
        Node01 cur = head;
        for (int i = 0; i < nomor && cur != null; i++) cur = cur.next;
        return (cur == null) ? -1 : cur.data;
    }

    void sisip_urut(int data) {
        Node01 baru = new Node01(data);
        if (head == null || data <= head.data) {
            baru.next = head;
            head = baru;
            return;
        }
        Node01 cur = head;
        while (cur.next != null && cur.next.data < data) cur = cur.next;
        baru.next = cur.next;
        cur.next = baru;
    }
}

public class P01_LinkedList {
    public static void main(String[] args) {
        LinkedList01 list = new LinkedList01();
        list.tambah_depan(48);
        list.tambah_depan(57);
        list.tambah_depan(25);
        list.tambah_belakang(37);
        list.sisip_setelah(57, 99);
        list.tampilkan(); // 25 -> 57 -> 99 -> 48 -> 37 -> null

        System.out.println("Posisi 48 : " + list.cari(48));
        System.out.println("Data ke-2 : " + list.ambil_ke(2));

        list.hapus(99);
        list.hapus(25);
        list.tampilkan();

        System.out.println("\n--- Sorted List ---");
        LinkedList01 urut = new LinkedList01();
        for (int x : new int[]{25, 57, 48, 37, 12}) {
            urut.sisip_urut(x);
            urut.tampilkan();
        }
    }
}