import java.util.Arrays;
import java.util.Scanner;

public class ArrayCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Nhập kích thước mảng
        System.out.print("Vui long nhap size mang: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        // Nhập giá trị cho từng phần tử
        for (int i = 0; i < size; i++) {
            System.out.print("Mang arr[" + i + "]: ");
            arr[i] = sc.nextInt();
        }

        // In ra mảng vừa nhập
        System.out.println("Day lien tiep mang la " + Arrays.toString(arr));

        // Tính tổng các phần tử
        int sum = 0;
        for (int value : arr) {
            sum += value;
        }

        // In kết quả tổng
        System.out.println("Cac value trong mang co tong la : " + sum);

        sc.close();
    }
}
