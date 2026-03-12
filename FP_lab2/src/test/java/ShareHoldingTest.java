import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class ShareHoldingTest {

    private ShareHolding holding;

    @Before
    public void setUp() {
        holding = new ShareHolding("Amazon", 100, 100);
    }

    @Test
    public void testInitialValueCalculation() {
        assertEquals(10000, holding.getValue());
    }

    @Test
    public void testChangePriceUpdatesValue() {
        holding.setPricePerShare(200);
        assertEquals(20000, holding.getValue());
    }

    @Test
    public void testChangeNumberHeldUpdatesValue() {
        holding.setNumberHeld(50);
        assertEquals(5000, holding.getValue());
    }
}
