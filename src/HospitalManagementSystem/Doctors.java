package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctors {
    private Connection connection;
    public Doctors(Connection connection) {
        this.connection = connection;
    }

    public void viewDoctor(){
        String query = "select * from doctors";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();
            System.out.println("Doctors : ");
            System.out.println("+------------+--------------------+----------+------------+");
            System.out.println("| Doctors ID |         Name       |     Specialization    |");
            System.out.println("+------------+--------------------+----------+------------+");
            while(resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String specialization = resultSet.getString("specialization");
                System.out.printf("|%-12s|%-20s|%-22s|\n",id,name,specialization);
                System.out.println("+------------+--------------------+----------+------------+");
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    public boolean getdoctorsbyId(int id){
        String query = "select * from doctors where id = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            preparedStatement.setInt(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return true;
            }else{
                return false;
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }
}
