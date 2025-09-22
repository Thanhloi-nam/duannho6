import java.util.Scanner;

public class MenuDoWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;
        
        do {
            System.out.println("Chon 1 de them ten");
            System.out.println("Chon 2 de xoa ten");
            System.out.println("Chon 3 de sua ten");
            System.out.println("------------SELECT-----------------");

            int menu = sc.nextInt();
            sc.nextLine(); // bỏ qua ký tự xuống dòng sau khi nhập số

            switch (menu) {
                case 1:
                    System.out.println("Da them ten thanh cong");
                    break;
                case 2:
                    System.out.println("Da xoa ten thanh cong");
                    break;
                case 3:
                    System.out.println("Da sua ten thanh cong");
                    break;
                default:
                    System.out.println("Lua chon khong hop le!");
            }

            System.out.println("====================================================");
            System.out.print("==> Ban co muon tiep tuc khong? (yes = tiep tuc, nhap bat ky de thoat): ");
            choice = sc.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Chuong trinh da tam dung");
        sc.close();
    }
}
