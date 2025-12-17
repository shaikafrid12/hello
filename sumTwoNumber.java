import java.util.*;
class sumTwoNumber{
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int a,b;
        a=s.nextInt();
        b=s.nextInt();
        int c=a+b;
        int d=a*b;
        System.out.println("Sum is :"+c);
        System.out.println("Product is :"+d);
        s.close();
    }
}