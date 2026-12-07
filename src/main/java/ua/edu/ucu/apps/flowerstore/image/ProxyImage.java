package ua.edu.ucu.apps.flowerstore.image;

import java.nio.file.Path;

/** TODO: a virtual proxy for RealImage: load the real image on the first display, and only once. */
public class ProxyImage implements MyImage {

    public ProxyImage(Path path) {
        // TODO
    }

    @Override
    public String display() {
        throw new UnsupportedOperationException("TODO");
    }
}
