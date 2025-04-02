import java.util.Scanner;
public class Temperature
{
    public static void main(String[]args)
    {
        
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入华氏温度:");
        double num = scanner.nextDouble();
        double after = (5.0/9)*(num-32);
        System.out.printf("它的摄氏温度为:%.2f\n",after);
        scanner.close();
    }

}
//最后创建日期为2025年3月1日晚