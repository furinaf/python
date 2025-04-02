import java.util.Scanner;
public class Sum 
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入一个数:");
        int number = scanner.nextInt();
        int sum = 0;
        while (number!=0)
        {
            sum +=number%10;
            number/=10;
        }
        System.out.print("这个数的每项数的总和为:"+sum);
        System.out.print("\n");
        scanner.close();
    }
    
}
