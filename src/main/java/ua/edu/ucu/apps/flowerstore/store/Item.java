package ua.edu.ucu.apps.flowerstore.store;

/** Anything that can be sold: a bucket, or a bucket wrapped in decorations. */
public interface Item {
    String getDescription();

    double getPrice();
}
