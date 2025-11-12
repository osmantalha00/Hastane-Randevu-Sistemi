/*
 * Hospital.java 
 * Hastane sınıfı tanımlandı
 * proje 2 
 * Osman Talha Üzmez / osmantalha.uzmez@stu.fsm.edu.tr
 */

import java.util.Date;
//Holds information and functions for hospital
public class Hospital{
		private Clinic[] clinics;
		private String name;
		private int clinicCount;
		private int currentClinicCount;
		
		//Constructor with name and max clinics in hospital
		public Hospital(String name, int clinicCount) {
			this.name = name;
			this.clinicCount = clinicCount;
			this.currentClinicCount = 0;
			this.clinics = new Clinic[clinicCount];
		}
		
		public Clinic[] getClinics() {
			return clinics;
		}
		
		public String getName() {
			return name;
		}
		
		//Adds a clinic to the hospital
		public void addClinic(Clinic clinic) {
			if(currentClinicCount < clinicCount) {
				clinics[currentClinicCount] = clinic;
				currentClinicCount++;
			}else {
				//Throw error
			}
		}
		
		//Lists all available appointments
		public void listAvailable() {
			System.out.println("Available Appointments:");
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() == 3) {
						System.out.println(name + "-" + clinics[i].getName() + ": " + clinics[i].getAppointments()[j].getDoctor().getName() + " at " + clinics[i].getAppointments()[j].getDate() );
					}
				}
			}
		}
		
		//Lists appointments that are taken and unavailabla
		public void listFull() {
			System.out.println("Taken Appointments:");
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() == 0) {
						System.out.println(name + "-" + clinics[i].getName() + ": " + clinics[i].getAppointments()[j].getDoctor().getName() + " at " + clinics[i].getAppointments()[j].getDate() );
					}
				}
			}
		}
		
		//Lists the appointments of the patient who has the most appointments across all clinics
		public void listMostAppointmentPatient(Patient[] patients) {
			//Holding an array to count appointments of all patients seperatly
			int[] count = new int[5];
			
			count[0] = 0;
			count[1] = 0;
			count[2] = 0;
			count[3] = 0;
			count[4] = 0;
			
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() == 0) {
						if(patients[0].getName().equals(clinics[i].getAppointments()[j].getPatient().getName()))
							count[0]++;
						else if(patients[1].getName().equals(clinics[i].getAppointments()[j].getPatient().getName()))
							count[1]++;
						else if(patients[2].getName().equals(clinics[i].getAppointments()[j].getPatient().getName()))
							count[2]++;
						else if(patients[3].getName().equals(clinics[i].getAppointments()[j].getPatient().getName()))
							count[3]++;
						else if(patients[4].getName().equals(clinics[i].getAppointments()[j].getPatient().getName()))
							count[4]++;
					}
				}
			}
			
			//Finding biggest number's index'
			int tmp = 0;
			
			for(int i = 1; i < 5; i++) {
				if(count[tmp] < count[i])
					tmp = i;
			}
			
			//Showing patients appointments
			System.out.println("Taken Appointments By " + patients[tmp].getName() + ":");
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() == 0 && clinics[i].getAppointments()[j].getPatient().getName().equals(patients[tmp].getName())) {
						System.out.println(name + "-" + clinics[i].getName() + ": " + clinics[i].getAppointments()[j].getDoctor().getName() + " at " + clinics[i].getAppointments()[j].getDate() );
					}
				}
			}
		}
		
		//Lists the appointments of the patient whose name is passed to the function
		public void listAppointmentsOfPatient(String name) {
			System.out.println("Taken Appointments By " + name + ":");
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() == 0 && clinics[i].getAppointments()[j].getPatient().getName().equals(name)) {
						System.out.println(name + "-" + clinics[i].getName() + ": " + clinics[i].getAppointments()[j].getDoctor().getName() + " at " + clinics[i].getAppointments()[j].getDate() );
					}
				}
			}
		}
		
		//Lists all finished and completed appointments in the given date
		public void listCompletedAppointmentsAtDate(Date date) {
			System.out.println("Completed Appointments at " + date + ":");
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() == 1) {
						System.out.println(name + "-" + clinics[i].getName() + ": " + clinics[i].getAppointments()[j].getDoctor().getName() + " at " + clinics[i].getAppointments()[j].getDate() );
					}
				}
			}
		}
		
		//Lists all appointments at a date(If not completed)
		public void listOtherAppointmentsAtDate(Date date) {
			System.out.println("Future/Not Completed Appointments at " + date + ":");
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() != 1 && clinics[i].getAppointments()[j].getStatus() != 3) {
						System.out.println(name + "-" + clinics[i].getName() + ": " + clinics[i].getAppointments()[j].getDoctor().getName() + " at " + clinics[i].getAppointments()[j].getDate() );
					}
				}
			}
		}
		
		//Cancels an appointment of a given patient at a given date from a given clinic
		public void cancelAppointment(Patient patient, Date date, Clinic clinic, Date today) {
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() == 0 && clinics[i].getAppointments()[j].getPatient().getName().equals(patient.getName())) {
						if(clinics[i].getAppointments()[j].getDate().equals(date) && date.after(today)) {
							clinics[i].getAppointments()[j].setStatus(3);
							System.out.println("Appointment canceled.");
						}else {
							if(date.before(today))
								System.out.println("Appointment cannot be canceled");
						}
					}
				}
			}
		}
		//Cancels an appointment of a patient at a given date and given clinic, and makes an appointment at a second given date
		public void changeAppointment(Patient patient, Date date, Clinic clinic, Date date2, Date today, Doctor doctor) {
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() == 0 && clinics[i].getAppointments()[j].getPatient().getName().equals(patient.getName())) {
						if(clinics[i].getAppointments()[j].getDate().equals(date) && date.after(today)) {
							clinics[i].getAppointments()[j].setStatus(3); 
							System.out.println("Appointment canceled.");
						}else {
							if(date.before(today)) {
								System.out.println("Appointment cannot be canceled");
								break;
							}
						}
					}
					
					if(clinics[i].getAppointments()[j].getStatus() == 3) {
						if(clinics[i].getAppointments()[j].getDate().equals(date) && date.after(today) && clinics[i].getAppointments()[j].getDoctor().getName().equals(doctor.getName())) {
							clinics[i].getAppointments()[j].setStatus(0);;
							System.out.println("New Appointment made.");
						}else {
							if(date.before(today))
								System.out.println("Appointment cannot be canceled");
						}
					}
				}
			}
		}
		
		//Deletes a clinic if it has no appointments
		public void deleteClinic(Clinic clinic) {
			Boolean[] toDel = new Boolean[currentClinicCount];
			for(int i = 0; i < currentClinicCount; i++) {
				if(clinic.getName().equals(clinics[i].getName())) {
					Boolean isAllEmpty = true;
					for(int j = 0; j < clinics[i].getAppointments().length; j++) {
						if(clinics[i].getAppointments()[j].getStatus() == 0) {
							isAllEmpty = false;
						}
					}
	
					toDel[i] = isAllEmpty;
				}else {
					toDel[i] = false;
				}
				
			}
			
			for(int i = 0; i < currentClinicCount; i++) {
				if(toDel[i]) {
					System.out.println(clinics[i].getName() + " is deleted");
					clinics[i] = null;
					currentClinicCount--;
				}else {
					if(clinic.getName().equals(clinics[i].getName()))
						System.out.println(clinics[i].getName() + " has appointments so cannot be deleted");
				}
			}
		}
		
		//Shows the most visited doctor at a given date
		public void mostVisitedDoctor(Date date, Doctor[] doctors) {
			int[] count = new int[4];
			
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() != 3 && clinics[i].getAppointments()[j].getStatus() != 2) {
						if(doctors[0].getName().equals(clinics[i].getAppointments()[j].getDoctor().getName()))
							count[0]++;
						else if(doctors[1].getName().equals(clinics[i].getAppointments()[j].getDoctor().getName()))
							count[1]++;
						else if(doctors[2].getName().equals(clinics[i].getAppointments()[j].getDoctor().getName()))
							count[2]++;
						else if(doctors[3].getName().equals(clinics[i].getAppointments()[j].getDoctor().getName()))
							count[3]++;
					}
				}
			}
			
			int tmp = 0;
			
			for(int i = 1; i < 4; i++) {
				if(count[tmp] < count[i])
					tmp = i;
			}
			
			System.out.println("Most visited doctor is: " + doctors[tmp].getName());
		}
		
		//Shows the most visiys to a clinic by a patient
		public void mostVisitsByPatientInAClinic(Patient[] patients) {
			for(int i = 0; i < currentClinicCount; i++) {
				int[] count = new int[5];
				
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() != 3 && clinics[i].getAppointments()[j].getStatus() != 2) {
						if(patients[0].getName().equals(clinics[i].getAppointments()[j].getPatient().getName()))
							count[0]++;
						else if(patients[1].getName().equals(clinics[i].getAppointments()[j].getPatient().getName()))
							count[1]++;
						else if(patients[2].getName().equals(clinics[i].getAppointments()[j].getPatient().getName()))
							count[2]++;
						else if(patients[3].getName().equals(clinics[i].getAppointments()[j].getPatient().getName()))
							count[3]++;
					}
				}
				
				int tmp = 0;
				
				for(int j = 1; j < 5; j++) {
					if(count[tmp] < count[j])
						tmp = j;
				}
				
				System.out.println("Most visits to " + clinics[i].getName() + 
						" is: " + patients[tmp].getName());
			}
		}
		
		//Shows clinics' max min and average visit numbers per day
		public void clinicDetails() {
			for(int i = 0; i < currentClinicCount; i++) {
				int[] count = new int[3];
				count[0] = 0;
				count[1] = 0;
				count[2] = 0;
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {		
					if(clinics[i].getAppointments()[j].getStatus() == 0 || clinics[i].getAppointments()[j].getStatus() == 1) {
						count[j % 3]++;
					}
				}
				
				int tmp = 0;
				int tmp2 = 0;
				int total = count[0];
				
				for(int j = 1; j < 3; j++) {
					if(count[tmp] < count[j])
						tmp = j;
					
					if(count[tmp2] > count[j])
						tmp2 = j;
					
					total += count[j];
				}
				
				System.out.println(name + " hastanesi " + clinics[i].getName() + " kliniği");
				System.out.println("\tMaksimum randevu sayısı: " + count[tmp]);
				System.out.println("\tOrtalama randevu sayısı: " + total / 3);
				System.out.println("\tMinimum randevu sayısı: " + count[tmp2]);
			}
		}
		
		//Searches and shows the appointments of a patient whose name can be searched complexly,by start, contains and ends
		public void complexSearch(String start, String contains, String ends) {
			for(int i = 0; i < currentClinicCount; i++) {
				for(int j = 0; j < clinics[i].getAppointments().length; j++) {
					if(clinics[i].getAppointments()[j].getStatus() != 3 && clinics[i].getAppointments()[j].getStatus() != 2) {
						String pname = clinics[i].getAppointments()[j].getPatient().getName().toLowerCase();
						if(pname.startsWith(start.toLowerCase()) && pname.contains(contains.toLowerCase()) && pname.endsWith(ends.toLowerCase())) {
							System.out.println(clinics[i].getAppointments()[j].getPatient().getName() + " has a appointment -> " + name + "-" + clinics[i].getName() + ": " + clinics[i].getAppointments()[j].getDoctor().getName() + " at " + clinics[i].getAppointments()[j].getDate() );
						}
					}
				}
			}
		}
		
		//deletes a doctor if it has no appointments, if it has it takes necesarry steps and then tries again
		public void deleteDoctor(Doctor doctor, Doctor[] doctors) {
			int[] count = new int[doctors.length];
			
			for(int i = 0; i < doctors.length; i++) {
				count[i] = 0;
			}
			
			for(int k = 0; k < doctors.length; k++) {
				for(int i = 0; i < currentClinicCount; i++) {
					for(int j = 0; j < clinics[i].getAppointments().length; j++) {
						if(clinics[i].getAppointments()[j].getStatus() != 3 && clinics[i].getAppointments()[j].getStatus() != 2) {
							if(clinics[i].getAppointments()[j].getDoctor().getName().equals(doctors[0].getName())) {
								count[0]++;
							}else if(clinics[i].getAppointments()[j].getDoctor().getName().equals(doctors[1].getName())) {
								count[1]++;
							}else if(clinics[i].getAppointments()[j].getDoctor().getName().equals(doctors[2].getName())) {
								count[2]++;
							}else if(clinics[i].getAppointments()[j].getDoctor().getName().equals(doctors[3].getName())) {
								count[3]++;
							}
						}
					}
				}
			}
			
			int tmp = -1;
			for(int i = 0; i < doctors.length; i++) {
				if(doctors[i].getName().equals(doctor.getName())) {
					tmp = i;
					break;
				}
			}
			
			if(count[tmp] == 0) {
				doctors[tmp] = null;
				System.out.println("Doctor has been deleted.");
			}else {
				System.out.println("Doctor cannot be deleted. They have appointments and cannot be transfered.");
			}
		}
		
	}
	
