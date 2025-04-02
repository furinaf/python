import java.util.Scanner;
public class ReverseInput 
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入一个数字:");
        int number = scanner.nextInt();   //输入数字
        int length=0;
        int another = number ;
        while (another!=0)
        {
            another /=10;
            length++;
        }
        System.out.print("它的倒序为:");
        for (int i =0 ;i<length;i++)
        {
            System.out.print(number%10);
            number /=10;
        }
        System.out.print("\n");
        scanner.close();

    }
}
