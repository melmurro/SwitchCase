import java.util.Scanner;

public class CardapioDaLanchonete {
    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("Digite o codigo");
        int cod = sc.nextInt();

        switch (cod){
            case 1:
                IO.println("X-burguer R$15");
                break;
            case 2:
                IO.println("X-Salada R$18");
                break;
            case 3:
                IO.println("Refrigerante R$7");
                break;
            case 4:
                IO.println("Batata Frita R$12");
                break;
            default:
                IO.println("Produto não encontrado");
        }
    }
}
