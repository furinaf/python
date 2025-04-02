import java.util.Scanner ;
public class Loan 
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("月利率为:");
        double Loaning = scanner.nextDouble();  
        System.out.print("你的总金额为:");
        double Sum_Money = scanner.nextDouble();
        System.out.print("贷款年限为:");
        int year =scanner.nextInt();
        double Your_Loan_month = (Sum_Money*Loaning)/(1-(1/Math.pow((1+Loaning),(year*12))));
        System.out.printf("你的月支付金额为:%.3f\n",Your_Loan_month);
        System.out.printf("你的总支付金额为:%.3f\n",Your_Loan_month*year);
        scanner.close();
        
    }    
}
