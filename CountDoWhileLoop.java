import java.util.Scanner;

public class CountDoWhileLoop {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Vui long nhap vi tri start: ");
        int batdau = sc.nextInt();

        System.out.print("Vui long nhap vi tri end: ");
        int ketthuc = sc.nextInt();

        System.out.println("Day lien tiep khi nguoi dung nhap vao la:");

        int i = batdau;
        do {
            System.out.print(i + " ");
            i++;
        } while (i <= ketthuc);

        sc.close();
    }
}
