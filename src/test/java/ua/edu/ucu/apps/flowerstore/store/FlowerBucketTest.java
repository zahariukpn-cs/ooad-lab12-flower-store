package ua.edu.ucu.apps.flowerstore.store;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ua.edu.ucu.apps.flowerstore.flower.Chamomile;
import ua.edu.ucu.apps.flowerstore.flower.Flower;
import ua.edu.ucu.apps.flowerstore.flower.FlowerColor;
import ua.edu.ucu.apps.flowerstore.flower.FlowerType;
import ua.edu.ucu.apps.flowerstore.flower.Rose;
import ua.edu.ucu.apps.flowerstore.flower.Tulip;

class FlowerBucketTest {
    private static final Random RANDOM = new Random();
    private static final int MAX_QUANTITY = 1000;
    private static final int MAX_PRICE = 100;
    private FlowerBucket bucket;

    @BeforeEach
    void init() {
        bucket = new FlowerBucket();
    }

    @Test
    void emptyBucketCostsNothing() {
        assertEquals(0, bucket.getPrice());
    }

    @Test
    void priceIsSumOfPacks() {
        int price = RANDOM.nextInt(MAX_PRICE);
        int quantity = RANDOM.nextInt(MAX_QUANTITY);
        Flower rose = new Rose();
        rose.setPrice(price);
        bucket.add(new FlowerPack(rose, quantity));

        Flower tulip = new Tulip();
        tulip.setPrice(7);
        bucket.add(new FlowerPack(tulip, 3));

        assertEquals(price * quantity + 21, bucket.getPrice(), 1e-9);
    }

    @Test
    void packKeepsItsOwnCopyOfTheFlower() {
        Flower rose = new Rose();
        rose.setPrice(10);
        FlowerPack pack = new FlowerPack(rose, 5);
        rose.setPrice(1000);
        assertEquals(50, pack.getPrice());
    }

    @Test
    void negativeQuantityIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new FlowerPack(new Rose(), -1));
    }

    @Test
    void storeSearchesBySpecification() {
        Store store = new Store();
        Flower redRose = new Rose();
        redRose.setColor(FlowerColor.RED);
        redRose.setPrice(30);
        Flower whiteRose = new Rose();
        whiteRose.setColor(FlowerColor.WHITE);
        whiteRose.setPrice(20);
        Flower chamomile = new Chamomile();
        chamomile.setColor(FlowerColor.WHITE);
        chamomile.setPrice(5);
        store.add(redRose);
        store.add(whiteRose);
        store.add(chamomile);

        assertEquals(2, store.search(new FlowerSpec(FlowerType.ROSE, null, null)).size());
        assertEquals(2, store.search(new FlowerSpec(null, FlowerColor.WHITE, null)).size());
        List<Flower> cheapWhite = store.search(new FlowerSpec(null, FlowerColor.WHITE, 10.0));
        assertEquals(1, cheapWhite.size());
        assertEquals(FlowerType.CHAMOMILE, cheapWhite.get(0).getFlowerType());
        assertEquals(3, store.search(new FlowerSpec(null, null, null)).size());
    }
}
