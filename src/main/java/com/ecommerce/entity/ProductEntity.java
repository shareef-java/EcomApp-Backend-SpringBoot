package com.ecommerce.entity;





import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ProductEntity {
	@Id
	int pid;
	String pname;
	@Column(length=1000)
	String pimage;
	int pqty;
	int pprice;
	public ProductEntity() {
	}
	public ProductEntity(int pid, String pname, String pimage, int pqty, int pprice) {
		this.pid = pid;
		this.pname = pname;
		this.pimage = pimage;
		this.pqty = pqty;
		this.pprice = pprice;
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public String getPname() {
		return pname;
	}
	public void setPname(String pname) {
		this.pname = pname;
	}
	public String getPimage() {
		return pimage;
	}
	public void setPimage(String pimage) {
		this.pimage = pimage;
	}
	public int getPqty() {
		return pqty;
	}
	public void setPqty(int pqty) {
		this.pqty = pqty;
	}
	public int getPprice() {
		return pprice;
	}
	public void setPprice(int pprice) {
		this.pprice = pprice;
	}
	
	

}
