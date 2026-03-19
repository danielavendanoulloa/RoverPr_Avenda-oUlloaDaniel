import java.util.ArrayList;
import java.time.LocalDateTime;

public class Rover {

    private static int totalRovers = 0;

    private int codigo;
    private String nombre;
    private double potenciaInicial;
    private double potenciaDisponible;
    private int recargasRealizadas;
    private final int MAX_RECARGAS = 5;
    private int deteccionesCalor;
    private int posicionX;
    private int posicionY;

    private ArrayList<String> listaMandatos;
    private ArrayList<String> mandatosExitosos;
    private ArrayList<String> mandatosFallidos;

    // Constructor con potencia por defecto
    public Rover(String nombre) {
        this(nombre, 100);
    }

    // Constructor con potencia personalizada
    public Rover(String nombre, double potencia) {
        totalRovers++;
        this.codigo = totalRovers;
        this.nombre = nombre;
        this.potenciaInicial = potencia;
        this.potenciaDisponible = potencia;
        this.recargasRealizadas = 0;
        this.deteccionesCalor = 0;
        this.posicionX = 0;
        this.posicionY = 0;

        this.listaMandatos = new ArrayList<>();
        this.mandatosExitosos = new ArrayList<>();
        this.mandatosFallidos = new ArrayList<>();
    }

    // ================= MOVIMIENTOS =================

    public void moverAdelante() {
        ejecutarMovimiento("ADELANTE", 0, 1);
    }

    public void moverAtras() {
        ejecutarMovimiento("ATRAS", 0, -1);
    }

    public void moverDerecha() {
        ejecutarMovimiento("DERECHA", 1, 0);
    }

    public void moverIzquierda() {
        ejecutarMovimiento("IZQUIERDA", -1, 0);
    }

    private void ejecutarMovimiento(String tipo, int dx, int dy) {
        if (!consumirPotencia(0.25)) {
            registrarMandato(tipo, "NO POSIBLE - SIN ENERGIA (DETECCION)");
            return;
        }

        boolean hayFuga = detectarFugaCalor();

        if (hayFuga) {
            registrarMandato(tipo, "NO POSIBLE - FUGA DE CALOR");
            return;
        }

        if (!consumirPotencia(0.5)) {
            registrarMandato(tipo, "NO POSIBLE - SIN ENERGIA (MOVIMIENTO)");
            return;
        }

        posicionX += dx;
        posicionY += dy;

        registrarMandato(tipo, "EXITOSO");
    }

    // ================= LÓGICA INTERNA =================

    private boolean detectarFugaCalor() {
        deteccionesCalor++;
        double valor = Math.random();
        return valor >= 0.5;
    }

    private boolean consumirPotencia(double cantidad) {
        if (potenciaDisponible >= cantidad) {
            potenciaDisponible -= cantidad;
            return true;
        }
        return false;
    }

    private void registrarMandato(String tipo, String estado) {
        String registro = LocalDateTime.now() + " | " + tipo + " | " + estado;

        listaMandatos.add(registro);

        if (estado.equals("EXITOSO")) {
            mandatosExitosos.add(registro);
        } else {
            mandatosFallidos.add(registro);
        }
    }

    // ================= RECARGA =================

    public void recargar(double cantidad) {
        if (recargasRealizadas >= MAX_RECARGAS) {
            registrarMandato("RECARGA", "NO POSIBLE - LIMITE ALCANZADO");
            return;
        }

        potenciaDisponible += cantidad;
        recargasRealizadas++;

        registrarMandato("RECARGA", "EXITOSO");
    }

    // ================= CONSULTAS =================

    public String getPosicion() {
        return "(" + posicionX + "," + posicionY + ")";
    }

    public double getPotenciaDisponible() {
        return potenciaDisponible;
    }

    public String getEstado() {
        return "Rover #" + codigo +
               "\nNombre: " + nombre +
               "\nPotencia inicial: " + potenciaInicial +
               "\nPotencia disponible: " + potenciaDisponible +
               "\nRecargas realizadas: " + recargasRealizadas +
               "\nDetecciones de calor: " + deteccionesCalor +
               "\nPosicion actual: (" + posicionX + "," + posicionY + ")" +
               "\nMandatos totales: " + listaMandatos.size() +
               "\nExitosos: " + mandatosExitosos.size() +
               "\nFallidos: " + mandatosFallidos.size();
    }

    public static int getTotalRovers() {
        return totalRovers;
    }
}