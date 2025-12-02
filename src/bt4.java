import java.util.Scanner;

public class bt4 {
    public static void main(String[] args) {
        System.out.print("Nhap chieu dai: ");
        Scanner sc = new Scanner(System.in);
        double chieuDai = sc.nextDouble();
        System.out.print("Nhap chieu rong: ");
        double chieuRong = sc.nextDouble();
        double s = chieuDai * chieuRong;
        double v = (chieuDai + chieuRong) * 2;
        System.out.println("Diện tích: " + s);
        System.out.println("Chu vi: " + v);
    }
}
