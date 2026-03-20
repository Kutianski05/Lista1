package Atividade6;

class Main {
    public static void main(String[] args) {
        Musica musica1 = new Musica("Bohemian Rhapsody", "Queen", 354);
      
        System.out.println("Título: " + musica1.getTitulo());
        System.out.println("Artista: " + musica1.getArtista());
        System.out.println("Duração: " + musica1.getDuracaoFormatada());
       
}
}