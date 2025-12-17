
import java.util.Scanner;
class Areaofcircle{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        float r= s.nextFloat();
        float area = 3.14f * r * r;
        System.out.println("Area of circle:"+area);
        s.close();
    }
}