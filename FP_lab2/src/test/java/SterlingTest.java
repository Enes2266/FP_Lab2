import org.junit.Test;

import static org.junit.Assert.*;

public class SterlingTest {

    @Test
    public void multiplyByTest() {

        Sterling pounds = new Sterling(2);

        pounds.multiplyBy(4);

        assertEquals(8, pounds.getValue());

    }

    @Test
    public void addToValueTest() {

       Sterling s1 = new Sterling(4);

       Sterling s2 = new Sterling(6);

        Sterling amount = s1.addToValue(s2) ;

        assertEquals(10, amount.getValue());



    }

}