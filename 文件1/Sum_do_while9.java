import java.util.Scanner;
public class Sum_do_while9
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        int total =0 ;//总共的个数
        int sum = 0; //总和
        int flag = 0;//每输出10个数换行
        int m ;//临时符合的数
        for (int i = 1; i <=1000;i++)
        {

            if(i%7==0)
            {
                total++;
                sum +=i;
                m = i;
                System.out.printf("%d ",m);


                flag ++;
                if(flag%10==0)
                {
                    System.out.println();
                }
            }
            else
            {
                int temp=i;
                do
                {
                    if(temp%10==7)//比较最低位数
                   {
                        total ++;
                        sum += i;
                        m = i ;
                        System.out.printf("%d ",m);
                        flag ++;
                        if(flag%10==0)
                        {
                            System.out.println();
                        }
                        break ;
                   }
                   else
                   {
                       temp/=10;//舍去最低位
                   }

                }
                while (temp!=0);

            }

        }
        System.out.println();
        System.out.println("总共有"+total+"个数");
        System.out.println("和为:"+sum);
        scanner.close();
    }
}
//by 3/6
