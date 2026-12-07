# Flower Store: Decorator, Builder, Proxy (Lab 12, Java part)

A flower shop sells buckets of flowers. A bucket can be wrapped in paper, put in a basket or tied
with a ribbon, and every extra costs money. Customers have many optional fields, and the shop shows
photos that are expensive to load. Each of these problems has a pattern.

| Part | What you build | Pattern |
|---|---|---|
| 1 | `Flower`, `FlowerColor`, `FlowerPack`, `FlowerBucket`, `Store.search` | plain OOP, Law of Demeter |
| 2 | `ItemDecorator`, `PaperDecorator`, `BasketDecorator`, `RibbonDecorator` | **Decorator** |
| 3 | `User.builder()` | **Builder** |
| 4 | `ProxyImage` | **Proxy** |

Every class you need to change has `TODO` in it, and the tests in `src/test` say exactly what is
expected. The questions marked **Think about** are for exam preparation: nothing to submit, but expect
them at the middle exam.

**The lab is done when `mvn verify` is green locally and in GitHub Actions.**

## Getting started

1. Click **Use this template → Create a new repository** (public, your own account).
2. Clone it and open it in IntelliJ IDEA (or any IDE with Maven).
3. Run the tests. All of them fail at first: that is your to-do list.

| Command | What it does | Needs |
|---|---|---|
| `make test` | run the tests locally (`./mvnw verify`) | Java 21+ (Maven comes with `./mvnw`) |
| `make run` | build and run the demo locally | Java 21+ |
| `make docker-test` | run the tests in a container | Docker only |
| `make docker-run` | build the image (tests included) and run the demo | Docker only |
| `make clean` | remove `target/` and stop the containers | |

`make help` lists everything. On Windows without `make`, run the commands from the `Makefile`
by hand (`mvnw.cmd verify`, `docker compose run --rm test`).

## Part 1. Flowers, packs and a bucket

![Flowers, packs, bucket, store](docs/flowers.png)

1. `FlowerColor` keeps the hex code of each colour, and `toString()` returns it (`RED` → `"#FF0000"`).
   `Flower.getColor()` returns that code. **Think about:** why is an enum better than `setColor(String)`? What could a default setter
   with a `String` let through?
2. `Flower` has `sepalLength`, `color`, `price` and a `FlowerType` (`ROSE`, `CHAMOMILE`, `TULIP`).
   `Rose`, `Chamomile` and `Tulip` are ready. Setters reject a negative price and length and a
   `null` colour. The copy constructor makes an independent copy.
3. `FlowerPack(flower, quantity)` keeps **its own copy** of the flower; `getPrice()` = price × quantity.
4. `FlowerBucket` holds packs; `getPrice()` is the sum of the packs.
   **Think about** (Law of Demeter): should the bucket call `pack.getFlower().getPrice() * pack.getQuantity()`
   or `pack.getPrice()`? Why?
5. `Store.search(FlowerSpec)` returns the flowers that match a specification (`null` field = any).
   **Think about** (*Head First Object-Oriented Analysis and Design*, chapter 1): why is one
   `FlowerSpec` better than `search(type, color, maxPrice, ...)` with a growing list of parameters?

## Part 2. Decorator: paper, basket, ribbon

![Decorator](docs/decorator.png)

`FlowerBucket` is an `Item`. A decorator is also an `Item` and wraps another `Item`:

| Decorator | Adds to the price | Adds to the description |
|---|---|---|
| `PaperDecorator` | 13 | `wrapped in paper` |
| `BasketDecorator` | 4 | `in a basket` |
| `RibbonDecorator` | 40 | `with a ribbon` |

```java
Item gift = new RibbonDecorator(new BasketDecorator(new PaperDecorator(bucket)));
gift.getPrice();        // bucket + 13 + 4 + 40
gift.getDescription();  // "Flower bucket, wrapped in paper, in a basket, with a ribbon"
```

Put the common part (keeping the wrapped item, forwarding to it) into `ItemDecorator`, so that each
concrete decorator only says *what it adds*.

**Think about** (exam preparation, nothing to submit): why not subclasses `RibbonBucket`,
`PaperRibbonBucket`, …? What happens if you wrap paper twice?

## Part 3. Builder: a user without telescoping constructors

![Builder](docs/builder.png)

`User` has four constructors, and every new field would add more. Replace them with a builder:

```java
User user = User.builder()
        .name("Olena").age(20).gender(Gender.FEMALE)
        .occupation("student").occupation("barista")
        .build();
```

* `name` is required: `build()` without it throws `IllegalStateException`.
* `User` is immutable: no setters, no public constructors, `getOccupations()` cannot be modified.

**Think about** (exam preparation, nothing to submit): why is the class above called *bloated*? Look at Lombok's `@Builder`, `@Singular` and
`@SuperBuilder`: what code do they generate (decompile the class in IntelliJ)? When would you use
Lombok, and when write the builder by hand?

## Part 4. Proxy: load the photo only when it is shown

![Proxy](docs/proxy.png)

`RealImage` reads the whole file in its constructor and takes 200 ms. **Do not change it.**
Write `ProxyImage` with the same interface (`MyImage`) that creates the `RealImage` on the first
`display()` and reuses it afterwards. The tests count the loads with `RealImage.loadCount()`.

**Think about** (exam preparation, nothing to submit): this is a *virtual* proxy. What do a *protection* proxy and a *caching* proxy do?
Where does Spring or Hibernate create proxies for you?

## What to submit

The link to your repository goes into Moodle together with the Python project (`ooad-smart-docs`).
The last commit before the deadline is graded:

* all the tests pass in **GitHub Actions** (a green check on the last commit);
* you did not change the given tests or `RealImage` (you may add your own tests).
