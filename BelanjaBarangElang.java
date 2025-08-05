import java.util.Scanner;

public class BelanjaBarangElang {
    public static void main(String[] args) {
        int rawon = 15000;
        int nasiGoreng = 12000;
        int pecel = 10000;
        int price = 0;

        Scanner input = new Scanner(System.in);

        System.out.print("Mau beli apa? ");
        String item = input.nextLine();

        if (item.equalsIgnoreCase("Rawon")) {
            price = rawon;
        } else if (item.equalsIgnoreCase("Pecel")) {
            price = pecel;
        } else if (item.equalsIgnoreCase("Nasi Goreng")) {
            price = nasiGoreng;
        } else {
            System.out.println("Pilihan tidak tersedia");
            input.close();
            return;
        }
        
        System.out.println("Harga " + item + " adalah: " + price);
        System.out.print("Mau pesan berapa? ");
        int quantity = input.nextInt();

        int total = price * quantity;
        System.out.println("Totalnya adalah: " + total);
        System.out.println("Silahkan bayar dulu");
        int bayaran = input.nextInt();
        int kurang = total - bayaran;
        if (bayaran < total) {
            System.out.println("Maaf, uangnya kurang. " + kurang);
        } else { 

        System.out.println("Baik, saya terima uangnya ada " + bayaran);
        int end = bayaran - total;
        System.out.println("Kembaliannya jadi " + end);
        }
        input.close();
    }

}
