package Atividade4;

class Conta {
    private double saldo;
    private double limite;
    
    public double  getSaldo() {
        return saldo;
    }
    public double getLimite() {
        return limite;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public void setLimite(double limite) {
        this.limite = limite;
    }
    public double depositar(double valor){
        saldo += valor;
        return saldo;
    }
    public double sacar(double valor){
        if (valor <= saldo +limite){
            saldo -= valor;
            return saldo;
        } else {
            System.out.println("Saldo insuficiente");
            return saldo;
        }
    }
}
