package GA_hilos;

public class GAConfig {
    public static final int GENERATIONS = 100;
    public static final int POPULATION_SIZE = 50;
    public static final double CROSSOVER_RATE = 0.8;
    public static final double MUTATION_RATE = 0.05;
    public static final int DIMENSIONS = 30;

    public static int getAvailableThreads() {
        return Runtime.getRuntime().availableProcessors();
    }

    public static void printConfig() {
        System.out.println("=== Configuración del Algoritmo Genético ===");
        System.out.println("Generaciones: " + GENERATIONS);
        System.out.println("Tamaño de población: " + POPULATION_SIZE);
        System.out.println("Tasa de cruzamiento: " + CROSSOVER_RATE);
        System.out.println("Tasa de mutación: " + MUTATION_RATE);
        System.out.println("Dimensiones: " + DIMENSIONS);
        System.out.println("Hilos disponibles: " + getAvailableThreads());
        System.out.println("=============================================");
    }
}