import java.sql.*;
import java.util.Scanner;

public class BookJDBC {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String user = "root";
        String pass = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("Enter Book ID:");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("Enter Title:");
            String title = sc.nextLine();

            System.out.println("Enter Author:");
            String author = sc.nextLine();

            System.out.println("Enter Price:");
            double price = sc.nextDouble();

            String insertQuery = "INSERT INTO books VALUES(?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(insertQuery);
            ps.setInt(1, id);
            ps.setString(2, title);
            ps.setString(3, author);
            ps.setDouble(4, price);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted successfully!\n");
            System.out.println("------ BOOK LIST ------");
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM books");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("book_id") + " | " +
                    rs.getString("title") + " | " +
                    rs.getString("author") + " | Rs." +
                    rs.getDouble("price")
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}