import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Inventory {
    private Map<String, Integer> items = new HashMap<>();
    private Lock lock = new ReentrantLock();

    public Inventory() {
        items.put("Aspirin", 100);
        items.put("Antibiotic", 50);
    }

    public boolean reserve(String medication, int quantity) {
        lock.lock();
        try {
            if (items.containsKey(medication) && items.get(medication) >= quantity) {
                items.put(medication, items.get(medication) - quantity);
                System.out.println("Reserved " + quantity + " of " + medication);
                return true;
            }
            System.out.println("Insufficient inventory for " + medication);
            return false;
        } finally {
            lock.unlock();
        }
    }

    public void release(String medication, int quantity) {
        lock.lock();
        try {
            if (items.containsKey(medication)) {
                items.put(medication, items.get(medication) + quantity);
                System.out.println("Released " + quantity + " of " + medication);
            }
        } finally {
            lock.unlock();
        }
    }

    public void addStock(String medication, int quantity) {
        lock.lock();
        try {
            items.put(medication, items.getOrDefault(medication, 0) + quantity);
            System.out.println("Added " + quantity + " of " + medication);
        } finally {
            lock.unlock();
        }
    }

    public Map<String, Integer> getItems() {
        return new HashMap<>(items); 
    }
}