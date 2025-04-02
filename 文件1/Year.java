import java.util.Scanner;

public class Year {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入一个年份:");
        boolean a = true;
        int year = scanner.nextInt();
        while (a) {

            if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)//判断是否是闰年
            {
                System.out.println("这是一个闰年.");
            } else {
                System.out.println("这是一个平年.");
            }
            System.out.println("是否退出?\nyes or no");
            String arr = scanner.next();
            if (arr.equals("yes")) {
                a = false;
            } else {
                System.out.print("请输入一个年份:");
                year = scanner.nextInt();
            }
        }
        scanner.close();
    }
}
