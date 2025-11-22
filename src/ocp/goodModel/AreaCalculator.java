package ocp.goodModel;

public class AreaCalculator {
    private Shape shape;

    public AreaCalculator(Shape shape) {
        this.shape = shape;
    }

    public double areacalculator() {
        return shape.calculateArea();
    }
}
