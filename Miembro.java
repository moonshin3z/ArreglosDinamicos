import java.util.ArrayList;
import java.util.List;

public class Miembro {
    private String id;
    private String nombre;
    private String tipoMembresia;
    private Entrenador entrenador;
    private List<Rutina> rutinas;

    public Miembro(String id, String nombre, String tipoMembresia) {
        this.id = id;
        this.nombre = nombre;
        this.tipoMembresia = tipoMembresia;
        this.rutinas = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipoMembresia() { return tipoMembresia; }
    public Entrenador getEntrenador() { return entrenador; }
    public List<Rutina> getRutinas() { return rutinas; }

    public void setEntrenador(Entrenador e) { this.entrenador = e; }

    public boolean agregarRutina(Rutina r) {
        if (r == null) return false;
        for (Rutina x : rutinas) if (x.getId().equals(r.getId())) return false;
        rutinas.add(r);
        return true;
    }

    public boolean quitarRutina(String idRutina) {
        if (idRutina == null) return false;
        for (int i = 0; i < rutinas.size(); i++) {
            if (rutinas.get(i).getId().equals(idRutina)) {
                rutinas.remove(i);
                return true;
            }
        }
        return false;
    }

    public int contarRutinas() { return rutinas.size(); }
}
