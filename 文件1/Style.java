import java.util.Scanner;
public class Style 
{
    public static void main(String[] args)
     {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入数字:");
        int card = scanner.nextInt()%13;
        
        String style =switch (card)
        {
            case 0 ->"黑桃";
            case 1 ->"红桃";
            case 2 ->"方片" ;
            default ->"梅花";
        };
        String rank =switch(card)
        {
            case 0 ->"A";
            case 10 ->"J";
            case 11 ->"Q" ;
            case 12 ->"K";
            default ->""+(card+1);
        };
        System.out.println("这是:"+style+rank);
        scanner.close();
     }
}
