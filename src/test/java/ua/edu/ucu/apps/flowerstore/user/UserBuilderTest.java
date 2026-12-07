package ua.edu.ucu.apps.flowerstore.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class UserBuilderTest {

    @Test
    void buildsWithAllFields() {
        User u = User.builder()
                .name("Taras").age(20).gender(Gender.MALE).weight(70.5).height(180)
                .occupation("student").occupation("barista")
                .build();
        assertEquals("Taras", u.getName());
        assertEquals(20, u.getAge());
        assertEquals(Gender.MALE, u.getGender());
        assertEquals(70.5, u.getWeight());
        assertEquals(180, u.getHeight());
        assertEquals(List.of("student", "barista"), u.getOccupations());
    }

    @Test
    void optionalFieldsHaveDefaults() {
        User u = User.builder().name("Olena").build();
        assertEquals(0, u.getAge());
        assertNull(u.getGender());
        assertEquals(List.of(), u.getOccupations());
    }

    @Test
    void nameIsRequired() {
        assertThrows(IllegalStateException.class, () -> User.builder().age(30).build());
    }

    @Test
    void negativeAgeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> User.builder().age(-1));
    }

    @Test
    void userIsImmutable() {
        User u = User.builder().name("Ira").occupation("artist").build();
        assertThrows(UnsupportedOperationException.class, () -> u.getOccupations().add("x"));
        boolean noSetters = Arrays.stream(User.class.getMethods()).noneMatch(m -> m.getName().startsWith("set"));
        boolean noPublicConstructors = Arrays.stream(User.class.getDeclaredConstructors())
                .noneMatch(c -> Modifier.isPublic(c.getModifiers()));
        assertEquals(true, noSetters, "User must have no setters");
        assertEquals(true, noPublicConstructors, "use the builder, not constructors");
    }
}
