/*
 * Doctor.java 
 * Doktor sınıfı tanımlandı
 * proje 2 
 * Osman Talha Üzmez / osmantalha.uzmez@stu.fsm.edu.tr
 */

// Holds information about a doctor
public class Doctor{
	private String name;
	
	//Default constructor
	public Doctor() {
		name = "";
	}
	
	//Constructor with name
	public Doctor(String name) {
		this.name = name;
	}
	
	//Getters and setters
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
}
