import java.util.Stack;

public class StackDemo07 {
    public static void main(String[] args) {

        // Langkah 2 & 3 - Buat object Book dan push ke Stack
        Book07 book1 = new Book07("1234", "Dasar Pemrograman");
        Book07 book2 = new Book07("7145", "Hafalah Shalat Delisa");
        Book07 book3 = new Book07("3562", "Muhammad Al-Fatih");

        Stack<Book07> books = new Stack<>();
        books.push(book1);
        books.push(book2);
        books.push(book3);

        // Langkah 4 & 5 - peek() dengan pengecekan null
        // (pengecekan perlu dilakukan karena jika stack kosong, peek() melempar exception)
        System.out.println("===== Langkah 4: peek() =====");
        Book07 temp = books.peek();
        if (temp != null) {
            System.out.println(temp.toString());
        }

        // pop() - mengambil dan menghapus elemen teratas
        System.out.println("\n===== Langkah 4: pop() =====");
        Book07 temp2 = books.pop();
        if (temp2 != null) {
            System.out.println(temp2.toString());
        }

        // Langkah 6 - Looping cetak stack
        System.out.println("\n===== Langkah 6: Looping stack =====");
        for (Book07 book : books) {
            System.out.println(book.toString());
        }

        // Langkah 7 - Print langsung
        System.out.println("\n===== Langkah 7: Print langsung =====");
        System.out.println(books);

        // Langkah 8 - search() pada stack
        // search() mengembalikan posisi dari atas stack (1-based), -1 jika tidak ditemukan
        System.out.println("\n===== Langkah 8: search() =====");
        int posisi = books.search(book1);
        System.out.println("Posisi book1 dari atas stack: " + posisi);

        int posisiTidakAda = books.search(book3); // sudah di-pop
        System.out.println("Posisi book3 (sudah di-pop): " + posisiTidakAda);
    }
}
