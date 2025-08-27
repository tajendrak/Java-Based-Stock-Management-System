package main;

public class TV extends Product {
	private String screenType;
    private String resolution;
    private double displaySize;
    
    public TV(int itemNum, String name, int quantityAvail, double price,
            String screenType, String resolution, double displaySize) {
      super(name,price,quantityAvail,itemNum,true);
      this.screenType = screenType;
      this.resolution = resolution;
      this.displaySize = displaySize;
  }
    
    public TV(String productId, String productName, int stock, double price, int screenSize) {
		// TODO Auto-generated constructor stub
	}

	public String getScreenType() {
        return screenType;
    }
    
    public String getResolution() {
        return resolution;
    }
    
    public double getDisplaySize() {
        return displaySize;
    }
    
    public void setScreenType(String screenType) {
        this.screenType = screenType;
    }
    
    public void setResolution(String resolution) {
        this.resolution = resolution;
    }
    
    public void setDisplaySize(double displaySize) {
        this.displaySize = displaySize;
    }
    
    @Override
    public String toString() {
        return "Item number           : " + getItemNum() +
               "\nProduct name        : " + getName() +
               "\nScreen type         : " + screenType +
               "\nResolution          : " + resolution +
               "\nDisplay size        : " + displaySize +
               "\nQuantity available  : " + getQuantity() +
               "\nPrice (RM)          : " + getPrice() +
               "\nInventory value (RM): " + getInventoryValue() +
               "\nProduct status      : " + (getStatus() ? "Active" : "Discontinued");
    }
    
   
}

