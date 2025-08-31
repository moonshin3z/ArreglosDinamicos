import java.util.ArrayList;
import java.util.List;

public class Rutina {
    private String id;
    private String nombre;
    private List<String> ejercicios;
    private boolean activa;

    public Rutina(String id, String nombre, boolean activa) {
        this.id = id;
        this.nombre = nombre;
        this.activa = activa;
        this.ejercicios = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public boolean estaActiva() { return activa; }
    public List<String> getEjercicios() { return ejercicios; }

    public void setActiva(boolean v) { this.activa = v; }

    public boolean agregarEjercicio(String e) {
        if (e == null || e.trim().isEmpty()) return false;
        for (String x : ejercicios) if (x.equalsIgnoreCase(e)) return false;
        ejercicios.add(e);
        return true;
    }

    public boolean quitarEjercicio(String e) {
        if (e == null) return false;
        for (int i = 0; i < ejercicios.size(); i++) {
            if (ejercicios.get(i).equalsIgnoreCase(e)) {
                ejercicios.remove(i);
                return true;
            }
        }
        return false;
    }
}
