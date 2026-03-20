package Atividade2;

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Contato contato = new Contato();
        
        System.out.print("Digite o nome do contato: ");
        String nome = sc.nextLine();
        contato.setNome(nome);
        
        System.out.print("Digite o telefone do contato: ");
        String telefone = sc.nextLine();
        contato.setTelefone(telefone);
        
        System.out.println("Nome: " + contato.getNome());
        System.out.println("Telefone: " + contato.getTelefone());

        sc.close();
    }
}

