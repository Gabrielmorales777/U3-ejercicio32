import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class CuentaSocial {

    private static final double FACTOR_ALCANCE_BASE = 0.10;

    private final String username;
    private String email;
    private int seguidores;
    private int publicaciones;
    private final Set<String> siguiendo;

    public CuentaSocial(String username, String email, int seguidoresIniciales) {
        if (username == null || username.trim().isEmpty() || username.contains(" ")) {
            throw new IllegalArgumentException("el nombre de usuario no puede estar vacío ni contener espacios.");
        }
        if (!esEmailValido(email)) {
            throw new IllegalArgumentException("el correo '" + email + "' no es válido.");
        }
        if (seguidoresIniciales < 0) {
            throw new IllegalArgumentException("los seguidores iniciales no pueden ser negativos (se ingresó "
                    + seguidoresIniciales + ").");
        }
        this.username = username;
        this.email = email;
        this.seguidores = seguidoresIniciales;
        this.publicaciones = 0;
        this.siguiendo = new HashSet<>();
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    public int getSeguidores() {
        return seguidores;
    }

    public int getPublicaciones() {
        return publicaciones;
    }

    public int getCantidadSiguiendo() {
        return siguiendo.size();
    }

    public boolean setEmail(String nuevoEmail) {
        if (!esEmailValido(nuevoEmail)) {
            System.out.println(prefijo() + "Error: el correo '" + nuevoEmail + "' no es válido.");
            return false;
        }
        email = nuevoEmail;
        System.out.println(prefijo() + "Correo actualizado a " + email + ".");
        return true;
    }

    public boolean publicarContenido(String contenido) {
        if (contenido == null || contenido.trim().isEmpty()) {
            System.out.println(prefijo() + "Publicación rechazada: el contenido no puede estar vacío.");
            return false;
        }
        String motivo = validarPublicacion();
        if (motivo != null) {
            System.out.println(prefijo() + "Publicación rechazada: " + motivo);
            return false;
        }
        publicaciones++;
        System.out.println(prefijo() + "Publicó: " + contenido + " (publicaciones: " + publicaciones + ").");
        return true;
    }

    public boolean seguir(CuentaSocial otra) {
        if (otra == null) {
            System.out.println(prefijo() + "Error: no se indicó la cuenta a seguir.");
            return false;
        }
        if (otra == this || otra.username.equals(username)) {
            System.out.println(prefijo() + "Error: una cuenta no puede seguirse a sí misma.");
            return false;
        }
        if (siguiendo.contains(otra.username)) {
            System.out.println(prefijo() + "Ya sigue a @" + otra.username + ".");
            return false;
        }
        siguiendo.add(otra.username);
        otra.seguidores++;
        System.out.println(prefijo() + "Ahora sigue a @" + otra.username
                + " (seguidores de @" + otra.username + ": " + otra.seguidores + ").");
        return true;
    }

    public double calcularAlcance() {
        return seguidores * FACTOR_ALCANCE_BASE;
    }

    public String obtenerMetricas() {
        return "=== " + getClass().getSimpleName() + ": @" + username + " ===\n"
                + "Correo:           " + email + "\n"
                + "Seguidores:       " + seguidores + "\n"
                + "Siguiendo:        " + siguiendo.size() + "\n"
                + "Publicaciones:    " + publicaciones + "\n"
                + "Alcance estimado: " + formato(calcularAlcance()) + " personas";
    }

    protected String validarPublicacion() {
        return null;
    }

    protected String prefijo() {
        return "[" + username + "] ";
    }

    protected static String formato(double valor) {
        return String.format(Locale.US, "%.2f", valor);
    }

    private boolean esEmailValido(String valor) {
        if (valor == null || valor.contains(" ")) {
            return false;
        }
        int arroba = valor.indexOf('@');
        return arroba > 0 && arroba == valor.lastIndexOf('@') && arroba < valor.length() - 1;
    }
}