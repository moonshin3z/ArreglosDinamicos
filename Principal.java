import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Gimnasio gym = new Gimnasio();
        Scanner sc = new Scanner(System.in);
        int op;

        do {
            System.out.println("\n=== GIMNASIO ===");
            System.out.println("1) Agregar miembro");
            System.out.println("2) Agregar entrenador");
            System.out.println("3) Agregar rutina");
            System.out.println("4) Asignar entrenador a miembro");
            System.out.println("5) Asignar rutina a miembro");
            System.out.println("6) Mostrar # de rutinas activas");
            System.out.println("7) Mostrar rutina más popular");
            System.out.println("8) Mostrar entrenador con más alumnos");
            System.out.println("0) Salir");
            System.out.print("Opción: ");
            op = leerEntero(sc);

            if (op == 1) {
                System.out.print("ID miembro: ");
                String id = sc.nextLine().trim();
                System.out.print("Nombre: ");
                String nombre = sc.nextLine().trim();
                System.out.print("Tipo de membresía: ");
                String tm = sc.nextLine().trim();
                System.out.println(gym.agregarMiembro(new Miembro(id, nombre, tm)) ? "Miembro agregado." : "ID repetido.");
            } else if (op == 2) {
                System.out.print("ID entrenador: ");
                String id = sc.nextLine().trim();
                System.out.print("Nombre: ");
                String nombre = sc.nextLine().trim();
                System.out.print("Especialidad: ");
                String esp = sc.nextLine().trim();
                System.out.println(gym.agregarEntrenador(new Entrenador(id, nombre, esp)) ? "Entrenador agregado." : "ID repetido.");
            } else if (op == 3) {
                System.out.print("ID rutina: ");
                String id = sc.nextLine().trim();
                System.out.print("Nombre: ");
                String nombre = sc.nextLine().trim();
                System.out.print("¿Activa? (true/false): ");
                boolean activa = Boolean.parseBoolean(sc.nextLine().trim());
                Rutina r = new Rutina(id, nombre, activa);
                System.out.print("¿Cuántos ejercicios agregará? ");
                int n = leerEntero(sc);
                for (int i = 0; i < n; i++) {
                    System.out.print("Ejercicio " + (i+1) + ": ");
                    String e = sc.nextLine().trim();
                    r.agregarEjercicio(e);
                }
                System.out.println(gym.agregarRutina(r) ? "Rutina agregada." : "ID repetido.");
            } else if (op == 4) {
                System.out.print("ID entrenador: ");
                String idE = sc.nextLine().trim();
                System.out.print("ID miembro: ");
                String idM = sc.nextLine().trim();
                System.out.println(gym.asignarEntrenadorAMiembro(idE, idM) ? "Entrenador asignado." : "No se pudo asignar.");
            } else if (op == 5) {
                System.out.print("ID rutina: ");
                String idR = sc.nextLine().trim();
                System.out.print("ID miembro: ");
                String idM = sc.nextLine().trim();
                System.out.println(gym.asignarRutinaAMiembro(idR, idM) ? "Rutina asignada." : "No se pudo asignar.");
            } else if (op == 6) {
                System.out.println("Rutinas activas: " + gym.contarRutinasActivas());
            } else if (op == 7) {
                Rutina r = gym.rutinaMasPopular();
                System.out.println(r == null ? "No hay rutinas." : ("Más popular: " + r.getNombre() + " (ID " + r.getId() + ")"));
            } else if (op == 8) {
                Entrenador e = gym.entrenadorConMasAlumnos();
                System.out.println(e == null ? "No hay entrenadores." : ("Top: " + e.getNombre() + " (ID " + e.getId() + ")"));
            }
        } while (op != 0);

        System.out.println("Fin.");
        sc.close();
    }

    private static int leerEntero(Scanner sc) {
        String s = sc.nextLine().trim();
        try { return Integer.parseInt(s); } catch (Exception ex) { return 0; }
    }
}
