import java.util.Scanner;

public class EscolhaDeCurso {
    static void main() {
        Scanner sc = new Scanner(System.in);

        IO.println("Opções de curso:\n"  +
                "1-Java\n" +
                "2-Banco de dados\n" +
                "3-Desenvolvimento Web\n" +
                "4-Redes\n");

        IO.println("Escolha um curso para conhecer:");
        int curso = sc.nextInt();

        switch (curso){
            case 1:
                IO.println("Java, você vai aprender programação");
                break;
            case 2:
                IO.println("Banco de Dados, é um banco que tem dados");
                break;
            case 3:
                IO.println("Desenvolvimento Web, você vai desenvolver alguma web");
                break;
            case 4:
                IO.println("Redes e fios");
                break;
            default:
                IO.println("que curso é esse");

        }

    }
}
