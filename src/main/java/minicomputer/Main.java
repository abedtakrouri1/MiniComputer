package minicomputer;

import java.util.Scanner;
import java.util.NoSuchElementException;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    private static boolean running = true;

    private static String readText(String prompt) {
        System.out.print(prompt + ": ");
        return input.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readText(prompt));
            } catch (NumberFormatException ex) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    private static Computer createComputer() {
        String name = readText("Computer name");
        String model = readText("CPU model");
        int cores = readInt("CPU cores");
        double speed = Double.parseDouble(readText("CPU speed (GHz)"));
        CPU cpu = new CPU(model, cores, speed);
        RAM ram = new RAM(readInt("RAM capacity (GB)"));
        String deviceName = readText("Storage device name");
        int capacity = readInt("Storage capacity (GB)");
        Storage storage = new Storage(deviceName, capacity);
        return new Computer(name, cpu, ram, storage);
    }

    private static void showResult(boolean success, String message) {
        if (success) {
            System.out.println(message);
        } else {
            System.out.println("Check the amount. Enter a positive number within the available limit.");
        }
    }

    private static void menu(Computer computer) {
        System.out.println("\n1. Power on     2. Shut down     3. Power status     4. Specifications");
        System.out.println("5. RAM status   6. Allocate RAM  7. Release RAM");
        System.out.println("8. Storage status   9. Store data   10. Remove data\n11. Change computer name   0. Exit");
        switch (readInt("Choice")) {
            case 1:
                computer.powerOn();
                System.out.println("Power: " + computer.getPowerStatus());
                break;
            case 2:
                computer.shutDown();
                System.out.println("Power: " + computer.getPowerStatus());
                break;
            case 3:
                System.out.println("Power: " + computer.getPowerStatus());
                break;
            case 4:
                computer.displaySpecs();
                break;
            case 5:
                computer.getRAM().displaySpecs();
                break;
            case 6:
                showResult(computer.getRAM().allocate(readInt("GB to allocate")), "RAM allocated.");
                break;
            case 7:
                showResult(computer.getRAM().release(readInt("GB to release")), "RAM released.");
                break;
            case 8:
                computer.getStorage().displaySpecs();
                break;
            case 9:
                showResult(computer.getStorage().store(readInt("GB to store")), "Data stored.");
                break;
            case 10:
                showResult(computer.getStorage().remove(readInt("GB to remove")), "Data removed.");
                break;
            case 11:
                computer.setName(readText("New computer name"));
                System.out.println("Computer name: " + computer.getName());
                break;
            case 0:
                running = false;
                break;
            default:
                System.out.println("Choose a listed option.");
        }
    }

    public static void main(String[] args) {
        Computer computer = null;
        System.out.println("MiniComputer - Phase 1");
        while (running) {
            try {
                if (computer == null) {
                    computer = createComputer();
                    System.out.println("Computer created.");
                } else {
                    menu(computer);
                }
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid number.");
            } catch (IllegalArgumentException ex) {
                System.out.println(ex.getMessage());
            } catch (NoSuchElementException ex) {
                break;
            }
        }
    }
}
