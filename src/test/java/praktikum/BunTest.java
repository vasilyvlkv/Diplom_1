package praktikum;

import jdk.jfr.Description;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class BunTest {

    @Parameterized.Parameter
    public String name;
    @Parameterized.Parameter(1)
    public float price;

    private Bun bun;

    private static final float DELTA = 0.001f;

    @Before
    public void setUp() {
        bun = new Bun(name, price);
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"fluorescent bun", 988.0f},
                {"crater bun", 1255.0f}
        });
    }

    @Test
    @Description("Проверка названия булочки")
    public void checkBunNameTest() {
        assertEquals("Название булочки должно совпадать", name, bun.getName());
    }

    @Test
    @Description("Проверка цены булочки")
    public void checkBunPriceTest() {
        assertEquals("Цена булочки должна совпадать", price, bun.getPrice(), DELTA);
    }
}
