package Atividade10;

class Bomba {
    private String tipoCombustivel;
    private double valorLitro;
    private double quantidadeCombustivel;

    public Bomba(String tipoCombustivel, double valorLitro, double quantidadeCombustivel) {
        this.tipoCombustivel = tipoCombustivel;
        this.valorLitro = valorLitro;
        this.quantidadeCombustivel = quantidadeCombustivel;
    }

    public void abastecerPorValor(double valor) {

        double litros = valor / valorLitro;

        if (litros <= quantidadeCombustivel) {
            quantidadeCombustivel -= litros;
            System.out.println("Abastecido: " + litros + " litros");
        } else {
            System.out.println("Combustível insuficiente na bomba");
        }
    }

    public void abastecerPorLitro(double litros) {

        if (litros <= quantidadeCombustivel) {
            double total = litros * valorLitro;
            quantidadeCombustivel -= litros;

            System.out.println("Valor a pagar: R$ " + total);
        } else {
            System.out.println("Combustível insuficiente na bomba");
        }
    }

    public double getQuantidadeCombustivel() {
        return quantidadeCombustivel;
    }
}
