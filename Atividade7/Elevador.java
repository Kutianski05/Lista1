package Atividade7;

public class Elevador {

    private int andarAtual;
    private double pesoAtual;
    private double pesoMaximo;

    public void setPesoMaximo(double pesoMaximo) {
        this.pesoMaximo = pesoMaximo;
    }

    public double getPesoAtual() {
        return pesoAtual;
    }

    public void entrar(double pesoPessoa) {
        pesoAtual += pesoPessoa;
        System.out.println("Entrou: " + pesoPessoa + "kg");

        if (pesoAtual > pesoMaximo) {
            System.out.println("Sobrecarga!");
        }

        System.out.println("Peso atual: " + pesoAtual);
    }

    public void sair(double pesoPessoa) {
        if (pesoPessoa <= pesoAtual) {
            pesoAtual -= pesoPessoa;
            System.out.println("Saiu: " + pesoPessoa + "kg");
        } else {
            System.out.println("Erro! Peso maior que o atual.");
        }

        if (pesoAtual > pesoMaximo) {
            System.out.println("Sobrecarga!");
        }

        System.out.println("Peso atual: " + pesoAtual);
    }

    public void subir() {
        if (pesoAtual > pesoMaximo) {
            System.out.println("Não pode subir! Elevador em sobrecarga.");
        } else {
            andarAtual++;
            System.out.println("Subiu para o andar: " + andarAtual);
        }
    }
}