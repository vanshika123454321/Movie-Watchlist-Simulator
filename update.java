import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class update {
    public static void main(String args[]){
        String url = "jdbc:mysql://localhost:3306/movie_watchlist";
        String user = "root";
        String pass = "palak@1234";

        Scanner sc = new Scanner(System.in);
        String sql = "UPDATE MOVIES SET status = ? where title = ?";

        System.out.println("Enter title of the movie");
        String title = sc.nextLine();

        System.out.println("Enter status(Watched/Unwatched)");
        String status = sc.nextLine();

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, status);
            ps.setString(2, title);
            ps.executeUpdate();
            System.out.println("Movie watchlist updated");

            con.close();
            sc.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
