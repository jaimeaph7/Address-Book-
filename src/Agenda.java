import java.util.TreeMap;
import java.util.Map;
import java.util.TreeSet;
import java.util.Set;

public class Agenda {
    private Map<String, Contacto> contactos;
    private Map<String, Set<Contacto>> grupos;

    public Agenda() {
        this.contactos = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        this.grupos = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    }

    public void agregarContacto(Contacto c) {
        if (contactos.containsKey(c.getNombre())) {
            System.out.println("Error: Ya existe un contacto con el nombre '" + c.getNombre() + "'");
        } else {
            contactos.put(c.getNombre(), c);
            System.out.println("Contacto agregado: " + c.getNombre());
        }
    }

    public Contacto buscarContacto(String nombre) {
        return contactos.get(nombre);
    }

    public boolean eliminarContacto(String nombre) {
        if (contactos.containsKey(nombre)) {
            Contacto eliminado = contactos.remove(nombre);
            for (Set<Contacto> contactosGrupo : grupos.values()) {
                contactosGrupo.remove(eliminado);
            }
            return true;
        }
        return false;
    }

    public void listarContactos() {
        if (contactos.isEmpty()) {
            System.out.println("La agenda está vacía.");
            return;
        }
        System.out.println("--- LISTA DE CONTACTOS ---");
        for (Contacto c : contactos.values()) {
            System.out.println(c);
        }
    }

    public void agregarGrupo(String nombreGrupo) {
        if (grupos.containsKey(nombreGrupo)) {
            System.out.println("Error: El grupo '" + nombreGrupo + "' ya existe.");
        } else {
            grupos.put(nombreGrupo, new TreeSet<>((c1, c2) -> c1.getNombre().compareToIgnoreCase(c2.getNombre())));
            System.out.println("Grupo '" + nombreGrupo + "' creado");
        }
    }

    public void agregarContactoAGrupo(String nombreContacto, String nombreGrupo) {
        Contacto contacto = buscarContacto(nombreContacto);
        if (contacto == null) {
            System.out.println("Error: El contacto '" + nombreContacto + "' no existe.");
            return;
        }

        if (!grupos.containsKey(nombreGrupo)) {
            System.out.println("Error: El grupo '" + nombreGrupo + "' no existe.");
            return;
        }

        grupos.get(nombreGrupo).add(contacto);
        System.out.println("Contacto agregado al grupo '" + nombreGrupo + "'");
    }

    public void listarGrupos() {
        if (grupos.isEmpty()) {
            System.out.println("No hay grupos registrados.");
            return;
        }
        System.out.println("--- GRUPOS DISPONIBLES ---");
        for (String grupo : grupos.keySet()) {
            System.out.println("- " + grupo);
        }
    }

    public void mostrarContactosPorGrupo(String nombreGrupo) {
        if (!grupos.containsKey(nombreGrupo)) {
            System.out.println("Error: El grupo '" + nombreGrupo + "' no existe.");
            return;
        }

        Set<Contacto> contactosGrupo = grupos.get(nombreGrupo);
        System.out.println("Contactos en '" + nombreGrupo + "':");
        if (contactosGrupo.isEmpty()) {
            System.out.println("  (Grupo vacío)");
        } else {
            for (Contacto c : contactosGrupo) {
                System.out.println("- " + c);
            }
        }
    }
}