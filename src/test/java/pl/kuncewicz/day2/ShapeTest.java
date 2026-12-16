package pl.kuncewicz.day2;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

public class ShapeTest {

    @Test
    void circleAreaIsPiForRadiusOne() {
        Shape circle = new Circle(1);

        assertThat(circle.area()).isCloseTo(Math.PI, within(0.0001));
    }

    @Test
    void rectangleAreaIsTwelveForThreeAndFour() {
        Shape rectangle = new Rectangle(3, 4);

        assertThat(rectangle.area()).isEqualTo(12.0);
    }

    @Test
    void rectanglePerimeterIsFourteenForThreeAndFour() {
        Shape rectangle = new Rectangle(3, 4);

        assertThat(rectangle.perimeter()).isEqualTo(14.0);
    }
}
