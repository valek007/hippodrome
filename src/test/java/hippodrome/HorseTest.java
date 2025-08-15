package hippodrome;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.MockedStatic;
import org.mockito.Mockito;

class HorseTest {

    @Test
    void constructorThrowsIllegalArgumentExceptionWhenNameIsNull() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Horse(null, 2.0, 10.0));
        assertEquals("Name cannot be null.", exception.getMessage());
    }

    @ParameterizedTest
    @NullSource
    @EmptySource
    @ValueSource(strings = {" ", "\t", "\n", "  \t  "})
    void constructorThrowsIllegalArgumentExceptionWhenNameIsBlank(String name) {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Horse(name, 2.0, 10.0));
        assertEquals("Name cannot be blank.", exception.getMessage());
    }

    @Test
    void constructorThrowsIllegalArgumentExceptionWhenSpeedIsNegative() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Horse("Lightning", -2.0, 10.0));
        assertEquals("Speed cannot be negative.", exception.getMessage());
    }

    @Test
    void constructorThrowsIllegalArgumentExceptionWhenDistanceIsNegative() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Horse("Lightning", 2.0, -10.0));
        assertEquals("Distance cannot be negative.", exception.getMessage());
    }

    @Test
    void getNameReturnsNamePassedToConstructor() {
        Horse horse = new Horse("Lightning", 2.0, 10.0);
        assertEquals("Lightning", horse.getName());
    }

    @Test
    void getSpeedReturnsSpeedPassedToConstructor() {
        Horse horse = new Horse("Lightning", 2.0, 10.0);
        assertEquals(2.0, horse.getSpeed());
    }

    @Test
    void getDistanceReturnsDistancePassedToConstructor() {
        Horse horse = new Horse("Lightning", 2.0, 10.0);
        assertEquals(10.0, horse.getDistance());
    }

    @Test
    void getDistanceReturnsZeroForTwoParameterConstructor() {
        Horse horse = new Horse("Lightning", 2.0);
        assertEquals(0.0, horse.getDistance());
    }

    @Test
    void moveCallsGetRandomDoubleWithCorrectParameters() {
        try (MockedStatic<Horse> mockedStatic = Mockito.mockStatic(Horse.class)) {
            Horse horse = new Horse("Lightning", 2.0, 10.0);
            horse.move();
            mockedStatic.verify(() -> Horse.getRandomDouble(0.2, 0.9));
        }
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.3, 0.5, 0.7})
    void moveUpdatesDistanceCorrectly(double randomValue) {
        try (MockedStatic<Horse> mockedStatic = Mockito.mockStatic(Horse.class)) {
            mockedStatic.when(() -> Horse.getRandomDouble(0.2, 0.9)).thenReturn(randomValue);
            Horse horse = new Horse("Lightning", 2.0, 10.0);
            horse.move();
            double expectedDistance = 10.0 + 2.0 * randomValue;
            assertEquals(expectedDistance, horse.getDistance());
        }
    }
}
