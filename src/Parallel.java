import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

public class Parallel {

    static void versionSequentielle() {
        long debut = System.currentTimeMillis();

        for (int i = 0; i <= 5000; i++) {
            System.out.println(i + " -> " + Math.sqrt(i));
        }

        long fin = System.currentTimeMillis();
        System.out.println("Temps sequentiel (ms) = " + (fin - debut));
    }

    static void versionRunnableParallele() throws InterruptedException {
        long debut = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int start = 0; start <= 5000; start += 100) {
            int s = start;
            int e = Math.min(start + 99, 5000);

            executor.execute(() -> {
                for (int i = s; i <= e; i++) {
                    System.out.println(Thread.currentThread().getName() + " : " + i + " -> " + Math.sqrt(i));
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        long fin = System.currentTimeMillis();
        System.out.println("Temps parallele Runnable (ms) = " + (fin - debut));
    }

    static class RootTask implements Callable<List<String>> {
        private int start;
        private int end;

        public RootTask(int start, int end) {
            this.start = start;
            this.end = end;
        }

        public List<String> call() {
            List<String> res = new ArrayList<>();
            for (int i = start; i <= end; i++) {
                res.add(i + " -> " + Math.sqrt(i));
            }
            return res;
        }
    }

    static void versionCallableFutureOrdre() throws Exception {
        long debut = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(5);
        List<Future<List<String>>> futures = new ArrayList<>();

        for (int start = 0; start <= 5000; start += 100) {
            int s = start;
            int e = Math.min(start + 99, 5000);
            futures.add(executor.submit(new RootTask(s, e)));
        }

        for (Future<List<String>> f : futures) {
            for (String ligne : f.get()) {
                System.out.println(ligne);
            }
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        long fin = System.currentTimeMillis();
        System.out.println("Temps parallele Callable/Future (ms) = " + (fin - debut));
    }

    public static void main(String[] args) throws Exception {
        System.out.println("=== Version sequentielle ===");
        versionSequentielle();

        System.out.println("\n=== Version parallele Runnable (ordre non garanti) ===");
        versionRunnableParallele();

        System.out.println("\n=== Version parallele Callable + Future (affichage dans l'ordre) ===");
        versionCallableFutureOrdre();
    }
}