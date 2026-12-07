package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/**
 * Base decorator. TODO: keep the wrapped item and forward to it; let subclasses add their own
 * price and description (see the diagram in the README).
 */
public abstract class ItemDecorator implements Item {

    protected ItemDecorator(Item item) {
        // TODO
    }
}
