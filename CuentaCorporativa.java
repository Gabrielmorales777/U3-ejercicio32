import java.util.ArrayList;
import java.util.List;

public class CuentaCorporativa extends CuentaSocial {

    private static final double FACTOR_ALCANCE_SEGUIDORES = 0.15;
    private static final double BONO_ALCANCE_POR_ADMINISTRADOR = 0.10;

    private final int limiteAdministradores;
    private final String sitioWeb;
    private final List<String> administradores;

    public CuentaCorporativa(String username, String email, int seguidoresIniciales,
                             int limiteAdministradores, String sitioWeb) {
        super(username, email, seguidoresIniciales);
        if (limiteAdministradores <= 0) {
            throw new IllegalArgumentException("el límite de administradores debe ser mayor a 0 (se ingresó "
                    + limiteAdministradores + ").");
        }
        if (sitioWeb == null || !(sitioWeb.startsWith("http://") || sitioWeb.startsWith("https://"))
                || sitioWeb.contains(" ")) {
            throw new IllegalArgumentException("el sitio web debe comenzar con http:// o https:// (se ingresó '"
                    + sitioWeb + "').");
        }
        this.limiteAdministradores = limiteAdministradores;
        this.sitioWeb = sitioWeb;
        this.administradores = new ArrayList<>();
    }

    public int getLimiteAdministradores() {
        return limiteAdministradores;
    }

    public String getSitioWeb() {
        return sitioWeb;
    }

    public int getCantidadAdministradores() {
        return administradores.size();
    }

    public boolean agregarAdministrador(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            System.out.println(prefijo() + "Error: el nombre del administrador no puede estar vacío.");
            return false;
        }
        if (administradores.contains(nombre)) {
            System.out.println(prefijo() + nombre + " ya es administrador.");
            return false;
        }
        if (administradores.size() >= limiteAdministradores) {
            System.out.println(prefijo() + "No se pudo agregar a " + nombre
                    + ": se alcanzó el límite de " + limiteAdministradores + " administradores.");
            return false;
        }
        administradores.add(nombre);
        System.out.println(prefijo() + "Administrador agregado: " + nombre
                + " (" + administradores.size() + "/" + limiteAdministradores + ").");
        return true;
    }

    @Override
    protected String validarPublicacion() {
        if (administradores.isEmpty()) {
            return "la cuenta corporativa necesita al menos un administrador.";
        }
        return null;
    }

    @Override
    public double calcularAlcance() {
        return getSeguidores() * FACTOR_ALCANCE_SEGUIDORES
                * (1 + BONO_ALCANCE_POR_ADMINISTRADOR * administradores.size());
    }

    @Override
    public String obtenerMetricas() {
        return super.obtenerMetricas() + "\n"
                + "Sitio web:        " + sitioWeb + "\n"
                + "Administradores:  " + administradores.size() + "/" + limiteAdministradores;
    }
}