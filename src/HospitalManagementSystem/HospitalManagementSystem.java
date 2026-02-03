package HospitalManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class HospitalManagementSystem {
    private static final String url = "jdbc:postgresql://localhost:5432/Hospital";
    private static final String username = "postgres";
    private static final String password = "postgres";
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        try{
            Connection connection = DriverManager.getConnection(url,username,password);
            patient patient = new patient(connection,scanner);
            Doctors doctors = new Doctors(connection);
            System.out.println("Hospital Management System");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patient");
            System.out.println("3. View Doctors");
            System.out.println("4. Book Appointment");
            System.out.println("5. Exit");
            System.out.println("Enter Your Choice");
            int choice = scanner.nextInt();
            switch(choice){
                case 1:
                    patient.addPatient();
                    System.out.println();
                case 2:
                    patient.viewPatient();
                    System.out.println();
                case 3:
                    doctors.viewDoctor();
                    System.out.println();
                case 4:
                    bookAppointment(patient,doctors,connection,scanner);
                    System.out.println();
                case 5:
                    return;
                default:
                    System.out.println("Enter Valid Choice");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public static void bookAppointment(patient patient,Doctors doctors,Connection connection,Scanner scanner){
        System.out.print("Enter Patient ID :");
        int patientId = scanner.nextInt();
        System.out.print("Enter Doctor ID :");
        int doctorId = scanner.nextInt();
        System.out.print("Enter Appointment Date (YYYY-MM-DD)");
        String date = scanner.next();
        if(patient.getPatientbyId(patientId) && doctors.getdoctorsbyId(doctorId)){
            if(checkDoctorAvailability(doctorId,date,connection)){
                String query = "insert into appointments(patient_id,doctors_id,appointment_date) values (?,?,?)";
                try {
                    PreparedStatement preparedStatement = connection.prepareStatement(query);
                    preparedStatement.setInt(1,patientId);
                    preparedStatement.setInt(2,doctorId);
                    preparedStatement.setString(3,date);
                    int AffectedRows = preparedStatement.executeUpdate();
                    if(AffectedRows > 0){
                        System.out.println("Appointment Booked");
                    }else{
                        System.out.println("Failed to book appointment");
                    }

                }catch(SQLException e){
                    e.printStackTrace();
                }
            }else{
                System.out.println("Doctor not available on this date!");
            }
        }else{
            System.out.println("Either doctor or patient doesn't exist !");
        }

    }
    public static boolean checkDoctorAvailability(int doctorId,String date,Connection connection){
        String query = "select count(*) from appointments where doctors_id = ? and appointment_date = ?";
        try{
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,doctorId);;
            preparedStatement.setString(2,date);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                int count = resultSet.getInt(1);
                if(count == 0){
                    return true;
                }else{
                    return false;
                }
            }

        }catch(SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
