import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class read {
    public static void main(String args[]){

        String url = "jdbc:mysql://localhost:3306/movie_watchlist";
        String user = "root";
        String pass = "palak@1234";

        String sql = "SELECT * FROM MOVIES";

        try {
            Connection con = DriverManager.getConnection(url, user, pass);
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("------Movie Watchlist------");
            System.out.println();
            while(rs.next()){
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("title") + " | " +
                    rs.getString("genre") + " | " +
                    rs.getString("status")
                );
            }
            con.close();
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}
