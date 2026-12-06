
import java.util.Scanner;

class TemperatureCheck {
    private double temperature;

    // Constructor
    public TemperatureCheck(double temp) {
        temperature = temp;
    }

    // Mutator method
    public void setTemperature(double temp) {
        temperature = temp;
    }

    // Accessor method
    public double getTemperature() {
        return temperature;
    }

    // Ethyl alcohol
    public boolean isEthylFreezing() {
        return temperature <= -173;
    }

    public boolean isEthylBoiling() {
        return temperature >= 172;
    }

    // Oxygen
    public boolean isOxygenFreezing() {
        return temperature <= -362;
    }

    public boolean isOxygenBoiling() {
        return temperature >= -306;
    }

    // Water
    public boolean isWaterFreezing() {
        return temperature <= 32;
    }

    public boolean isWaterBoiling() {
        return temperature >= 212;
    }
}

public class FreezingBoilingDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a temperature in Fahrenheit: ");
        double temp = input.nextDouble();

        TemperatureCheck test = new TemperatureCheck(temp);

        System.out.println("\nTemperature: " +
                           test.getTemperature() + " F");

        System.out.println("\nSubstances that will freeze:");

        if (test.isEthylFreezing()) {
            System.out.println("Ethyl alcohol");
        }

        if (test.isOxygenFreezing()) {
            System.out.println("Oxygen");
        }

        if (test.isWaterFreezing()) {
            System.out.println("Water");
        }

        System.out.println("\nSubstances that will boil:");

        if (test.isEthylBoiling()) {
            System.out.println("Ethyl alcohol");
        }

        if (test.isOxygenBoiling()) {
            System.out.println("Oxygen");
        }

        if (test.isWaterBoiling()) {
            System.out.println("Water");
        }

        input.close();
    }
}
