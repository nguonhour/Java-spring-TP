public class subClassThread extends Thread {
    @Override
    public void run() {
        System.out.println("Thread is running");
    }

    public static void main(String[] args) {
        subClassThread s = new subClassThread();
        s.setDaemon(true); // run in background
        s.start(); // start the thread
        for (int i = 0; i < 5; i++) {
            System.out.println("Main thread is running");
            // try {
            //     Thread.sleep(1000); // sleep for 1 second
            // } catch (InterruptedException e) {
            //     e.printStackTrace();
            // }
        }
    }
}
