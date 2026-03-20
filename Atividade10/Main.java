package Atividade10;

class Main {
     public static void main(String[] args) {

        Bomba bomba = new Bomba("Gasolina", 5.0, 100);

        bomba.abastecerPorValor(50);  
        bomba.abastecerPorLitro(10); 

        System.out.println("Restante na bomba: " + bomba.getQuantidadeCombustivel());
    }
}
