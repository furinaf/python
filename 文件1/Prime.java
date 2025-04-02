import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入你要判断的数字的数量: ");
        int want = scanner.nextInt();

        // 确保输入的数字是非负数
        want = Math.abs(want);

        boolean bol = false; // 返回值,用于每次判断后,是否是质数的依据
        int total = 0; // 每输出5个质数,换行

        // 输出0和1
        for (int i = 0; i < 2; i++) {
            System.out.printf("%d\t", i);
            total++;
        }

        // 遍历每个数字
        for (int num = 3; num <= want; num++) {
            bol = true; // 假设是质数

            // 优化判断：先判断是否为偶数
            if (num % 2 == 0) {
                bol = false;
            } else {
                // 判断是否为质数
                for (int j = 3; j <= Math.sqrt(num); j += 2) {
                    if (num % j == 0) {
                        bol = false;
                        break;
                    }
                }
            }

            if (bol) {
                System.out.printf("%d\t", num);
                total++;
                if (total % 5 == 0) {
                    System.out.println();
                }
            }
        }

        System.out.println();
        scanner.close();
    }
}