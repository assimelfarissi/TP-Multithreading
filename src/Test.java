//Exercice 1

class T1 extends Thread {
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
    }
}

class T2 extends Thread {
    public void run() {
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.println(c);
        }
    }
}

public class Test {
    public static void main(String[] args) {

        T1 t1 = new T1();
        T2 t2 = new T2();

        t1.start();   
        t2.start();   
    }
}


class T1 implements Runnable {
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
        }
    }
}

class T2 implements Runnable {
    public void run() {
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.println(c);
        }
    }
}

public class Test {
    public static void main(String[] args) {

        Thread th1 = new Thread(new T1());
        Thread th2 = new Thread(new T2());

        th1.start();
        th2.start();
    }
}

th1.setPriority(Thread.MIN_PRIORITY);
th2.setPriority(Thread.MAX_PRIORITY);

th1.start();
th1.join();  
th2.start();


