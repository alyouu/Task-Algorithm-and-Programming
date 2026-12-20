public class P07_Queue {
    static class Node {
        int data;
        Node prev, next;
        Node(int d, Node p) { data = d; prev = p; }
    }
    static class Queue {
        Node front, end;
        void add(int d) {
            Node baru = new Node(d, end);
            if (end == null) {
                front = end = baru;
            } else {
                end.next = baru;
                end = baru;
            }
        }
        int remove() {
            if (front == null) return -1;
            int d = front.data;
            front = front.next;
            if (front == null) end = null;
            else front.prev = null;
            return d;
        }

        int peek() {
            if (front == null) return -1;
            return front.data;
        }

        void tampil() {
            for (Node cur = front; cur != null; cur = cur.next)
                System.out.print(cur.data + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        for (int x : new int[]{25, 57, 48, 37}) q.add(x);
        q.remove();
        q.add(12);
        q.tampil();

        Queue q2 = new Queue();
        for (int x : new int[]{25, 57, 48}) q2.add(x);
        q2.remove();
        q2.tampil();
    }
}