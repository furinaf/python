import java.util.Scanner;
public class Cylinder 
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入圆柱的半径:");
        double ridus = scanner.nextDouble();
        System.out.print("请输入圆柱的高:");
        double height = scanner.nextDouble();
        double v = Math.PI*ridus*ridus*height;
        System.out.print("圆柱的体积为:");
        System.out.printf("%.3f\n",v);
        scanner.close();
    }
}
