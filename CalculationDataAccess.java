import java.sql.*;

public class CalculationDataAccess {

    public static void saveCalculation(String operation,
                            double num1,
                            double num2,
                            double result) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "INSERT INTO calculations(operation,num1,num2,result) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, operation);
            ps.setDouble(2, num1);
            ps.setDouble(3, num2);
            ps.setDouble(4, result);

            ps.executeUpdate();

            con.close();

            System.out.println("Saved into database.");

        }

        catch(Exception e) {

            e.printStackTrace();

        }

    }

}