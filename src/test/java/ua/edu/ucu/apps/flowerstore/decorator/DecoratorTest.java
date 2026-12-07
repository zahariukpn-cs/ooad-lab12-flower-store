package ua.edu.ucu.apps.flowerstore.decorator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.edu.ucu.apps.flowerstore.flower.Flower;
import ua.edu.ucu.apps.flowerstore.flower.Rose;
import ua.edu.ucu.apps.flowerstore.store.FlowerBucket;
import ua.edu.ucu.apps.flowerstore.store.FlowerPack;
import ua.edu.ucu.apps.flowerstore.store.Item;

class DecoratorTest {
    private FlowerBucket bucket;

    @BeforeEach
    void init() {
        Flower rose = new Rose();
        rose.setPrice(10);
        bucket = new FlowerBucket();
        bucket.add(new FlowerPack(rose, 3)); // 30
    }

    @Test
    void eachDecoratorAddsItsPrice() {
        assertEquals(43, new PaperDecorator(bucket).getPrice());
        assertEquals(34, new BasketDecorator(bucket).getPrice());
        assertEquals(70, new RibbonDecorator(bucket).getPrice());
    }

    @Test
    void decoratorsStack() {
        Item gift = new RibbonDecorator(new BasketDecorator(new PaperDecorator(bucket)));
        assertEquals(30 + 13 + 4 + 40, gift.getPrice());
    }

    @Test
    void decoratorsAreItemsAndExtendDescription() {
        Item gift = new RibbonDecorator(new PaperDecorator(bucket));
        assertTrue(gift instanceof ItemDecorator);
        String d = gift.getDescription();
        assertTrue(d.startsWith(bucket.getDescription()), d);
        assertTrue(d.contains("paper") && d.contains("ribbon"), d);
    }

    @Test
    void decoratingTwiceChargesTwice() {
        assertEquals(30 + 13 + 13, new PaperDecorator(new PaperDecorator(bucket)).getPrice());
    }

    @Test
    void nullItemIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new PaperDecorator(null));
    }
}
