/*
 * Patient.java 
 * Hasta sınıfı tanımlandı
 * proje 2 
 * Osman Talha Üzmez / osmantalha.uzmez@stu.fsm.edu.tr
 */

//Holds information about patient
public class Patient{
		private String name;
		private String surname;
		private String gender;
		private int age;
		
		//Default constructor
		public Patient() {
			name = "";
			surname = "";
			gender = "";
			age = -1;
		}
		
		//Constructor with all informations
		public Patient(String name, String surname, String gender, int age) {
			this.name = name;
			this.surname = surname;
			this.gender = gender;
			this.age = age;
		}
		
		//Getters and setters
		public String getName() {
			return name;
		}
		
		public String getSurname() {
			return surname;
		}
		
		public String getGender() {
			return gender;
		}
		
		public int getAge() {
			return age;
		}
		
		public void setName(String name) {
			this.name = name;
		}
		
		public void setSurname(String surname) {
			this.surname = surname;
		}
		
		public void setGender(String gender) {
			this.gender = gender;
		}
		
		public void setAge(int age) {
			this.age = age;
		}
		
		//Comparision override
		@Override
	    public boolean equals(Object o) {
	        // If the object is compared with itself then return true 
	        if (o == this) {
	            return true;
	        }
	 
	        if (!(o instanceof Patient)) {
	            return false;
	        }
	         
	        Patient p = (Patient) o;
	         
	        // Compare the data members and return accordingly
	        return this.age == p.age && this.gender.equals(p.gender) && this.name.equals(p.name) && this.surname.equals(p.surname);
	    }
	}
