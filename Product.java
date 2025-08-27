package main;

public abstract class Product {
	 String name;
	 double price ;
	 int quantityAvail ;
	 int itemNum ;
	 boolean status;
	
	public Product() {
		this.name="Unknown";
		this.price=0.0;
		this.quantityAvail= 0;
		this.itemNum=0;
		this.status=true;
	}
	
	public Product(String name, double price, int quantityAvail, int itemNum, boolean status) {
		this.name=name;
		this.price=price;
		this.quantityAvail=quantityAvail;
		this.itemNum=itemNum;
		this.status=status;		
	}
	
	public String getName() {
		return name;
	}
	
	public double getPrice() {
		return price;
	}
	
	public int getQuantity() {
		return quantityAvail;
	}
	
	public int getItemNum() {
		return itemNum;
	}
	
	public boolean getStatus() {
		return status;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public void setPrice(double price) {
		this.price=price;
	}
	
	public void setQuantity(int quantityAvail) {
		this.quantityAvail=quantityAvail;
	}
	
	public void setItemNum(int itemNum) {
		this.itemNum =itemNum;
	}
	
	public void setActive(boolean active) {
		this.status=active;
	}
	
	public double getInventoryValue() {
		return price*quantityAvail;
	}
	
	public void addStock(int quantity) {
		if(getStatus()) {
			quantityAvail+=quantity;
		}
		else
			System.out.println("Cannot add stock. Product is discontinued.........");
	}
	
	public void deductStock(int quantity) {
		if(quantity<=quantityAvail) {
			quantityAvail-=quantity;
		}
		else {
			System.out.println("Not enough stock to deduct.........");
		}
	}
	
	public String toString() {
		return "Item Number :" + itemNum +
				"\nProduct name      : " + name +
	            "\nQuantity available: " + quantityAvail +
	            "\nPrice (RM)        : " + price +
	            "\nInventory value (RM): " + getInventoryValue() +
	            "\nProduct status    : " + (getStatus() ? "Active" : "Discontinued");
	}
}