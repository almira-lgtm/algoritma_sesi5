import java.util.ArrayList;
import java.util.Scanner;

class StrukItem {
    private String item;
    private int price;
    private int qty;
    private int subtotal;
    
    public StrukItem(String item, int price, int qty) {
        this.item = item;
        this.price = price;
        this.qty = qty;
        this.subtotal = price * qty;
    }
    
    public String getItem() { return item; }
    public int getPrice() { return price; }
    public int getQty() { return qty; }
    public int getSubtotal() { return subtotal; }
}

public class StrukBelanjaDinamis {
    
    public static void main(String[] args) {
        ArrayList<StrukItem> items = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        char tambahLagi;
        int noUrut = 1;
        System.out.println("====== Aplikasi Input Struk Belanja ======");
        
        do {
            System.out.println("\n--- Input Item ke-" + noUrut + " ---");
            
            System.out.print("Nama Item: ");
            String item = scanner.nextLine();
        
            int price = 0;
            boolean validPrice = false;
            while (!validPrice) {
                System.out.print("Harga (Price): ");
                try {
                    price = Integer.parseInt(scanner.nextLine());
                    validPrice = true;
                } catch (NumberFormatException e) {
                    System.out.println("Input harga harus berupa angka! Silakan coba lagi.");
                }
            }
            
            int qty = 0;
            boolean validQty = false;
            while (!validQty) {
                System.out.print("Kuantitas (Qty): ");
                try {
                    qty = Integer.parseInt(scanner.nextLine());
                    validQty = true;
                } catch (NumberFormatException e) {
                    System.out.println("Input kuantitas harus berupa angka! Silakan coba lagi.");
                }
            }
            
            items.add(new StrukItem(item, price, qty));
            noUrut++;

            System.out.print("Tambah item lain? (y/n): ");
            String input = scanner.nextLine();
            if (input.isEmpty()) {
                tambahLagi = 'n'; 
            } else {
                tambahLagi = input.toLowerCase().charAt(0);
            }
            
        } while (tambahLagi == 'y');
        
        
        if (items.isEmpty()) {
            System.out.println("\nTidak ada item yang dimasukkan.");
        } else {
            
            cetakStruk(items);
        }

        
        scanner.close();
    }
    
    public static void cetakStruk(ArrayList<StrukItem> items) {
        int grandTotal = 0;

        System.out.println("\n==========================================");
        System.out.println("             STRUK BELANJA                ");
        System.out.println("==========================================");
        System.out.println("No | Item          | Price  | Qty | Subtotal");
        System.out.println("---|---------------|--------|-----|----------");
        
        int no = 1;
        for (StrukItem item : items) {
            System.out.printf("%-2d | %-13s | %-6d | %-3d | %d%n",
                              no++, 
                              item.getItem(),
                              item.getPrice(),
                              item.getQty(),
                              item.getSubtotal());
            
            grandTotal += item.getSubtotal();
        }
        
        System.out.println("---|---------------|--------|-----|----------");
        System.out.printf("Total: %33d%n", grandTotal);
        System.out.println("==========================================");
    }
}