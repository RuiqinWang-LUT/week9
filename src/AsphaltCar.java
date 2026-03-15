public class AsphaltCar extends RallyCar {

    private double tireGrip;

    public AsphaltCar(String make, String model, int horsepower, double tireGrip) {
        super(make, model, horsepower);
        this.tireGrip = tireGrip;
    }

    @Override
    public double calculatePerformance() {
        return getHorsepower() * 0.9 + tireGrip * 2.0;
    }
}