package GA_hilos;

import java.util.concurrent.*;

public class Main {
    public static void main(String[] args) {
        GAConfig.printConfig();

        ExecutorService executor = Executors.newFixedThreadPool(GAConfig.getAvailableThreads());

        BenchmarkFunction.FunctionType[] functions = {
            BenchmarkFunction.FunctionType.SPHERE,
            BenchmarkFunction.FunctionType.RASTRIGIN,
            BenchmarkFunction.FunctionType.ACKLEY,
            BenchmarkFunction.FunctionType.ROSENBROCK,
            BenchmarkFunction.FunctionType.GRIEWANK
        };

        for (BenchmarkFunction.FunctionType type : functions) {
            executor.submit(() -> {
                long startTime = System.currentTimeMillis();

                BenchmarkFunction bf = new BenchmarkFunction(type, GAConfig.DIMENSIONS);
                double minRange, maxRange;

                switch (type) {
                    case SPHERE:
                    case RASTRIGIN:
                        minRange = -5.12; maxRange = 5.12; break;
                    case ACKLEY:
                        minRange = -32.768; maxRange = 32.768; break;
                    case ROSENBROCK:
                        minRange = -2.048; maxRange = 2.048; break;
                    case GRIEWANK:
                        minRange = -600; maxRange = 600; break;
                    default:
                        minRange = -5; maxRange = 5;
                }

                GeneticAlgorithm ga = new GeneticAlgorithm(bf, minRange, maxRange);
                Chromosome best = ga.run();

                long endTime = System.currentTimeMillis();

                System.out.println("Función: " + type);
                System.out.println("Mejor fitness: " + best.getFitness());
                System.out.println("Genes: ");
                for (double g : best.getGenes()) {
                    System.out.printf("%.4f ", g);
                }
                System.out.println("\nTiempo: " + (endTime - startTime) + " ms");
                System.out.println("--------------------------------------");
            });
        }

        executor.shutdown();
        try {
            executor.awaitTermination(10, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}