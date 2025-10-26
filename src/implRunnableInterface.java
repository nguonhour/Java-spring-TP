public class implRunnableInterface implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {
        implRunnableInterface ir = new implRunnableInterface();
        Thread t = new Thread(ir);
        t.setDaemon(true); // run in background
        t.start();
        for (int i = 0; i < 5; i++) {
            System.out.println("Main thread is running");
            // try {
            // Thread.sleep(1000); // sleep for 1 second
            // } catch (InterruptedException e) {
            // e.printStackTrace();
            // }
        }
    }
}
