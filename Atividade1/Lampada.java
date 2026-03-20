package Atividade1;
class Lampada {
    private boolean ligada;
    private int potencia;

    public Lampada(int potencia) {
        this.potencia = potencia;
        this.ligada = false;
    }

    public void ligar() {
        this.ligada = true;
    }

    public void desligar() {
        this.ligada = false;
    }
    public void meiaLuz(){
        if(this.ligada){
            this.potencia = this.potencia / 2;
        }
    }

    public boolean isLigada() {
        return ligada;
    }

    public int getPotencia() {
        return potencia;
    }
}