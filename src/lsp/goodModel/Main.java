package lsp.goodModel;

public class Main {

    public static void main(String[] args) {
        Shape square = new Square(3);
        Shape rectangle = new Rectangle(3,4);
        System.out.println("Aire du Carre: " + square.getArea());
        System.out.println("Aire du Rectangle " + rectangle.getArea());
    }
}
