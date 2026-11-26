package minicomputer;

public class RAM {
    private final int capacity;
    private int used;

    public RAM(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("RAM capacity must be positive.");
        }
        this.capacity = capacity;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getAvailable() {
        return capacity - used;
    }

    public int getUsed() {
        return used;
    }

    public boolean allocate(int amount) {
        if (amount <= 0 || amount > getAvailable()) {
            return false;
        }
        used += amount;
        return true;
    }

    public boolean release(int amount) {
        if (amount <= 0 || amount > used) {
            return false;
        }
        used -= amount;
        return true;
    }

    public void displaySpecs() {
        System.out.println("RAM | Total: " + getCapacity() + " GB, used: " + used
                + " GB, available: " + getAvailable() + " GB");
    }
}
