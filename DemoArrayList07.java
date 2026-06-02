import java.util.ArrayList;

public class DemoArrayList07 {
    public static void main(String[] args) {

        // Langkah 2 - Instansiasi ArrayList dengan initial capacity 2
        ArrayList<Customer07> customers = new ArrayList<>(2);

        Customer07 customer1 = new Customer07(1, "Zakia");
        Customer07 customer2 = new Customer07(5, "Budi");

        customers.add(customer1);
        customers.add(customer2);

        // Langkah 3 - Cetak dengan foreach
        System.out.println("=== Langkah 3: Foreach ===");
        for (Customer07 cust : customers) {
            System.out.println(cust.toString());
        }

        // Langkah 4 & 5 - Tambah object melebihi kapasitas awal (ditambahkan di AKHIR)
        System.out.println("\n=== Langkah 4 & 5: Tambah melewati kapasitas ===");
        customers.add(new Customer07(4, "Cica"));
        for (Customer07 cust : customers) {
            System.out.println(cust.toString());
        }

        // Langkah 6 & 7 - Tambah pada index tertentu, index dimulai dari 0
        System.out.println("\n=== Langkah 6 & 7: Tambah pada index 2 ===");
        customers.add(2, new Customer07(100, "Rosa"));
        for (Customer07 cust : customers) {
            System.out.println(cust.toString());
        }

        // Langkah 8 - indexOf()
        System.out.println("\n=== Langkah 8: indexOf(customer2) ===");
        System.out.println(customers.indexOf(customer2));
        for (Customer07 cust : customers) {
            System.out.println(cust.toString());
        }

        // Langkah 9 - get()
        System.out.println("\n=== Langkah 9: get(1) ===");
        Customer07 customer = customers.get(1);
        System.out.println(customer.name);
        customer.name = "Budi Utomo";
        for (Customer07 cust : customers) {
            System.out.println(cust.toString());
        }

        // Langkah 10 - ArrayList tanpa menentukan size di awal (bisa!)
        System.out.println("\n=== Langkah 10: ArrayList tanpa size ===");
        ArrayList<Customer07> customers2 = new ArrayList<>();
        customers2.add(new Customer07(10, "Andi"));
        customers2.add(new Customer07(11, "Sari"));
        System.out.println(customers2);

        // Langkah 11 - addAll()
        System.out.println("\n=== Langkah 11: addAll() ===");
        ArrayList<Customer07> newCustomers = new ArrayList<>();
        newCustomers.add(new Customer07(201, "Della"));
        newCustomers.add(new Customer07(202, "Victor"));
        newCustomers.add(new Customer07(203, "Sarah"));

        customers.addAll(newCustomers);
        for (Customer07 cust : customers) {
            System.out.println(cust.toString());
        }

        // Langkah 12 - Print langsung (memanfaatkan toString())
        System.out.println("\n=== Langkah 12: Print langsung ===");
        System.out.println(customers);
    }
}

