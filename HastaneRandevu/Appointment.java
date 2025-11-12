
/*
 * Appointment.java 
 * Randevu sınıfı tanımlandı
 * proje 2 
 * Osman Talha Üzmez / osmantalha.uzmez@stu.fsm.edu.tr
 */

import java.util.Date;
//Holds information about an appointment
public class Appointment{
		private Date date;
		private Doctor doctor;
		private Patient patient;
		private int status; //0->Waiting, 1->Completed, 2->Canceled, 3->Empty
		
		//Constructor with date and doctor since we need to create empty appointments first
		public Appointment(Date date, Doctor doctor) {
			this.date = date;
			this.doctor = doctor;
			this.patient = new Patient();
			this.status = 3;
		}
		
		//Getters and setters for all variables
		public Date getDate() {
			return date;
		}
		
		public Doctor getDoctor() {
			return doctor;
		}
		
		public Patient getPatient() {
			return patient;
		}
		
		public int getStatus() {
			return status;
		}
		
		public void setDate(Date date) {
			this.date = date;
		}
		
		public void setDoctor(Doctor doctor) {
			this.doctor = doctor;
		}
		
		public void setPatient(Patient patient) {
			this.patient = patient;
		}
		
		public void setStatus(int status) {
			this.status = status;
		}
	}
