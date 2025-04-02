import java.util.Scanner;
public class Exchange 
{
    public static void main(String[] args)
    {
        Scanner scanner  = new Scanner(System.in);
        System.out.print("今日,美元兑换人民币的汇率为:");
        double Exchange_Rate=scanner.nextDouble();
        System.out.print("你要兑换的人民币为:");
        int RMB = scanner.nextInt();
        double finall = RMB / Exchange_Rate;
        System.out.printf("你能兑换%.2f美元\n",finall);
        scanner.close();
    }    
}
