class FileAttente {
    private int[] buffer;
    private int capacite;
    private int tete = 0;
    private int queue = 0;
    private int taille = 0;

    public FileAttente(int capacite) {
        this.capacite = capacite;
        buffer = new int[capacite];
    }

    public synchronized void deposer(int item) throws InterruptedException {
        while (taille == capacite) {
            wait();
        }
        buffer[queue] = item;
        queue = (queue + 1) % capacite;
        taille++;
        notifyAll();
    }

    public synchronized int retirer() throws InterruptedException {
        while (taille == 0) {
            wait();
        }
        int item = buffer[tete];
        tete = (tete + 1) % capacite;
        taille--;
        notifyAll();
        return item;
    }
}

class Producteur implements Runnable {
    private FileAttente file;
    private int compteur = 0;

    public Producteur(FileAttente file) {
        this.file = file;
    }

    public void run() {
        try {
            while (true) {
                compteur++;
                file.deposer(compteur);
                System.out.println(Thread.currentThread().getName() + " produit : " + compteur);
                Thread.sleep(200);
            }
        } catch (InterruptedException e) {
        }
    }
}

class Consommateur implements Runnable {
    private FileAttente file;

    public Consommateur(FileAttente file) {
        this.file = file;
    }

    public void run() {
        try {
            while (true) {
                int x = file.retirer();
                System.out.println(Thread.currentThread().getName() + " consomme : " + x);
                Thread.sleep(300);
            }
        } catch (InterruptedException e) {
        }
    }
}

public class Main {
    public static void main(String[] args) {
        FileAttente file = new FileAttente(5);

        Thread p1 = new Thread(new Producteur(file), "Producteur-1");
        Thread p2 = new Thread(new Producteur(file), "Producteur-2");

        Thread c1 = new Thread(new Consommateur(file), "Consommateur-1");
        Thread c2 = new Thread(new Consommateur(file), "Consommateur-2");

        p1.start();
        p2.start();
        c1.start();
        c2.start();
    }
}