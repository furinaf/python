import java.util.Scanner;
public class Root 
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("你将要求解一元二次方程的根");
        System.out.print("请输入a的值:");
        double a = scanner.nextDouble();
        System.out.print("请输入b的值:");
        double b = scanner.nextDouble();
        System.out.print("请输入c的值:");
        double c = scanner.nextDouble();
        double drt =b*b-4*a*c;
        if (drt < 0) 
        {
           System.out.println("方程无实数根");
        }
        else if (drt==0)
        {
            double root= (-b)/(2*a);
            System.out.printf("方程有一个实数根:%.3f\n",root);
        }
        else
        {
            double root1= ((-b)+Math.sqrt(drt))/(2*a);
            double root2= ((-b)-Math.sqrt(drt))/(2*a);
            System.out.printf("方程有2个实数根");
            System.out.printf("x1=%.2f",root1);
            System.out.printf("  x2=%.2f\n",root2);
        }
        scanner.close();
     
    }    
}
