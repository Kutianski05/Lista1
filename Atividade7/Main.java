package Atividade7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Elevador elevador = new Elevador();

        System.out.print("Digite o peso máximo do elevador: ");
        double max = sc.nextDouble();
        elevador.setPesoMaximo(max);

        // Entrada
        System.out.print("Digite o peso para entrar: ");
        double pesoEntrar = sc.nextDouble();
        elevador.entrar(pesoEntrar);

        // Saída
        System.out.print("Digite o peso para sair: ");
        double pesoSair = sc.nextDouble();
        elevador.sair(pesoSair);

        // Tentar subir
        elevador.subir();

        sc.close();
    }
}