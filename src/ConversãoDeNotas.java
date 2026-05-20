import java.util.Scanner;

public class ConversãoDeNotas {
    static void main() {
        Scanner sc = new Scanner(System.in);

        IO.println("Como você é como aluno??");
        String classi = sc.next();

        switch (classi){

            case "a":
                IO.println("Excelente");
                break;
            case "b":
                IO.println("Bom");
                break;
            case "c":
                IO.println("Regular");
                break;
            case "d":
                IO.println("Ruim");
                break;
            default:
                IO.println("Digite uma letra correspondente");
        }
    }
}
