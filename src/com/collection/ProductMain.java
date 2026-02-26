package com.collection;

class Manufacturer {

	private String manufacturerId;
	private String manufacturerName;

	public Manufacturer() {
		super();
	}

	public Manufacturer(String manufacturerId, String manufacturerName) {
		super();
		this.manufacturerId = manufacturerId;
		this.manufacturerName = manufacturerName;
	}

	public String getManufacturerId() {
		return manufacturerId;
	}

	public void setManufacturerId(String manufacturerId) {
		this.manufacturerId = manufacturerId;
	}

	public String getManufacturerName() {
		return manufacturerName;
	}

	public void setManufacturerName(String manufacturerName) {
		this.manufacturerName = manufacturerName;
	}

	@Override
	public String toString() {
		return "Manufacturer [manufacturerId=" + manufacturerId + ", manufacturerName=" + manufacturerName + "]";
	}

}

class Product {

	private String productId;
	private String productName;
	private Manufacturer manufacturer;

	public Product() {
		super();
	}

	public Product(String productId, String productName) {
		super();
		this.productId = productId;
		this.productName = productName;
		this.manufacturer = new Manufacturer();
	}

	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public Manufacturer getManufacturer() {
		return manufacturer;
	}

	public void setManufacturer(Manufacturer manufacturer) {
		this.manufacturer = manufacturer;
	}

	@Override
	public String toString() {
		return "Product [productId=" + productId + ", productName=" + productName + ", manufacturer=" + manufacturer
				+ "]";
	}

}

public class ProductMain {

	public static void main(String[] args) {

		Product p = new Product("P101", "Soap");

		System.out.println(p);

		p = new Product("P101", "Soap");

		System.out.println(p);

	}

}
