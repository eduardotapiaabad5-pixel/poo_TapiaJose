package unila;
import java.util.ArrayList;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {
    private int temporadasTotales;
    private List<Temporada> temporadas;

    public SerieDeTV(String titulo, int duracion, String genero, int temporadasTotales) {
        super(titulo, duracion, genero);
        this.temporadasTotales = temporadasTotales;
        this.temporadas = new ArrayList<>();
    }

    public void agregarTemporada(Temporada temp) {
        temporadas.add(temp);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("📺 Serie: " + titulo + " | Género: " + genero +
                " | Temporadas: " + temporadasTotales + " | Duración aprox: " + duracion + " min/episodio");
        for (Temporada t : temporadas) {
            System.out.println("  - " + t);
        }
    }
}
