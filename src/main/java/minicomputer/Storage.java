package minicomputer;

public class Storage {
    private final String deviceName;
    private final int capacity;
    private int used;

    public Storage(String deviceName, int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Storage capacity must be positive.");
        }
        if (deviceName == null || deviceName.trim().isEmpty()) {
            throw new IllegalArgumentException("Storage needs a device name.");
        }
        this.deviceName = deviceName;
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

    public boolean store(int amount) {
        if (amount <= 0 || amount > getAvailable()) {
            return false;
        }
        used += amount;
        return true;
    }

    public boolean remove(int amount) {
        if (amount <= 0 || amount > used) {
            return false;
        }
        used -= amount;
        return true;
    }

    public void displaySpecs() {
        System.out.println("Storage (" + deviceName + ")" + " | Total: " + getCapacity() + " GB, used: " + used
                + " GB, available: " + getAvailable() + " GB");
    }
}
