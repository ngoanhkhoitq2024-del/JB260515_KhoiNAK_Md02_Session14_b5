import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<BankAccount> list = new ArrayList<>();

        list.add(new BankAccount("A001", 1000000));
        list.add(new BankAccount("A002", 500000));
        list.add(new BankAccount("A003", 800000));

        // Gửi tiền
        try {
            System.out.print("Nhập số tiền gửi vào A001: ");
            double money = Double.parseDouble(sc.nextLine());
            list.get(0).deposit(money);
            System.out.println("Gửi tiền thành công");
            System.out.println(list.get(0));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Rút tiền
        try {
            System.out.print("\nNhập số tiền rút từ A002: ");
            double money = Double.parseDouble(sc.nextLine());
            list.get(1).withdraw(money);
            System.out.println("Rút tiền thành công.");
            System.out.println(list.get(1));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Chuyển tiền
        try {
            System.out.print("\nNhập số tiền chuyển từ A001 sang A003: ");
            double money = Double.parseDouble(sc.nextLine());
            list.get(0).transfer(list.get(2), money);
            System.out.println("Chuyển tiền thành công.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nDanh sách các tài khoản");
        for (BankAccount account : list) {
            System.out.println(account);
        }
    }
}