import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String operacao = scanner.nextLine();

        // A validacao deve ser exata, respeitando maiusculas e minusculas.
        // Compare a entrada com os tres codigos permitidos.
        boolean operacaoValida = false;
        String[] arrayEntradasValidas = {"DEPOSITO","SAQUE","TRANSFERENCIA"};

        // TODO: atualize a variavel operacaoValida para true se a operacao for DEPOSITO, SAQUE ou TRANSFERENCIA.
        for(String entrada : arrayEntradasValidas){
            if(operacao.equals(entrada)){
                operacaoValida = true;
                break;
            }
        }

        System.out.println(operacaoValida ? "VALID" : "INVALID");

        scanner.close();
    }

}
