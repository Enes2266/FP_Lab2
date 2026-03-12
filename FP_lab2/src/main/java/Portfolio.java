import java.util.HashMap;

public class Portfolio {
    private HashMap<String, ShareHolding> companyValue;

 public Portfolio() {

     companyValue = new HashMap<String, ShareHolding>();

 }

    public void addShareHolding(ShareHolding shareHolding) {

     String companyName = shareHolding.getcompanyName();
     this.companyValue.put(companyName, shareHolding);

    }

    public ShareHolding getshareHoldingByName(String name) {

       return this.companyValue.get(name);

    }

    public int getTotalValue() {
        int total = 0;

        for (ShareHolding holding : companyValue.values()) {
            total += holding.getValue();
        }

        return total;
    }

}



