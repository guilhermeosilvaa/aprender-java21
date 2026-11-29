import java.util.Scanner;

public class Main {

    private final static String WELCOME_MESSAGE = "Ola, informe seu nome ";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println(WELCOME_MESSAGE);
        String name = scanner.next();
        System.out.println("Ola, sua idade ");
        int age = scanner.nextInt();

        System.out.println("Seu nome é, " + name + " e sua idade é " + age + " anos");

    }

}
