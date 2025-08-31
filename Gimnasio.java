import java.util.ArrayList;
import java.util.List;

public class Gimnasio {
    private List<Miembro> miembros;
    private List<Entrenador> entrenadores;
    private List<Rutina> rutinas;

    public Gimnasio() {
        this.miembros = new ArrayList<>();
        this.entrenadores = new ArrayList<>();
        this.rutinas = new ArrayList<>();
    }

    public List<Miembro> getMiembros() { return miembros; }
    public List<Entrenador> getEntrenadores() { return entrenadores; }
    public List<Rutina> getRutinas() { return rutinas; }

    public boolean agregarMiembro(Miembro m) {
        if (m == null) return false;
        for (Miembro x : miembros) if (x.getId().equals(m.getId())) return false;
        miembros.add(m);
        return true;
    }

    public boolean agregarEntrenador(Entrenador e) {
        if (e == null) return false;
        for (Entrenador x : entrenadores) if (x.getId().equals(e.getId())) return false;
        entrenadores.add(e);
        return true;
    }

    public boolean agregarRutina(Rutina r) {
        if (r == null) return false;
        for (Rutina x : rutinas) if (x.getId().equals(r.getId())) return false;
        rutinas.add(r);
        return true;
    }

    public Miembro buscarMiembroPorId(String id) {
        if (id == null) return null;
        for (Miembro m : miembros) if (m.getId().equals(id)) return m;
        return null;
    }

    public Entrenador buscarEntrenadorPorId(String id) {
        if (id == null) return null;
        for (Entrenador e : entrenadores) if (e.getId().equals(id)) return e;
        return null;
    }

    public Rutina buscarRutinaPorId(String id) {
        if (id == null) return null;
        for (Rutina r : rutinas) if (r.getId().equals(id)) return r;
        return null;
    }

    public boolean asignarEntrenadorAMiembro(String idEntrenador, String idMiembro) {
        Entrenador e = buscarEntrenadorPorId(idEntrenador);
        Miembro m = buscarMiembroPorId(idMiembro);
        if (e == null || m == null) return false;

        Entrenador anterior = m.getEntrenador();
        if (anterior != null) anterior.quitarAlumno(m.getId());

        m.setEntrenador(e);
        e.agregarAlumno(m);
        return true;
    }

    public boolean asignarRutinaAMiembro(String idRutina, String idMiembro) {
        Rutina r = buscarRutinaPorId(idRutina);
        Miembro m = buscarMiembroPorId(idMiembro);
        if (r == null || m == null) return false;
        return m.agregarRutina(r);
    }

    public int contarRutinasActivas() {
        int c = 0;
        for (Rutina r : rutinas) if (r.estaActiva()) c++;
        return c;
    }

    public Rutina rutinaMasPopular() {
        Rutina mejor = null;
        int mejorConteo = -1;
        for (Rutina r : rutinas) {
            int c = 0;
            for (Miembro m : miembros) {
                for (Rutina mr : m.getRutinas()) {
                    if (mr.getId().equals(r.getId())) { c++; break; }
                }
            }
            if (c > mejorConteo) { mejorConteo = c; mejor = r; }
        }
        return mejor;
    }

    public Entrenador entrenadorConMasAlumnos() {
        Entrenador mejor = null;
        int mejorConteo = -1;
        for (Entrenador e : entrenadores) {
            int c = e.contarAlumnos();
            if (c > mejorConteo) { mejorConteo = c; mejor = e; }
        }
        return mejor;
    }
}
