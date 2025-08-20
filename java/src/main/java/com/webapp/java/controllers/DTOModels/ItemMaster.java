package com.webapp.java.controllers.DTOModels;


public class ItemMaster {
    
    private int id;
	private String itemName;
    private float mrp;
    private float ourPrice;
    private float savePrice;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getItemName() {
		return itemName;
	}
	public void setItemName(String itemName) {
		this.itemName = itemName;
	}
	public float getMrp() {
		return mrp;
	}
	public void setMrp(float mrp) {
		this.mrp = mrp;
	}
	public float getOurPrice() {
		return ourPrice;
	}
	public void setOurPrice(float ourPrice) {
		this.ourPrice = ourPrice;
	}
	public float getSavePrice() {
		return savePrice;
	}
	public void setSavePrice(float savePrice) {
		this.savePrice = savePrice;
	}
   
}
