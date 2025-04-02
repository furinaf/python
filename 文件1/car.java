public class car
{
    public car (String name ,String country,int age,int price)
    {
        m_name = name ;
        m_country = country;
        m_age = age ;
        m_price = price ;
    }
    public void print()
    {
        System.out.println("品牌是"+m_name);
        System.out.println("国家是"+m_country);
        System.out.println("车龄是"+m_age);
        System.out.println("价格是是"+m_price+"万");
    }

    String m_name ;
    String m_country ;
    int  m_age ;
    int m_price ;

}
