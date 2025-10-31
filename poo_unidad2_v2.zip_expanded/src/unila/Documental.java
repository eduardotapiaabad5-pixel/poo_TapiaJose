package unila;
import java.util.ArrayList;
import java.util.List;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private List<Investigador> investigadores;

    public Documental(String titulo, int duracion, String genero, String tema) {
        super(titulo, duracion, genero);
        this.tema = tema;
        this.investigadores = new ArrayList<>();
    }

    public void agregarInvestigador(Investigador inv) {
        investigadores.add(inv);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("🎥 Documental: " + titulo + " | Tema: " + tema +
                " | Género: " + genero + " | Duración: " + duracion + " min");
        for (Investigador i : investigadores) {
            System.out.println("   - Investigador: " + i.getNombre());
        }
    }
}
