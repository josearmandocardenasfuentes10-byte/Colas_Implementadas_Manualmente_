class Cliente {
    int id;
    int tiempoAtencion;

    public Cliente(int id, int tiempoAtencion) {
        this.id = id;
        this.tiempoAtencion = tiempoAtencion;
    }

    @Override
    public String toString() {
        return "Cliente #" + id + " (tiempo de atención: " + tiempoAtencion + "s)";
    }
}

// Implementación manual de una cola circular
class ColaClientes {
    private Cliente[] cola;
    private int frente;
    private int fin;
    private int tamaño;
    private int capacidad;

    public ColaClientes(int capacidad) {
        this.capacidad = capacidad;
        this.cola = new Cliente[capacidad];
        this.frente = 0;
        this.fin = -1;
        this.tamaño = 0;
    }

    public boolean estaVacia() {
        return tamaño == 0;
    }

    public boolean estaLlena() {
        return tamaño == capacidad;
    }

    public void encolar(Cliente c) {
        if (estaLlena()) {
            System.out.println("⚠️ La cola está llena. No se puede agregar " + c);
            return;
        }
        fin = (fin + 1) % capacidad;
        cola[fin] = c;
        tamaño++;
    }

    public Cliente desencolar() {
        if (estaVacia()) {
            System.out.println("⚠️ La cola está vacía.");
            return null;
        }
        Cliente c = cola[frente];
        frente = (frente + 1) % capacidad;
        tamaño--;
        return c;
    }
}

// Generador pseudoaleatorio sin usar java.util
class GeneradorAleatorio {
    private long semilla;

    public GeneradorAleatorio(long semillaInicial) {
        this.semilla = semillaInicial;
    }

    // Generador congruencial lineal (LCG)
    private int siguiente() {
        semilla = (semilla * 1103515245 + 12345) & 0x7FFFFFFF;
        return (int) (semilla % Integer.MAX_VALUE);
    }

    // Retorna un número entre 0 y max-1
    public int siguienteInt(int max) {
        return siguiente() % max;
    }
}

public class SimulacionBancoSinRandom {
    public static void main(String[] args) throws InterruptedException {
        int capacidadCola = 10;
        int totalClientes = 8;
        ColaClientes cola = new ColaClientes(capacidadCola);

        // Inicializamos el generador con la hora actual como semilla
        GeneradorAleatorio aleatorio = new GeneradorAleatorio(System.currentTimeMillis());

        System.out.println("🏦 Simulación de banco iniciada...\n");

        // Llegada de clientes
        for (int i = 1; i <= totalClientes; i++) {
            int tiempoAtencion = (aleatorio.siguienteInt(5) + 1); // entre 1 y 5 segundos
            Cliente cliente = new Cliente(i, tiempoAtencion);
            System.out.println("➡️ Llega " + cliente);
            cola.encolar(cliente);
            Thread.sleep(500); // simulamos un intervalo entre llegadas
        }

        System.out.println("\n--- Inicio de atención de clientes ---\n");

        while (!cola.estaVacia()) {
            Cliente cliente = cola.desencolar();
            System.out.println("🧑‍💼 Atendiendo a " + cliente);
            Thread.sleep(cliente.tiempoAtencion * 1000L);
            System.out.println("✅ Cliente #" + cliente.id + " atendido.\n");
        }

        System.out.println("🏁 Todos los clientes han sido atendidos. Fin de la simulación.");
    }
}

