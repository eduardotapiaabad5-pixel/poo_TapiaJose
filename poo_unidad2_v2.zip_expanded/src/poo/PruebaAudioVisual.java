package poo;
import unila.*;

public class PruebaAudioVisual {
    public static void main(String[] args) {
        System.out.println("Hello from Eclipse!\n");

        Pelicula pelicula = new Pelicula("Avatar", 125, "Acción", "20th Century Studios");
        pelicula.agregarActor(new Actor("Sam Worthington", 47));
        pelicula.agregarActor(new Actor("Zoe Saldaña", 45));

        SerieDeTV serie = new SerieDeTV("The Last of Us", 60, "Drama", 2);
        serie.agregarTemporada(new Temporada(1, 9));
        serie.agregarTemporada(new Temporada(2, 10));

        Documental doc = new Documental("Cosmos", 45, "Ciencia", "Astronomía");
        doc.agregarInvestigador(new Investigador("Neil deGrasse Tyson", "Astrofísica"));
        doc.agregarInvestigador(new Investigador("Carl Sagan", "Cosmología"));

        VideoYouTube video = new VideoYouTube("Aprende Java en 10 min", 10, "Educativo", "JoseDev");
        video.darLike(); video.darLike();
        Cortometraje corto = new Cortometraje("El Puente", 20, "Drama", "Festival de Quito");

        ContenidoAudiovisual[] contenidos = {pelicula, serie, doc, video, corto};
        for (ContenidoAudiovisual c : contenidos) {
            c.mostrarDetalles();
            System.out.println();
        }
    }
}
