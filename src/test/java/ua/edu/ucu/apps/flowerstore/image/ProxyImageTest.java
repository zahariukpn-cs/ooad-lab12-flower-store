package ua.edu.ucu.apps.flowerstore.image;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class ProxyImageTest {
    @TempDir
    Path dir;
    private Path file;

    @BeforeEach
    void init() throws IOException {
        file = Files.write(dir.resolve("bouquet.png"), new byte[1234]);
        RealImage.resetLoadCount();
    }

    @Test
    void creatingProxyLoadsNothing() {
        MyImage image = new ProxyImage(file);
        assertEquals(0, RealImage.loadCount());
        assertTrue(image instanceof ProxyImage);
    }

    @Test
    void firstDisplayLoadsOnceAndShowsTheSameAsRealImage() {
        MyImage image = new ProxyImage(file);
        String shown = image.display();
        assertEquals(1, RealImage.loadCount());
        assertEquals("Displaying bouquet.png (1234 bytes)", shown);
    }

    @Test
    void secondDisplayDoesNotLoadAgain() {
        MyImage image = new ProxyImage(file);
        image.display();
        image.display();
        image.display();
        assertEquals(1, RealImage.loadCount());
    }

    @Test
    void secondDisplayIsFast() {
        MyImage image = new ProxyImage(file);
        image.display();
        long start = System.nanoTime();
        image.display();
        long ms = (System.nanoTime() - start) / 1_000_000;
        assertTrue(ms < 100, "second display took " + ms + " ms");
    }
}
