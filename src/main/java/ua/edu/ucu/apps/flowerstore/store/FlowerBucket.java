package ua.edu.ucu.apps.flowerstore.store;

import java.util.List;

/**
 * A bucket of packs. TODO: implement. How should getPrice() get the price of each pack
 * without breaking the Law of Demeter?
 */
public class FlowerBucket implements Item {

    public void add(FlowerPack pack) {
        throw new UnsupportedOperationException("TODO");
    }

    public List<FlowerPack> getPacks() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public double getPrice() {
        throw new UnsupportedOperationException("TODO");
    }

    @Override
    public String getDescription() {
        return "Flower bucket";
    }
}
