package mobile_n_sim;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;



@Entity
public class Mobile {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int sid;
private String brand;
private String color;
private double cost;
private String ram;
@OneToMany(fetch=FetchType.EAGER)
List<Sim>sims;
public Mobile() {
	super();
}
public Mobile(int sid, String brand, String color, String ram) {
	super();
	this.sid = sid;
	this.brand = brand;
	this.color = color;
	this.ram = ram;
}
public int getSid() {
	return sid;
}
public void setSid(int sid) {
	this.sid = sid;
}
public String getBrand() {
	return brand;
}
public void setBrand(String brand) {
	this.brand = brand;
}
public String getColor() {
	return color;
}
public void setColor(String color) {
	this.color = color;
}
public Mobile(double cost) {
	super();
	this.cost = cost;
}
public String getRam() {
	return ram;
}
public void setRam(String ram) {
	this.ram = ram;
}
public List<Sim> getSims() {
	return sims;
}
public void setSims(List<Sim> sims) {
	this.sims = sims;
}
public double getCost() {
	return cost;
}
public void setCost(double cost) {
	this.cost = cost;
}


}
