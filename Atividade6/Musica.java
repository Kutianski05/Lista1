package Atividade6;

 class Musica {
    private String titulo;
    private String artista;
    private int duracao; // duração em segundos

    public Musica(String titulo, String artista, int duracao){
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
    }

    public String getDuracaoFormatada(){
        int minutos = duracao / 60;
        int segundos = duracao % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }

    public String getTitulo(){
        return titulo;
    }

    public String getArtista(){
        return artista;
    }
}
