import java.util.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class delete {
    public static void main(String args[]){
        String url = "jdbc:mysql://localhost:3306/movie_watchlist";
        String user = "root";
        String pass = "palak@1234";

        Scanner sc = new Scanner(System.in);
        String sql = "DELETE FROM MOVIES WHERE title = ?";

        System.out.println("Enter title of the movie");
        String title = sc.nextLine();

        try{
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, title);
            ps.executeUpdate();
            System.out.println("Movie deleted from the watchlist"); 

            con.close();
            sc.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
