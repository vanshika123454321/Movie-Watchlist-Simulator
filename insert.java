import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;


public class insert {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/movie_watchlist";
        String user = "root";
        String pass = "palak@1234";

        Scanner sc = new Scanner(System.in);
        String sql = "INSERT INTO movies (title, genre, status) VALUES (?, ?, ?)";

        System.out.println("Enter title of the movie");
        String title = sc.nextLine();

        System.out.println("Enter genre of the film");
        String genre = sc.nextLine();

        System.out.println("Enter status(Watched/Unwatched)");
        String status = sc.nextLine();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, pass);

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, title);
            ps.setString(2, genre);
            ps.setString(3, status);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted");
            
            con.close();
            sc.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
