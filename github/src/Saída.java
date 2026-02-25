import java.util.Scanner;

public class Saída {
    static void main() {
        Scanner sc = new Scanner(System.in);

        IO.println("num1");
        int num1 = sc.nextInt();

        IO.println("num2");
        int num2 = sc.nextInt();

        IO.println("num3");
        int num3 = sc.nextInt();

        IO.println("num4");
        int num4 = sc.nextInt();

        IO.println("A soma é");
        IO.println(num1 + num2 + num3 + num4);




    }
}
