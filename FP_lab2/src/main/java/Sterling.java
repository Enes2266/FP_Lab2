public class Sterling {

    private int value;



    public Sterling(int value) {

        this.value = value;

    }

    public int getValue() {
        return value;

    }


    public void multiplyBy(int x) {

       this.value = value * x ;

    }

    public Sterling addToValue(Sterling s) {

       Sterling amount = new Sterling(this.value + s.getValue());
       return amount;
    }
}
