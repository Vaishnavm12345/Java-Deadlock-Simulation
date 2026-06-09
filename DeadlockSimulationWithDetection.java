public class DeadlockSimulationWithDetection {
    static class Resource {
        String name;
        boolean isLocked = false;
        
        Resource(String name) {
            this.name = name;
        }
    }

    public static void main(String[] args) {
        Resource resource1 = new Resource("Printer");
        Resource resource2 = new Resource("Scanner");

        Thread thread1 = new Thread(() -> {
            try {
                acquireResource(resource1, "Thread 1");
                System.out.println("Thread 1: Acquired " + resource1.name);
                
                Thread.sleep(100);
                
                acquireResource(resource2, "Thread 1");
                System.out.println("Thread 1: Acquired " + resource2.name);
                
                // Simulate work
                Thread.sleep(100);
                
                releaseResource(resource2);
                releaseResource(resource1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                acquireResource(resource2, "Thread 2");
                System.out.println("Thread 2: Acquired " + resource2.name);
                
                Thread.sleep(100);
                
                acquireResource(resource1, "Thread 2");
                System.out.println("Thread 2: Acquired " + resource1.name);
                
                // Simulate work
                Thread.sleep(100);
                
                releaseResource(resource1);
                releaseResource(resource2);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        // Start threads
        thread1.start();
        thread2.start();

        // Deadlock detection thread
        Thread detector = new Thread(() -> {
            try {
                Thread.sleep(1000);
                if (thread1.isAlive() && thread2.isAlive()) {
                    System.out.println("Deadlock detected! Interrupting threads...");
                    thread1.interrupt();
                    thread2.interrupt();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });
        detector.start();
    }

    private static void acquireResource(Resource resource, String threadName) 
            throws InterruptedException {
        synchronized (resource) {
            while (resource.isLocked) {
                System.out.println(threadName + ": Waiting for " + resource.name);
                resource.wait();
            }
            resource.isLocked = true;
        }
    }

    private static void releaseResource(Resource resource) {
        synchronized (resource) {
            resource.isLocked = false;
            resource.notify();
}
}
}

