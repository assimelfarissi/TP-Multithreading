
//Exercice 2
class Compte {

    private int solde = 1000;

    
    public synchronized void retirer(int montant) {

        if (solde >= montant) {

            System.out.println(Thread.currentThread().getName()
                    + " veut retirer " + montant);

            try {
                Thread.sleep(200); // simule un délai
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            solde -= montant;

            System.out.println(Thread.currentThread().getName()
                    + " a retiré " + montant +
                    " | Nouveau solde = " + solde);

        } else {
            System.out.println("Solde insuffisant pour "
                    + Thread.currentThread().getName());
        }
    }
}



class JobAhmedEtFatima implements Runnable {

    private Compte compte;

    public JobAhmedEtFatima(Compte compte) {
        this.compte = compte;
    }

    public void run() {

        for (int i = 0; i < 5; i++) {
            compte.retirer(300);
        }
    }
}



public class TestCompte {

    public static void main(String[] args) {

        Compte compte = new Compte();

        JobAhmedEtFatima job = new JobAhmedEtFatima(compte);

        Thread ahmed = new Thread(job);
        Thread fatima = new Thread(job);

        ahmed.setName("Ahmed");
        fatima.setName("Fatima");

        ahmed.start();
        fatima.start();
    }
}
