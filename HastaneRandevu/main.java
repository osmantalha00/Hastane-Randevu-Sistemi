/*
 * main.java 
 * Test sınıfı tanımlandı
 * proje 2 
 * Osman Talha Üzmez / osmantalha.uzmez@stu.fsm.edu.tr
 */


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class main {
	
	
	public static void main(String[] args) {	
		//Data initialization
		Hospital h1 = new Hospital("Hastane 1", 3);
		Clinic c1_1 = new Clinic("Klinik 1", 2);
		Clinic c1_2 = new Clinic("Klinik 2", 1);
		Clinic c1_3 = new Clinic("Klinik 3", 1);
		Doctor d1_1_1 = new Doctor("Dr Ahmet");
		Doctor d1_1_2 = new Doctor("Dr Mehmet");
		Doctor d1_2_1 = new Doctor("Dr Bengisu");
		Doctor d1_3_1 = new Doctor("Dr Eda");
		
		Doctor[] doctors = new Doctor[4];
		
		doctors[0] = d1_1_1;
		doctors[1] = d1_1_2;
		doctors[2] = d1_2_1;
		doctors[3] = d1_3_1;
		
		c1_1.addDoctor(d1_1_1);
		c1_1.addDoctor(d1_1_2);
		c1_2.addDoctor(d1_2_1);
		c1_3.addDoctor(d1_3_1);
		
		h1.addClinic(c1_1);
		h1.addClinic(c1_2);
		h1.addClinic(c1_3);
		
		try {
			c1_1.createAppointments();
			c1_2.createAppointments();
			c1_3.createAppointments();
		}catch(Exception e) {
			
		}
		
		Patient p1 = new Patient("Ahmet", "Umut", "Erkek", 19);
		Patient p2 = new Patient("Bengisu", "Eda", "Kız", 22);
		Patient p3 = new Patient("Turgut", "Bahadır", "Erkek", 35);
		Patient p4 = new Patient("Sevil", "Ayşe", "Erkek", 35);
		Patient p5 = new Patient("Öykü", "Ekin", "Erkek", 9);
		Patient[] patients = new Patient[5];
		patients[0] = p1;
		patients[1] = p2;
		patients[2] = p3;
		patients[3] = p4;
		patients[4] = p5;
		
		String pattern = "yyyy-MM-dd HH:mm:ss";
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern);
		
		try {
			h1.getClinics()[0].makeAppointment(simpleDateFormat.parse("2022-01-21 10:00:00"), p1, d1_1_1, simpleDateFormat.parse("2022-01-22 09:00:00"));
			h1.getClinics()[1].makeAppointment(simpleDateFormat.parse("2022-01-21 12:00:00"), p1, d1_2_1, simpleDateFormat.parse("2022-01-22 09:00:00"));
			
			h1.getClinics()[0].makeAppointment(simpleDateFormat.parse("2022-01-22 10:00:00"), p2, d1_1_1, simpleDateFormat.parse("2022-01-22 09:00:00"));
			
			h1.getClinics()[0].makeAppointment(simpleDateFormat.parse("2022-01-22 11:00:00"), p3, d1_1_1, simpleDateFormat.parse("2022-01-22 09:00:00"));
			h1.getClinics()[0].makeAppointment(simpleDateFormat.parse("2022-01-22 12:00:00"), p3, d1_1_1, simpleDateFormat.parse("2022-01-22 09:00:00"));
			h1.getClinics()[1].makeAppointment(simpleDateFormat.parse("2022-01-23 10:00:00"), p3, d1_2_1, simpleDateFormat.parse("2022-01-22 09:00:00"));
			h1.getClinics()[1].makeAppointment(simpleDateFormat.parse("2022-01-23 12:00:00"), p3, d1_2_1, simpleDateFormat.parse("2022-01-22 09:00:00"));
			
			h1.getClinics()[0].makeAppointment(simpleDateFormat.parse("2022-01-21 10:00:00"), p4, d1_1_2, simpleDateFormat.parse("2022-01-22 09:00:00"));
			h1.getClinics()[1].makeAppointment(simpleDateFormat.parse("2022-01-21 10:00:00"), p4, d1_2_1, simpleDateFormat.parse("2022-01-22 09:00:00"));
			
			h1.getClinics()[0].makeAppointment(simpleDateFormat.parse("2022-01-22 11:00:00"), p5, d1_1_2, simpleDateFormat.parse("2022-01-22 09:00:00"));
			h1.getClinics()[1].makeAppointment(simpleDateFormat.parse("2022-01-22 11:00:00"), p5, d1_2_1, simpleDateFormat.parse("2022-01-22 09:00:00"));
			h1.getClinics()[1].makeAppointment(simpleDateFormat.parse("2022-01-23 11:00:00"), p5, d1_2_1, simpleDateFormat.parse("2022-01-22 09:00:00"));
		}catch(Exception e) {
			System.out.println(e);
		}
		
		System.out.println("Today is : 2022-01-22");
		
		//Q1
		//h1.listAvailable();
		
		//Q2
		//h1.listFull();
		
		//Q3
		//h1.listMostAppointmentPatient(patients);
		
		//Q4
		//h1.listAppointmentsOfPatient("Öykü");
		
		//Q5
		/*try {
			h1.cancelAppointment(p5, simpleDateFormat.parse("2022-01-23 11:00:00"), c1_2, simpleDateFormat.parse("2022-01-22 09:00:00"));
			h1.changeAppointment(p3, simpleDateFormat.parse("2022-01-23 12:00:00"), c1_2, simpleDateFormat.parse("2022-01-23 11:00:00"), simpleDateFormat.parse("2022-01-22 09:00:00"), d1_2_1);
		} catch (ParseException e) {
			e.printStackTrace();
		}*/
		
		//Q6
		//h1.complexSearch("t", "ur", "t");
		
		//Q7
		/*h1.deleteClinic(c1_3);
		h1.deleteClinic(c1_2);*/
		
		//Q8
		//h1.deleteDoctor(d1_2_1, doctors);
		
		//Q9
		/*try {
			h1.mostVisitedDoctor(simpleDateFormat.parse("2022-01-23 11:00:00"), doctors);
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		
		//Q10
		//h1.mostVisitsByPatientInAClinic(patients);
		
		//Q11
		//h1.clinicDetails();
		
		//Q12
		/*try {
			h1.listCompletedAppointmentsAtDate(simpleDateFormat.parse("2022-01-21 10:00:00"));
		} catch (ParseException e) {
			e.printStackTrace();
		}*/
		
		//Q13
		/*try {
			h1.listOtherAppointmentsAtDate(simpleDateFormat.parse("2022-01-22 10:00:00"));
		} catch (ParseException e) {
			e.printStackTrace();
		}*/
		
	}

}
