package minicomputer;

public class CPU {
    private final String model;
    private final int cores;
    private final double speedGHz;
    private int accumulator;
    private int programCounter;

    public CPU(String model, int cores, double speedGHz) {
        if (model == null || model.trim().isEmpty() || cores <= 0
                || !Double.isFinite(speedGHz) || speedGHz <= 0) {
            throw new IllegalArgumentException("Enter a CPU model, positive core count and clock speed.");
        }
        this.model = model;
        this.cores = cores;
        this.speedGHz = speedGHz;
        resetRegisters();
    }

    public void resetRegisters() {
        accumulator = 0;
        programCounter = 0;
    }

    public int getAccumulator() {
        return accumulator;
    }

    public int getProgramCounter() {
        return programCounter;
    }

    public void displaySpecs() {
        System.out.println("CPU: " + model + ", " + cores + " cores, " + speedGHz + " GHz");
        System.out.println("ACC: " + accumulator + ", PC: " + programCounter);
    }
}
