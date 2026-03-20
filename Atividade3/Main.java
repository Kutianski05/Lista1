package Atividade3;
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Termometro termometro = new Termometro();
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura atual em Celsius: ");
        double temperaturaCelsius = sc.nextDouble();
        termometro.setTemperaturaAtual(temperaturaCelsius);

        System.out.println("Temperatura atual em Celsius: " + termometro.getTemperaturaAtual());
        System.out.println("Temperatura atual em Fahrenheit: " + termometro.exibirFahrenheit());

        System.out.print("Digite o valor para aumentar a temperatura: ");
        double valorAumento = sc.nextDouble();
        termometro.aumentarTemperatura(valorAumento);
        System.out.println("Temperatura após aumento: " + termometro.getTemperaturaAtual());

        System.out.print("Digite o valor para diminuir a temperatura: ");
        double valorDiminuicao = sc.nextDouble();
        termometro.diminuirTemperatura(valorDiminuicao);
        System.out.println("Temperatura após diminuição: " + termometro.getTemperaturaAtual());

        sc.close();
    }
}
