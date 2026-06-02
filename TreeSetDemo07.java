import java.util.ArrayList;
import java.util.Collections;
import java.util.TreeSet;

public class TreeSetDemo07 {
    public static void main(String[] args) {

        // Langkah 2 & 3 - TreeSet of String
        System.out.println("=== Langkah 2 & 3: TreeSet fruits ===");
        TreeSet<String> fruits = new TreeSet<>();

        fruits.add("Mangga");
        fruits.add("Apel");
        fruits.add("Jeruk");
        fruits.add("Jambu");

        for (String temp : fruits) {
            System.out.println(temp);
        }

        // Langkah 4 - Urutan berbeda karena TreeSet otomatis mengurutkan secara alfabetis (ascending)
        // Langkah 5 & 6 - first(), last(), remove(), pollFirst(), pollLast()
        System.out.println("\n=== Langkah 5: first() dan last() ===");
        System.out.println("First: " + fruits.first());
        System.out.println("Last: " + fruits.last());

        fruits.remove("Jeruk");
        System.out.println("Setelah remove " + fruits);

        fruits.pollFirst();
        System.out.println("Setelah poll first " + fruits);

        fruits.pollLast();
        System.out.println("Setelah poll last " + fruits);

        // Langkah 13.6 - Sorting //
        // Sorting primitive / String
        System.out.println("\n=== 13.6: Sorting String ===");
        ArrayList<String> daftarSiswa = new ArrayList<>();
        daftarSiswa.add("Zainab");
        daftarSiswa.add("Andi");
        daftarSiswa.add("Rara");
        Collections.sort(daftarSiswa);
        System.out.println(daftarSiswa);

        // Sorting collection of objects berdasarkan atribut name
        System.out.println("\n=== 13.6: Sorting Customer07 by name ===");
        ArrayList<Customer07> customers = new ArrayList<>();
        customers.add(new Customer07(1, "Zakia"));
        customers.add(new Customer07(5, "Budi"));
        customers.add(new Customer07(4, "Cica"));
        customers.add(new Customer07(100, "Andi"));

        System.out.println("Sebelum sort: " + customers);
        customers.sort((c1, c2) -> c1.name.compareTo(c2.name));
        System.out.println("Setelah sort by name: " + customers);
    }
}

