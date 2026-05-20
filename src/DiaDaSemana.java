import java.util.Scanner;

public class DiaDaSemana {
    static void main() {

        Scanner sc = new Scanner(System.in);
        IO.println("digite um numero");
        int numero = sc.nextInt();


        switch (numero) {

            case 1:
                IO.println("Domingo");
                break;
            case 2:
                IO.println("Segunda-Feira");
                break;
            case 3:
                IO.println("Terça-Feira");
                break;
            case 4:
                IO.println("Quarta-Feira");
                break;
            case 5:
                IO.println("quinta-feira");
                break;
            case 6:
                IO.println("sexta-feira");
            case 7:
                IO.println("sabado");

            default:
                IO.println("dia invalido");
        }
    }
}