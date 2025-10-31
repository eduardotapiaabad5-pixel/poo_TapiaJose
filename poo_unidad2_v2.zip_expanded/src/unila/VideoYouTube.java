package unila;

public class VideoYouTube extends ContenidoAudiovisual {
    private String canal;
    private int likes;

    public VideoYouTube(String titulo, int duracion, String genero, String canal) {
        super(titulo, duracion, genero);
        this.canal = canal;
        this.likes = 0;
    }

    public void darLike() { likes++; }

    @Override
    public void mostrarDetalles() {
        System.out.println("▶️ Video YouTube: " + titulo + " | Canal: " + canal +
                " | Likes: " + likes + " | Duración: " + duracion + " min");
    }
}
