package Atividade8;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Usuario user = new Usuario("joao", "1234");

        while (!user.isBloqueado()) {
            System.out.print("Digite a senha: ");
            String senha = scanner.nextLine();

            boolean sucesso = user.autenticar(senha);

            if (sucesso) {
                break;
            }
        }

        System.out.println("Programa encerrado.");
        scanner.close();
    }
}