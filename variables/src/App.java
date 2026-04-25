import java.util.Scanner ;
public class App {
    public static void main(String[] args)  {
        double height = 0;
        double width = 0;
        double area = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the height of the quadrilateral: ");
        height = scanner.nextDouble();

        System.out.print("Enter the width of the quadrilateral: ");
        width = scanner.nextDouble();

        area = height * width ;
        System.out.println("the area of the quad is: " + area + "cm^2" );



        scanner.close();
    }
}
