package Atividade3;

class Termometro {
    private double temperaturaAtual;

public double getTemperaturaAtual() {
    return temperaturaAtual;
}

public void setTemperaturaAtual(double temperaturaAtual) {
    this.temperaturaAtual = temperaturaAtual;
}

public void aumentarTemperatura(double valor) {
    temperaturaAtual += valor;
}

public void diminuirTemperatura(double valor) {
    temperaturaAtual -= valor;
}

public double exibirFahrenheit(){
    return (temperaturaAtual * 1.8) + 32;
}
}