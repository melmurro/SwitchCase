import java.util.Scanner;

public class CaixaEletrônico {
    static void main() {
        Scanner sc = new Scanner(System.in);

        IO.println("oque deseja fazer?\n" +
                "1 - Consultar saldo\n" +
                "2 - Sacar dinheiro\n" +
                "3 - Depositar dinheiro\n" +
                "4 - Sair");

        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
                IO.println("Seu saldo é 0,50 centavos");
                break;
            case 2:
                IO.println("Sacar dinheiro");
                break;
            case 3:
                IO.println("Deposite o valor desejado");
                break;
            case 4:
                IO.println("Sair");
                break;
            default:
                IO.println("Opção invalida");

        }

    }
}


