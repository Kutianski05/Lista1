package Atividade4;
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Conta conta = new Conta();
       
        System.out.println("Digite o saldo inicial da conta: ");
       double saldoInicial = sc.nextDouble();
       conta.depositar(saldoInicial);
         
       System.out.println("Digite o limite da conta: ");
        double limite = sc.nextDouble();
        conta.setLimite(limite);

        //Deposito
        System.out.println("Digite o valor a ser depositado: ");
        double valorDeposito = sc.nextDouble();
        conta.depositar(valorDeposito);

        //Saque
        System.out.println("Digite o valor a ser sacado: ");
        double valorSaque = sc.nextDouble();
        conta.sacar(valorSaque);

        //Cheque especial
        if(conta.getSaldo() < 0){
            System.out.println("A conta está utilizando o cheque especial!! ");
        } else {
            System.out.println("A conta não está utilizando o cheque especial!! ");
        }

        //Saldo final
        System.out.println("O saldo final da conta é: " + conta.getSaldo());
        sc.close();
    }
}
