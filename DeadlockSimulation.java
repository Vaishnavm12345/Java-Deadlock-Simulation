public class DeadlockSimulation {
    public static void main(String[] args) {
        // Create two resources
        String resource1 = "Resource 1";
        String resource2 = "Resource 2";
  
        // Thread 1
        Thread thread1 = new Thread(() -> {
            synchronized (resource1) {
                System.out.println("Thread 1: Locked resource 1");
                
                try {
                    Thread.sleep(100); // Simulate some work
                } catch (Exception e) {
                    e.printStackTrace();
                }
  
                System.out.println("Thread 1: Waiting for resource 2");
                synchronized (resource2) {
                    System.out.println("Thread 1: Locked resource 2");
                }
            }
        });
  
        // Thread 2
        Thread thread2 = new Thread(() -> {
            synchronized (resource2) {
                System.out.println("Thread 2: Locked resource 2");
                
                try {
                    Thread.sleep(100); // Simulate some work
                } catch (Exception e) {
                    e.printStackTrace();
                }
  
                System.out.println("Thread 2: Waiting for resource 1");
                synchronized (resource1) {
                    System.out.println("Thread 2: Locked resource 1");
                }
            }
        });
  
        // Start both threads
        thread1.start();
        thread2.start();
  }
  }