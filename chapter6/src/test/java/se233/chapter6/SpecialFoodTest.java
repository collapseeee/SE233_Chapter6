package se233.chapter6;

import javafx.geometry.Point2D;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import se233.chapter6.model.SpecialFood;

import static org.junit.jupiter.api.Assertions.*;

public class SpecialFoodTest {
    private SpecialFood specialFood;
    @BeforeEach
    public void setUp() {
        specialFood = new SpecialFood(new Point2D(0,0));
    }
    @Test
    public void respawn_shouldBeOnNewPosition() {
        specialFood.respawn();
        assertNotSame(specialFood.getPosition(), new Point2D(0,0));
    }

}
