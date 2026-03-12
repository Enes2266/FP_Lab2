import org.junit.Test;

import static org.junit.Assert.*;

public class PortfolioTest {

    @Test
    public void testTotalValue() {
        Portfolio p = new Portfolio();

        p.addShareHolding(new ShareHolding("Amazon", 100, 100));
        p.addShareHolding(new ShareHolding("Facebook", 250, 50));
        p.addShareHolding(new ShareHolding("Google", 500, 20));

        assertEquals(32500, p.getTotalValue());
    }

}