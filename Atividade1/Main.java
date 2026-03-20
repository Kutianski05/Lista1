package Atividade1;

class Main {
    public static void main(String[] args) {
        Lampada lampada = new Lampada(100);
       
        System.out.println("Lampada está ligada: " + lampada.isLigada());
        System.out.println("Potência: " + lampada.getPotencia());
        //Ligada
        lampada.ligar();
        System.out.println("Após ligar: ");
        System.out.println("Lampada está ligada: " + lampada.isLigada());
      
    
        //Meia Luz
        lampada.meiaLuz();
        System.out.println("Após meia luz: ");
        System.out.println("Potência após meia luz: " + lampada.getPotencia());
        
        //Desligar
        lampada.desligar();
        System.out.println("Após desligar: ");
        System.out.println("Lampada está ligada: " + lampada.isLigada());
     

    }
}
