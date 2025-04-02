import java.util.Scanner;
public class BMI
{
    public static void main(final String[] args)
    {
        Scanner scanner =new Scanner(System.in);
        System.out.print("请输入你的体重:(千克)");
        double heavy = scanner.nextDouble();
        System.out.print("请输入你的身高:(厘米)");
        double high = scanner.nextDouble();
        double BMI = heavy / ((high * high)/10000);
        System.out.printf("你的BMI指数为:%.2f\n",BMI);
        scanner.close();
        if(BMI>=18.5&&BMI<24.0)
        {
            System.out.println("你的体重正常");
        }
        else if (BMI<18.5)
        {
            System.out.println("你的体重过低");
        }
        else if(BMI>=24.0&&BMI<28.0)
        {
            System.out.println("你超重了");
        }
        else
        {
            System.out.println("你是肥胖的");
        }

    }
}