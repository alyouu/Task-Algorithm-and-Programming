# Kumpulan Tugas Struktur Data & Algoritma Menggunakan Java

Repositori ini berisi implementasi struktur data dan algoritma dasar menggunakan bahasa pemrograman **Java**, mencakup materi dari pertemuan **P01** hingga **P13** (Linked List, Stack, Queue, Sorting, Tree, Traversal, dan Searching).

## Daftar File

| Pertemuan | File | Topik / Algoritma | Deskripsi Singkat |
| --- | --- | --- | --- |
| P01 | `P01_LinkedList.java` | Singly Linked List | Operasi `depan`, `belakang`, `sisip`, `hapus`, `cari`, `ambil`, `sisipUrut`, dan `tampil`. |
| P03 | `P03_DoublyLinkedList.java` | Doubly Linked List | Linked list dua arah (`prev`, `next`) dengan operasi `tambah`, `cari`, `sisip`, `hapus`, `maju`, `mundur`, `indexGenap`, dan `genapDanSebelum`. |
| P04 | `P04_CircularLinkedList.java` | Circular Linked List | Linked list melingkar (tail menunjuk kembali ke `head`) dengan operasi `tambah`, `tampil`, dan `putar`. |
| P05 | `P05_Stack.java` | Stack & Cek Kurung | Stack berbasis linked list (`push`, `pop`, `lihat`, `kosong`, `tampil`) serta validasi tanda kurung `cekKurung` berbasis array stack. |
| P07 | `P07_Queue.java` | Queue (Doubly Linked List) | Implementasi antrean dengan pointer `front` dan `end` beserta operasi `add`, `remove`, `peek`, dan `tampil`. |
| P09 | `P09_BubbleSort.java` | Bubble Sort | Pengurutan *ascending* dengan optimasi flag `swapped` untuk berhenti lebih awal jika data sudah terurut. |
| P09 | `P09_InsertionSort.java` | Insertion Sort | Pengurutan *ascending* dengan menyisipkan elemen ke posisi yang sesuai pada bagian array yang sudah terurut. |
| P09 | `P09_SelectionSort.java` | Selection Sort | Pengurutan *ascending* dengan mencari elemen maksimum (`maxIdx`) dan menukarnya ke akhir bagian yang belum terurut. |
| P10 | `P10_MergeSort.java` | Merge Sort | Pengurutan rekursif berbasis *divide and conquer* dengan fungsi penggabungan (`gabung`). |
| P10 | `P10_QuickSort.java` | Quick Sort | Pengurutan rekursif dengan pivot elemen pertama (`data[awal]`). |
| P10 | `P10_ShellSort.java` | Shell Sort | Pengurutan berbasis *gap sequence* `{5, 3, 1}` sebelum pengurutan akhir dengan gap `1`. |
| P11 | `P11_Tree.java` | Binary Tree Dasar | Pembuatan Binary Tree dengan `makeTree` dan penampilan struktur pohon secara rekursif (`tampil`) menggunakan indentasi spasi. |
| P12 | `P12_BinaryTreeSort.java` | Binary Tree Sort (BST) | Memasukkan elemen ke dalam Binary Search Tree lalu menampilkannya secara terurut menggunakan traversal *in-order*. |
| P12 | `P12_TreeTraversal {.java` | Tree Traversal (Parent Pointer) | Traversal *in-order* iteratif pada Binary Tree tanpa rekursi maupun stack menggunakan pointer `parent`. |
| P12 | `P12_TreeTraversalStack.java` | Tree Traversal Iteratif | Traversal *pre-order* dan *in-order* pada Binary Tree tanpa rekursi menggunakan stack berbasis array (`Node[20]`). |
| P12 | `P12_TreeTraversalStack {.java` | Tree Traversal Iteratif (Lengkap) | Versi lengkap `P12_TreeTraversalStack` yang menambahkan traversal *post-order* dengan dua array (`stack` dan `state`). |
| P13 | `P13_BinarySearch.java` | Binary Search | Pencarian biner pada array terurut, serta menghitung jumlah perbandingan (`banding`) dan penugasan (`tugas`). |
| P13 | `P13_IndexSequential.java` | Indexed Sequential Search | Pencarian menggunakan tabel indeks (`kIdx` dan `pIdx`), serta menghitung jumlah perbandingan (`banding`) dan penugasan (`tugas`). |
| P13 | `P13_MoveToFront.java` | Move-to-Front Search | Pencarian linear (*self-organizing list*) yang memindahkan elemen yang ditemukan ke indeks `0`, serta menghitung jumlah perbandingan (`banding`) dan pergeseran (`tugas`). |
| P13 | `P13_SequentialSearch.java` | Sequential Search | Pencarian linear standar dari indeks `0` hingga elemen ditemukan, serta menghitung jumlah perbandingan (`banding`) dan penugasan (`tugas`). |
| P13 | `P13_Transposition.java` | Transposition Search | Pencarian linear (*self-organizing list*) yang menukar elemen yang ditemukan dengan elemen tepat di depannya (`i - 1`), serta menghitung `banding` dan `tugas`. |

