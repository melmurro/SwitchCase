import java.util.Scanner;

public class NivelDeAcesso {
    static void main() {
        Scanner sc = new Scanner (System.in);

        IO.println("Digite o tipo de código para liberar entrada");

        String cod = sc.next();

        switch (cod){
            case "a":
                IO.println("Acesso total liberado");
                break;
            case "f":
                IO.println("Acesso parcial liberado");
                break;
            case "c":
                IO.println("Acesso minimo liberado");
                break;
            default:
                IO.println("Não tem acesso");
        }

    }
}
