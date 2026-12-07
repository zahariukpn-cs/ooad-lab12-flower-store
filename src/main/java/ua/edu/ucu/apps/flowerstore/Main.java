package ua.edu.ucu.apps.flowerstore;

import java.nio.file.Path;
import ua.edu.ucu.apps.flowerstore.decorator.BasketDecorator;
import ua.edu.ucu.apps.flowerstore.decorator.PaperDecorator;
import ua.edu.ucu.apps.flowerstore.decorator.RibbonDecorator;
import ua.edu.ucu.apps.flowerstore.flower.Flower;
import ua.edu.ucu.apps.flowerstore.flower.FlowerColor;
import ua.edu.ucu.apps.flowerstore.flower.Rose;
import ua.edu.ucu.apps.flowerstore.image.MyImage;
import ua.edu.ucu.apps.flowerstore.image.ProxyImage;
import ua.edu.ucu.apps.flowerstore.store.FlowerBucket;
import ua.edu.ucu.apps.flowerstore.store.FlowerPack;
import ua.edu.ucu.apps.flowerstore.store.Item;
import ua.edu.ucu.apps.flowerstore.user.User;

/** A small demo, run by {@code docker compose up} or {@code java -jar target/flower-store-1.0.0.jar}. */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        Flower rose = new Rose();
        rose.setColor(FlowerColor.RED);
        rose.setPrice(25);

        FlowerBucket bucket = new FlowerBucket();
        bucket.add(new FlowerPack(rose, 11));

        Item gift = new RibbonDecorator(new BasketDecorator(new PaperDecorator(bucket)));
        System.out.printf("%s: %.2f UAH%n", gift.getDescription(), gift.getPrice());

        User customer = User.builder().name("Solomiia").age(19).occupation("student").build();
        System.out.println("Customer: " + customer.getName());

        MyImage photo = new ProxyImage(Path.of(args.length > 0 ? args[0] : "images/bouquet.png"));
        System.out.println("Proxy created, nothing loaded yet");
        System.out.println(photo.display());
    }
}
