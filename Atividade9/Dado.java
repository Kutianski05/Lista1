package Atividade9;
import java.util.Random;
class Dado {
    private Random random = new Random();

    public int rolar(){
        return random.nextInt(6) + 1;
    }
}