> **Catatan Penting Sebelum Kompilasi:**
> - **Nama file dengan karakter ` {`:** Dua file (`P12_TreeTraversal {.java` dan `P12_TreeTraversalStack {.java`) masih memiliki karakter ekstra ` {` sebelum `.java`. Ubah namanya agar sama dengan nama `public class` sebelum menjalankan `javac`.
> - **Duplikasi kelas `P12_TreeTraversalStack`:** `P12_TreeTraversalStack.java` dan `P12_TreeTraversalStack {.java` sama-sama mendeklarasikan `public class P12_TreeTraversalStack`. Simpan hanya salah satunya (disarankan versi yang lebih lengkap dengan `postOrder`).
> - **Syntax error kecil di `P01_LinkedList.java`:** Hapus karakter backtick liar `` ` `` di akhir baris `cur = cur.next;` pada method `tampil()`.
> - **File hasil kompilasi (`.class`):** File seperti `P09_BubbleSort.class`, `P12_TreeTraversalStack.class`, dan `P12_TreeTraversalStack$Node.class` merupakan bytecode hasil `javac`. Sebaiknya jangan di-commit ke Git dan tambahkan `*.class` ke dalam `.gitignore`.

## Struktur Direktori

```text
.
├── P01_LinkedList.java
├── P03_DoublyLinkedList.java
├── P04_CircularLinkedList.java
├── P05_Stack.java
├── P07_Queue.java
├── P09_BubbleSort.java
├── P09_InsertionSort.java
├── P09_SelectionSort.java
├── P10_MergeSort.java
├── P10_QuickSort.java
├── P10_ShellSort.java
├── P11_Tree.java
├── P12_BinaryTreeSort.java
├── P12_TreeTraversal {.java         # Ubah nama menjadi P12_TreeTraversal.java
├── P12_TreeTraversalStack.java      # Duplikat kelas (tanpa postOrder)
├── P12_TreeTraversalStack {.java    # Versi lengkap (dengan postOrder)
├── P13_BinarySearch.java
├── P13_IndexSequential.java
├── P13_MoveToFront.java
├── P13_SequentialSearch.java
├── P13_Transposition.java
├── .gitignore                       # Tambahkan *.class agar bytecode tidak ikut ter-commit
└── README.md
```

## Prasyarat

- **Java Development Kit (JDK)** (disarankan JDK 8 atau lebih baru).
- Terminal / Command Prompt untuk kompilasi dan eksekusi.

## Cara Menjalankan

1. **Clone repositori**

   ```bash
   git clone https://github.com/alyouu/<nama-repositori>.git
   cd <nama-repositori>
   ```

2. **Rapikan nama file yang masih memiliki karakter ekstra (jika belum diperbaiki di repo)**

   ```bash
   mv "P12_TreeTraversal {.java" P12_TreeTraversal.java
   ```

   Untuk `P12_TreeTraversalStack`, pilih salah satu (misalnya simpan versi lengkap dengan `postOrder` dan timpa yang lama):

   ```bash
   mv "P12_TreeTraversalStack {.java" P12_TreeTraversalStack.java
   ```

3. **Kompilasi dan jalankan file tertentu**

   ```bash
   javac P10_QuickSort.java
   java P10_QuickSort
   ```
   Atau kompilasi semua file sekaligus:

   ```bash
   javac *.java
   ```

## Contoh Output
### P01 — Singly Linked List
*(Setelah menghapus karakter `` ` `` di akhir `cur = cur.next;`)*

```text
25 -> 57 -> 99 -> 48 -> 37 -> null
57 -> 48 -> 37 -> null
12 -> 25 -> 37 -> 48 -> 57 -> null
```
### P03 — Doubly Linked List
```text
25 57 48 37
37 48 57 25
25 57 99 48 37
57 48
48 57
25 48 12 86
25 48 57 12 37 86 92
```

### P04 — Circular Linked List

```text
25 -> 57 -> 48 -> 37 -> kembali 25);
25 57 48 37 25 57 48 37 25 57
```

### P05 — Stack & Cek Kurung

```text
48 57 25
25
12 37 48 57 25
true
false
```

### P07 — Queue

```text
57 48 37 12
57 48
```

### P09, P10, dan P12 — Sorting (`{25, 57, 48, 37, 12, 92, 86, 33}`)

Berlaku untuk `P09_BubbleSort`, `P09_InsertionSort`, `P09_SelectionSort`, `P10_MergeSort`, `P10_QuickSort`, `P10_ShellSort`, dan `P12_BinaryTreeSort`:

```text
12 25 33 37 48 57 86 92
```

### P11 — Binary Tree Dasar

```text
A
  B
    D
    E
  C
```

### P12 — Tree Traversal (Parent Pointer)

Struktur pohon: root `A`, anak kiri `B` (dengan anak kiri `D`), dan anak kanan `C`.

```text
D B A C
```

### P12 — Tree Traversal Stack

Struktur pohon yang digunakan: root `A`, anak kiri `B` (dengan anak kiri `D`), dan anak kanan `C`.

- Versi `P12_TreeTraversalStack.java`:

```text
A B D C
D B A C
```

- Versi lengkap `P12_TreeTraversalStack {.java` (dengan tambahan `postOrder`):

```text
A B D C
D B A C
D B C A
```

- Baris 1: **Pre-Order** (`A B D C`)
- Baris 2: **In-Order** (`D B A C`)
- Baris 3: **Post-Order** (`D B C A`)

### P13 — Binary Search

Mencari nilai `512` pada array terurut `{61, 87, 154, 170, 275, 426, 503, 512, 612, 653, 765, 897, 908}`:

```text
Index: 7 | Banding: 3 | Tugas: 7
```

### P13 — Indexed Sequential Search

Mencari nilai `602` pada array `{115, 321, 409, 540, 592, 602, 741, 876}` dengan `kIdx = {321, 592, 876}` dan `pIdx = {1, 4, 7}`:

```text
Index: 5 | Banding: 4 | Tugas: 2
```

### P13 — Move-to-Front Search

Mencari nilai `37` pada array `{25, 57, 48, 37, 12}`:

```text
37 25 57 48 12
Index: 0 | Banding: 4 | Tugas: 4
```

### P13 — Sequential Search

Mencari nilai `37` pada array `{25, 57, 48, 37, 12}`:

```text
Index: 3 | Banding: 4 | Tugas: 0
```

### P13 — Transposition Search

Mencari nilai `37` pada array `{25, 57, 48, 37, 12}`:

```text
25 57 37 48 12
Index: 2 | Banding: 4 | Tugas: 2
```

## Informasi
- **Nama :** Alya Zulfadila (`@alyouu`)
- **Program Studi:** Teknik Informatika, Universitas Mataram
- **Mata Kuliah:**Algoritma dan Pemrograman**
