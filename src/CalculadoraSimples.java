import java.util.Scanner;

public class CalculadoraSimples {
    static void main() {
        Scanner sc = new Scanner(System.in);
        IO.println("digite o primeiro numero");

        int num1 = sc.nextInt();
        IO.println("digite o segundo numero");
        int num2 = sc.nextInt();
        IO.println("digite a operacao matematica");
        String operacao = sc.next();


        switch (operacao){
            case "+":
                IO.println(num1 + num2);
                break;
            case "-":
                IO.println(num1 - num2);
                break;
            case "*":
                IO.println(num1 * num2);
                break;
            case "/":
                IO.println(num1 / num2);
                break;
            default:
                IO.println("operação invalida");
        }




    }
}
