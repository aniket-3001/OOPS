/** Factory method and abstract factory. */
interface Shape { void draw(); }
class Rectangle implements Shape { public void draw() { System.out.println("Inside Rectangle::draw() method."); } }
class Square implements Shape { public void draw() { System.out.println("Inside Square::draw() method."); } }
class Circle implements Shape { public void draw() { System.out.println("Inside Circle::draw() method."); } }
class Triangle implements Shape { public void draw() { System.out.println("Inside Triangle::draw() method."); } }

class ShapeFactory {                                            // factory: creates objects without exposing the creation logic
    public Shape getShape(String shapeType) {
        if (shapeType == null) return null;
        switch (shapeType.toUpperCase()) {
            case "RECTANGLE": return new Rectangle();
            case "SQUARE": return new Square();
            case "CIRCLE": return new Circle();
            case "TRIANGLE": return new Triangle();
            default: return null;
        }
    }
}

// ---- abstract factory: a "super-factory" that selects one of several factories (round / sharp)
class RoundSquare implements Shape { public void draw() { System.out.println("Inside RoundSquare::draw() method."); } }
class RoundTriangle implements Shape { public void draw() { System.out.println("Inside RoundTriangle::draw() method."); } }
class SharpSquare implements Shape { public void draw() { System.out.println("Inside SharpSquare::draw() method."); } }
class SharpTriangle implements Shape { public void draw() { System.out.println("Inside SharpTriangle::draw() method."); } }

interface AbstractShapeFactory { Shape create(String shapeType); }
class RoundFactory implements AbstractShapeFactory {
    public Shape create(String t) { return "SQUARE".equalsIgnoreCase(t) ? new RoundSquare() : "TRIANGLE".equalsIgnoreCase(t) ? new RoundTriangle() : null; }
}
class SharpFactory implements AbstractShapeFactory {
    public Shape create(String t) { return "SQUARE".equalsIgnoreCase(t) ? new SharpSquare() : "TRIANGLE".equalsIgnoreCase(t) ? new SharpTriangle() : null; }
}
class FactorySelector {
    public AbstractShapeFactory select(String style) {
        if ("ROUND".equalsIgnoreCase(style)) return new RoundFactory();
        if ("SHARP".equalsIgnoreCase(style)) return new SharpFactory();
        return null;
    }
}

public class Shapes {
    public static void main(String[] args) {
        Shape shape1 = new ShapeFactory().getShape("TRIANGLE");      // the client uses only the common interface
        shape1.draw();
        new ShapeFactory().getShape("circle").draw();
        AbstractShapeFactory sharp = new FactorySelector().select("SHARP");
        sharp.create("SQUARE").draw();
    }
}
