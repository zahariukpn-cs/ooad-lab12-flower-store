package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** TODO: see the price in the README. */
public class PaperDecorator extends ItemDecorator {
    public PaperDecorator(Item item) {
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
