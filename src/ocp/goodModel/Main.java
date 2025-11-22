package ocp.goodModel;

public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(4, 3);
        System.out.println(rectangle.calculateArea());

        Square square = new Square(5);
        System.out.println(square.calculateArea());


        Rectangle rectangle1 = new Rectangle(4,5);
        AreaCalculator area1 = new AreaCalculator(rectangle1);
        System.out.println(area1.areacalculator());

    }
}