public class exemploSwitch {
    static void main() {

        int dia = 3;

        switch (dia){

            case 1:
                IO.println("Hoje é domingo");
                break; // usado para parar o código
            case 2:
                IO.println("Hoje é segunda");
                break;
            case 3:
                IO.println("Hoje é terça");
                break;
            default:
                IO.println("Digite um dia existente ");
        }
    }
}
