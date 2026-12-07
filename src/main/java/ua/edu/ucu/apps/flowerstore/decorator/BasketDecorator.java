package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** TODO: see the price in the README. */
public class BasketDecorator extends ItemDecorator {
    public BasketDecorator(Item item) {
        super(item);
    }

    @Override
    public double getPrice() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public String getDescription() {
        throw new UnsupportedOperationException("TODO");
    }
}
