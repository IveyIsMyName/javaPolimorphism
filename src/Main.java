void main() {
    Calculator calc = new Calculator();

    int resultInt = calc.add(3, 5);
    double resultDouble = calc.add(2.5, 6.7);
    String resultString = calc.add("Hello ", "World");

    System.out.println("Сумма целых чисел: " + resultInt);
    System.out.println("Сумма дробных чисел: " + resultDouble);
    System.out.println("Конкатенация строк: " + resultString);

    //------------------------------------------------------//

    Shape[] shapes = {
            new Circle(5.6),
            new Rectangle(1024.0, 768.0)
    };

    for (Shape shape : shapes) {
        shape.area();
        ShapeUtils.printArea(shape);
    }
}
