package minicomputer;

public class Computer {
    private String name;
    private final CPU cpu;
    private final RAM ram;
    private final Storage storage;
    private boolean poweredOn;

    public Computer(String name, CPU cpu, RAM ram, Storage storage) {
        if (cpu == null || ram == null || storage == null) {
            throw new IllegalArgumentException("Choose a CPU, RAM and storage device.");
        }
        setName(name);
        this.cpu = cpu;
        this.ram = ram;
        this.storage = storage;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter a computer name.");
        }
        this.name = name.trim();
    }

    public void powerOn() {
        poweredOn = true;
    }

    public void shutDown() {
        poweredOn = false;
        cpu.resetRegisters();
        if (ram.getUsed() > 0) {
            ram.release(ram.getUsed());
        }
    }

    public String getPowerStatus() {
        return poweredOn ? "ON" : "OFF";
    }

    public CPU getCPU() {
        return cpu;
    }

    public RAM getRAM() {
        return ram;
    }

    public Storage getStorage() {
        return storage;
    }

    public void displaySpecs() {
        System.out.println(name + " | Power: " + getPowerStatus());
        cpu.displaySpecs();
        ram.displaySpecs();
        storage.displaySpecs();
    }
}
