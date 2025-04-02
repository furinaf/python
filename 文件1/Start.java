import java.util.Scanner;
public class Start
{
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入要输出的行数:");
        int m=scanner.nextInt() ;//要输出的行数
        for(int i = 1 ;i<=m; i++)
        {
          for (int j= 1;j<=m-i;j++)
              System.out.print(" ");
          for (int k= 1;k<=2*i-1;k++)
              System.out.print("*");
              System.out.println();
        }
        for(int i = m-1 ;i>=1; i--)
        {
          for (int j= 1;j<=m-i;j++)
              System.out.print(" ");
          for (int k= 1;k<=2*i-1;k++)
              System.out.print("*");
          
              System.out.println();
        }
       System.out.print("");
       scanner.close();

    }
    
}
