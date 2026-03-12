public class ShareHolding {

    private String companyName;
    private int pricePerShare;       // in pennies
    private int numberHeld;

    public ShareHolding(String shareName, int pricePerShare, int numberHeld) {

        this.companyName = shareName;
        this.pricePerShare = pricePerShare;
        this.numberHeld = numberHeld;

    }

    public String getcompanyName() {

        return companyName;

    }

    public int getpricePerShare() {

        return pricePerShare;

    }

    public int getnumberHeld() {

        return numberHeld;

    }

    public void setPricePerShare(int pricePerShare) {
        this.pricePerShare = pricePerShare;
    }

    public void setNumberHeld(int numberHeld) {
        this.numberHeld = numberHeld;
    }

    public int getValue() {

        int Value = pricePerShare * numberHeld;
       System.out.println("holding value of " + companyName + "is " + Value );
        return Value;


    }

}
