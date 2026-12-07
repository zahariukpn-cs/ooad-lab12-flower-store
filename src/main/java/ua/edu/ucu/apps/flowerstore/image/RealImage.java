package ua.edu.ucu.apps.flowerstore.image;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * A heavy image: the whole file is read into memory in the constructor.
 * DO NOT CHANGE THIS CLASS. {@link #loadCount()} lets the tests see how many times a file was loaded.
 */
public class RealImage implements MyImage {
    private static final AtomicInteger LOADS = new AtomicInteger();

    private final Path path;
    private final byte[] bytes;

    public RealImage(Path path) {
        this.path = path;
        try {
            this.bytes = Files.readAllBytes(path);
            Thread.sleep(200); // decoding a big picture is slow
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(e);
        }
        LOADS.incrementAndGet();
    }

    @Override
    public String display() {
        return "Displaying " + path.getFileName() + " (" + bytes.length + " bytes)";
    }

    public static int loadCount() {
        return LOADS.get();
    }

    public static void resetLoadCount() {
        LOADS.set(0);
    }
}
