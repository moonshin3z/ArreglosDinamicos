import java.util.ArrayList;
import java.util.List;

public class Entrenador {
    private String id;
    private String nombre;
    private String especialidad;
    private List<Miembro> alumnos;

    public Entrenador(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.alumnos = new ArrayList<>();
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public List<Miembro> getAlumnos() { return alumnos; }

    public boolean agregarAlumno(Miembro m) {
        if (m == null) return false;
        for (Miembro x : alumnos) if (x.getId().equals(m.getId())) return false;
        alumnos.add(m);
        return true;
    }

    public boolean quitarAlumno(String idMiembro) {
        if (idMiembro == null) return false;
        for (int i = 0; i < alumnos.size(); i++) {
            if (alumnos.get(i).getId().equals(idMiembro)) {
                alumnos.remove(i);
                return true;
            }
        }
        return false;
    }

    public int contarAlumnos() { return alumnos.size(); }
}
