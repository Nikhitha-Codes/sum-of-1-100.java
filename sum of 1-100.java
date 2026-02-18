import java.util.*;
class Number
{
    int num(int n)
    {
        int sum=0;
        for(int i=1; i<=100; i++)
        {
            sum +=i;
            System.out.println("the numbers are:"+sum);
        }
         return 0;
    } 
}
class Main 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        Number s= new Number();
        s.num(n);
    }
}
