package praktikum;

import jdk.jfr.Description;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import java.util.Random;
import static org.junit.Assert.*;
import static org.mockito.Mockito.when;
import static org.mockito.MockitoAnnotations.openMocks;
import static praktikum.IngredientType.*;

public class BurgerTest {
    @Mock
    private Bun bun;

    @Mock
    private Ingredient mockSauce;

    @Mock
    private Ingredient mockFilling;

    Burger burger;

    float bunPrice = 1000.0f;
    float saucePrice = 1500.0f;
    float fillingPrice = 2000.0f;

    private static final float DELTA = 0.001f;
    private static final String DEFAULT_BUN = "Star bun";
    private static final String DEFAULT_SAUCE = "Star gravy";
    private static final String DEFAULT_FILLING = "Star cutlet";
    private static final String REGULAR_BURGER_RECEIPT_TEMPLATE =
            "(==== %s ====)\r\n" +
            "= %s %s =\r\n" +
            "= %s %s =\r\n" +
            "(==== %s ====)\r\n" +
            "\r\nPrice: %f\r\n";

    @Before
    public void setUp() {
        openMocks(this);
        when(bun.getName()).thenReturn(DEFAULT_BUN);
        when(bun.getPrice()).thenReturn(bunPrice);
        when(mockSauce.getType()).thenReturn(SAUCE);
        when(mockSauce.getName()).thenReturn(DEFAULT_SAUCE);
        when(mockSauce.getPrice()).thenReturn(saucePrice);
        when(mockFilling.getType()).thenReturn(FILLING);
        when(mockFilling.getName()).thenReturn(DEFAULT_FILLING);
        when(mockFilling.getPrice()).thenReturn(fillingPrice);
        burger = new Burger();
        burger.setBuns(bun);
    }

    @Test
    @Description("Проверка выбранной булочки")
    public void validateBunTest() {
        Bun customBun = new Database().availableBuns().get(new Random().nextInt(3));
        burger.setBuns(customBun);
        assertEquals("Не та булочка", customBun, burger.bun);
    }

    @Test
    @Description("Проверка изменения цены")
    public void checkPriceTest() {
        burger.addIngredient(mockSauce);
        float expectedPrice = (bunPrice * 2) + saucePrice;
        assertEquals("Стоимость бургера посчитана неправильно", expectedPrice, burger.getPrice(), DELTA);
    }

    @Test
    @Description("Проверка стоимости пустого бургера, только булочка")
    public void checkEmptyBurgerPriceTest() {
        burger.addIngredient(mockSauce);
        burger.removeIngredient(0);
        float expectedPrice = bunPrice * 2;
        assertEquals("Стоимость пустого бургера посчитана неправильно", expectedPrice, burger.getPrice(), DELTA);
    }

    @Test
    @Description("Проверка изменения порядка ингредиентов")
    public void checkIngredientMovingTest() {
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.moveIngredient(0, 1);
        assertTrue("Ингредиенты в неправильном порядке",
                burger.ingredients.get(0).equals(mockFilling) && burger.ingredients.get(1).equals(mockSauce));
    }

    @Test
    @Description("Проверка стоимости тройного бургера")
    public void checkTripleBurgerPriceTest() {
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        burger.addIngredient(mockSauce);
        burger.addIngredient(mockFilling);
        float expectedPrice = bunPrice * 2 + saucePrice * 3 + fillingPrice * 3;
        assertEquals("Стоимость тройного бургера посчитана неправильно", expectedPrice, burger.getPrice(), DELTA);
    }

    @Test
    @Description("Проверка чека за обычный бургер")
    public void checkRegularBurgerReceiptTest() {
        burger.addIngredient(mockFilling);
        burger.addIngredient(mockSauce);
        String expectedReceipt = String.format(REGULAR_BURGER_RECEIPT_TEMPLATE,
                burger.bun.getName(),
                burger.ingredients.get(0).getType().toString().toLowerCase(),
                burger.ingredients.get(0).getName(),
                burger.ingredients.get(1).getType().toString().toLowerCase(),
                burger.ingredients.get(1).getName(),
                burger.bun.getName(),
                burger.getPrice());
        assertEquals("Чек не такой, как должен быть", expectedReceipt, burger.getReceipt());
    }
}
