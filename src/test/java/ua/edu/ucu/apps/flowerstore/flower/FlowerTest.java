package ua.edu.ucu.apps.flowerstore.flower;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Random;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class FlowerTest {
    private static final Random RANDOM = new Random();
    private static final int MAX_PRICE = 100;
    private Flower flower;

    @BeforeEach
    void init() {
        flower = new Flower();
    }

    @Test
    void priceIsStored() {
        int price = RANDOM.nextInt(MAX_PRICE);
        flower.setPrice(price);
        assertEquals(price, flower.getPrice());
    }

    @Test
    void colorIsReturnedAsHexCode() {
        flower.setColor(FlowerColor.RED);
        assertEquals("#FF0000", flower.getColor());
        flower.setColor(FlowerColor.BLUE);
        assertEquals("#0000FF", flower.getColor());
    }

    @Test
    void negativePriceIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> flower.setPrice(-1));
    }

    @Test
    void subclassesKnowTheirType() {
        assertEquals(FlowerType.ROSE, new Rose().getFlowerType());
        assertEquals(FlowerType.CHAMOMILE, new Chamomile().getFlowerType());
        assertEquals(FlowerType.TULIP, new Tulip().getFlowerType());
    }

    @Test
    void copyIsIndependent() {
        flower.setPrice(10);
        Flower copy = new Flower(flower);
        flower.setPrice(99);
        assertEquals(10, copy.getPrice());
    }
}
