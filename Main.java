public class Main {

    public static void main(String[] args) {

        CuentaCreador creador = new CuentaCreador("ana_creadora", "ana@mail.com", 12000);
        CuentaCorporativa corporativa = new CuentaCorporativa("techcorp", "contacto@techcorp.com",
                50000, 3, "https://www.techcorp.com");
        CuentaSocial comun = new CuentaSocial("juan_perez", "juan@mail.com", 150);

        System.out.println("=== Publicaciones de la cuenta creadora ===");
        creador.publicarContenido("Mi primer video de viaje");
        creador.publicarContenido("Tutorial de fotografía");
        creador.publicarContenido("   ");

        System.out.println("\n=== Publicaciones de la cuenta corporativa ===");
        corporativa.publicarContenido("Lanzamiento de nuestro nuevo producto");
        corporativa.agregarAdministrador("Laura Gómez");
        corporativa.agregarAdministrador("Pedro Ruiz");
        corporativa.agregarAdministrador("Pedro Ruiz");
        corporativa.agregarAdministrador("Marta Silva");
        corporativa.agregarAdministrador("Diego Paz");
        corporativa.publicarContenido("Lanzamiento de nuestro nuevo producto");

        System.out.println("\n=== Publicación de la cuenta común ===");
        comun.publicarContenido("Hola a todos");

        System.out.println("\n=== Seguimientos ===");
        comun.seguir(creador);
        comun.seguir(corporativa);
        comun.seguir(creador);
        comun.seguir(comun);
        comun.seguir(null);
        creador.seguir(corporativa);

        System.out.println("\n=== Visualizaciones del creador ===");
        creador.registrarVisualizaciones(150000);
        creador.registrarVisualizaciones(-5);

        System.out.println("\n=== Métricas (procesamiento polimórfico) ===");
        CuentaSocial[] cuentas = {creador, corporativa, comun};
        for (CuentaSocial cuenta : cuentas) {
            System.out.println(cuenta.obtenerMetricas());
            System.out.println();
        }

        System.out.println("=== Cuentas inválidas ===");
        try {
            new CuentaCreador("ana creadora", "ana@mail.com", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new CuentaCorporativa("empresa", "info@empresa.com", 100, 2, "www.empresa.com");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            new CuentaSocial("maria", "maria.mail.com", 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}