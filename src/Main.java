import java.util.Scanner;

public class Main {

    private final static String WELCOME_MESSAGE = "Ola, informe seu nome ";

    public static void main(String[] args) {

        var scanner = new Scanner(System.in); // importação no java.util dos pacotes
        System.out.println(WELCOME_MESSAGE);
        var name = scanner.next();
        System.out.println("Ola, sua idade ");
        var age = scanner.nextInt();

        System.out.println("Seu nome é, " + name + " e sua idade é " + age + " anos");

    }

}
