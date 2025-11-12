/*
 * Clinic.java 
 * Klinik sınıfı tanımlandı
 * proje 2 
 * Osman Talha Üzmez / osmantalha.uzmez@stu.fsm.edu.tr
 */

import java.text.SimpleDateFormat;
import java.util.Date;
//Holds every clinics information
public class Clinic{
		private String name;
		private Doctor[] doctors;
		private int doctorCount;
		private int maxDoctor;
		private Appointment[] appointments;
		
		//Default constructor
		public Clinic() {
			name = "";
			doctorCount = 0;
			maxDoctor = 0;
		}
		
		//Constructor with name and maximum doctor size in this clinic
		public Clinic(String name, int maxDoctor) {
			this.name = name;
			this.maxDoctor = maxDoctor;
			doctorCount = 0;
			doctors = new Doctor[maxDoctor];
			appointments = new Appointment[9 * maxDoctor];
		}
		
		//Getters and setters
		public String getName() {
			return name;
		}
		
		public void setName(String name) {
			this.name = name;
		}
		
		public Doctor getDoctor(int i) {
			return doctors[i];
		}
		
		public Doctor getDoctor(Doctor d) {
			for(int i = 0; i < doctorCount; i++) {
				if(doctors[i].getName() == d.getName())
					return doctors[i];
			}
			
			return null;
		}
		
		public Doctor[] getDoctors() {
			return doctors;
		}
		
		//To add a doctor if clinic has room
		public void addDoctor(Doctor d) {
			if(doctorCount < maxDoctor) {
				doctors[doctorCount] = d;
				doctorCount++;
			}else {
				//Throw error
			}
		}
		
		//for creating empty appointments at the beginning
		public void createAppointments() throws Exception {
			for(int i = 0; i < doctorCount; i++) {
				Date date = new Date();
				for(int j = 0; j < 9; j++) {
					//We hold date with time and make 3 days and 3 appointments a day
					String pattern = "yyyy-MM-dd HH:mm:ss";
					SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
					
					if(j < 3) {
						if(j == 0)
							date = simpleDateFormat.parse("2022-01-21 10:00:00");
						else {
							date = new Date(date.getTime() + 3600*1000);
						}
					}else if(j < 6) {
						if(j == 3)
							date = simpleDateFormat.parse("2022-01-22 10:00:00");
						else {
							date = new Date(date.getTime() + 3600*1000);
						}
					}else if(j <= 9) {
						if(j == 6)
							date = simpleDateFormat.parse("2022-01-23 10:00:00");
						else {
							date = new Date(date.getTime() + 3600*1000);
						}
					}
					appointments[j + (i * 9)] = new Appointment(date, doctors[i]);
				}
			}
		}
		
		//Makes an appointment for the given patient with the selected date, and doctor
		public void makeAppointment(Date date, Patient patient, Doctor doctor, Date today) {
			for(int i = 0; i < appointments.length; i++) {
				if(appointments[i].getDate().equals(date) && appointments[i].getDoctor().getName().equals(doctor.getName())) {
					appointments[i].setPatient(patient);
					if(date.before(today))
						appointments[i].setStatus(1);
					else
						appointments[i].setStatus(0);
				}
			}
		}
		
		public Appointment[] getAppointments() {
			return appointments;
		}
	}