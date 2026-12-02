public class CuentaCreador extends CuentaSocial {

    private static final double FACTOR_ALCANCE_SEGUIDORES = 0.30;
    private static final double FACTOR_ALCANCE_VISUALIZACIONES = 0.05;
    private static final double INGRESO_POR_MIL_VISUALIZACIONES = 2.5;

    private long visualizaciones;
    private double ingresosPublicidad;

    public CuentaCreador(String username, String email, int seguidoresIniciales) {
        super(username, email, seguidoresIniciales);
        this.visualizaciones = 0;
        this.ingresosPublicidad = 0.0;
    }

    public long getVisualizaciones() {
        return visualizaciones;
    }

    public double getIngresosPublicidad() {
        return ingresosPublicidad;
    }

    public boolean registrarVisualizaciones(long cantidad) {
        if (cantidad <= 0) {
            System.out.println(prefijo() + "Error: las visualizaciones deben ser mayores a 0 (se ingresó "
                    + cantidad + ").");
            return false;
        }
        visualizaciones += cantidad;
        ingresosPublicidad += cantidad / 1000.0 * INGRESO_POR_MIL_VISUALIZACIONES;
        System.out.println(prefijo() + "+" + cantidad + " visualizaciones. Ingresos por publicidad: $"
                + formato(ingresosPublicidad) + " USD.");
        return true;
    }

    @Override
    public double calcularAlcance() {
        return getSeguidores() * FACTOR_ALCANCE_SEGUIDORES
                + visualizaciones * FACTOR_ALCANCE_VISUALIZACIONES;
    }

    @Override
    public String obtenerMetricas() {
        return super.obtenerMetricas() + "\n"
                + "Visualizaciones:  " + visualizaciones + "\n"
                + "Ingresos publicidad: $" + formato(ingresosPublicidad) + " USD";
    }
}