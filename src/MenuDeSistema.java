import java.util.Scanner;

public class MenuDeSistema {
    static void main() {
        Scanner sc = new Scanner(System.in);

        IO.println("oque deseja fazer?\n" +
                "1 - Cadastrar usuário\n" +
                "2 - Listar usuários\n" +
               " 3 - Atualizar usuário\n"+
               " 4 - Excluir usuário\n"+
               " 5 - Encerrar sistema");

        int acao = sc.nextInt();

        switch (acao){
            case 1:
                IO.println("Cadastro de usuario");
                break;
            case 2:
                IO.println("Listar usuarios");
                break;
            case 3:
                IO.println("Atualizar usuario");
                break;
            case 4:
                IO.println("Excluir usuario");
                break;
            case 5:
                IO.println("encerrado");
                break;
            default:
                IO.println("Ação não encontrada");
        }
    }
}
