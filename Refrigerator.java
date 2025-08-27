package main;
public class Refrigerator extends Product{
	
	private String doorDesign;
    private String color;
    private double capacity;
    
    public Refrigerator(int itemNum, String name, int quantityAvail, double price,
            String doorDesign, String color, double capacity) {
            super(name,price,quantityAvail,itemNum,true);
            this.doorDesign = doorDesign;
            this.color = color;
            this.capacity = capacity;
    }
    
    public Refrigerator(String productId, String productName, int stock, double price, double capacity2) {
		// TODO Auto-generated constructor stub
	}

	public String getDoorDesign() {
        return doorDesign;
    }
    
    public String getColor() {
        return color;
    }
    
    public double getCapacity() {
        return capacity;
    }
    
    public void setDoorDesign(String doorDesign) {
        this.doorDesign = doorDesign;
    }
	
    public void setColor(String color) {
        this.color = color;
    }
    
    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }
	@Override
	public String toString() {
        return "Item number           : " + getItemNum() +
               "\nProduct name        : " + getName() +
               "\nDoor design         : " + doorDesign +
               "\nColor               : " + color +
               "\nCapacity (in Litres): " + capacity +
               "\nQuantity available  : " + getQuantity() +
               "\nPrice (RM)          : " + getPrice() +
               "\nInventory value (RM): " + getInventoryValue() +
               "\nProduct status      : " + (getStatus() ? "Active" : "Discontinued");
    }

}
