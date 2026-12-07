package ua.edu.ucu.apps.flowerstore.flower;

/**
 * A single flower: sepal length, colour, price and type.
 * TODO: implement. getColor() returns the hex code ("#FF0000"); setters reject invalid values.
 */
public class Flower {

    public Flower() {
        this(FlowerType.ROSE);
    }

    public Flower(FlowerType flowerType) {
        // TODO
    }

    /** Copy constructor. */
    public Flower(Flower other) {
        // TODO
    }

    public double getSepalLength() {
        throw new UnsupportedOperationException("TODO");
    }

    public void setSepalLength(double sepalLength) {
        throw new UnsupportedOperationException("TODO");
    }

    public String getColor() {
        throw new UnsupportedOperationException("TODO");
    }

    public void setColor(FlowerColor color) {
        throw new UnsupportedOperationException("TODO");
    }

    public double getPrice() {
        throw new UnsupportedOperationException("TODO");
    }

    public void setPrice(double price) {
        throw new UnsupportedOperationException("TODO");
    }

    public FlowerType getFlowerType() {
        throw new UnsupportedOperationException("TODO");
    }
}
