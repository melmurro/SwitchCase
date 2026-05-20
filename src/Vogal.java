import java.util.Scanner;

public class Vogal {
    static void main() {
        Scanner sc = new Scanner(System.in);

        IO.println("Digite uma letra");
        String vogal = sc.next();

        switch (vogal){
            case "a":
                IO.println("é uma vogal");
                break;
            case "e":
                IO.println("é uma vogal");
                break;
            case "i":
                IO.println("é uma vogal");
                break;
            case "o":
                IO.println("é uma vogal");
                break;
            case "u":
                IO.println("é uma vogal");
                break;
            default:
                IO.println("Não é uma vogal");
        }
    }
}
