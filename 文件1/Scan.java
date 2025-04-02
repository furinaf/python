import java.util.Scanner;
public class Scan 
{
    public static void main(String[]args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入一个double型的数:");
        double number = scanner.nextDouble();
        int integer = (int)number;
        double point = number-integer;
        System.out.println("整数部分为:"+integer);
        System.out.printf("小数部分为:%.3f\n",point);
        scanner.close();
    }
}
