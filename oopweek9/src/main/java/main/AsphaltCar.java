package main;

/**
 * Car tuned for asphalt rallies.
 */
public class AsphaltCar extends RallyCar {
    private double aeroFactor;

    public AsphaltCar(String make, String model, int horsepower, double aeroFactor) {
        super(make, model, horsepower);
        this.aeroFactor = aeroFactor;
    }

    public double getAeroFactor() {
        return aeroFactor;
    }

    @Override
    public double calculatePerformance() {
        return getHorsepower() * 1.15 + aeroFactor * 4.0;
    }
}