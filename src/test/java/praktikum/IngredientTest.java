package praktikum;

import jdk.jfr.Description;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;
import static praktikum.IngredientType.*;

@RunWith(Parameterized.class)
public class IngredientTest {

    @Parameterized.Parameter()
    public IngredientType type;
    @Parameterized.Parameter(1)
    public String name;
    @Parameterized.Parameter(2)
    public float price;

    private Ingredient ingredient;

    private static final float DELTA = 0.001f;

    @Before
    public void setUp() {
        ingredient = new Ingredient(type, name, price);
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {SAUCE, "Spicy-X sauce", 90},
                {SAUCE, "Spase Sauce signature sauce", 80},
                {SAUCE, "Traditional galactic sauce", 15},
                {SAUCE, "Antarian Flatwalker Spiked Sauce", 88},
                {FILLING, "Meat of immortal mollusks Protostomia", 1337},
                {FILLING, "Beef meteorite (chop)", 3000},
                {FILLING, "Bio-cutlet from Martian magnolia", 424},
                {FILLING, "Fillet of the Fluorescent Tetraodontimform", 988},
                {FILLING, "Crispy Mineral Rings", 300},
                {FILLING, "Fruits of the Fallenian tree", 874},
                {FILLING, "Crystals of Martian alpha-saccharides", 762},
                {FILLING, "Mini-salad Exo-Plantago", 4400},
                {FILLING, "Cheese with asteroid mold", 4142}
        });
    }

    @Test
    @Description("Проверка типа ингредиента")
    public void checkIngredientTypeTest() {
        assertEquals("Тип ингредиента должен совпадать", type, ingredient.getType());
    }

    @Test
    @Description("Проверка названия ингредиента")
    public void checkIngredientNameTest() {
        assertEquals("Название ингредиента должно совпадать", name, ingredient.getName());
    }

    @Test
    @Description("Проверка цены ингредиента")
    public void checkIngredientPriceTest() {
        assertEquals("Цена ингредиента должна совпадать", price, ingredient.getPrice(), DELTA);
    }
}
