import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DbConnection {

    public static Connection getConnection() throws Exception {

        String url = "jdbc:sqlite:jobportal.db";
        return DriverManager.getConnection(url);
    }

    public static void initDB() throws Exception {
        Connection conn = getConnection();
        Statement stmt = conn.createStatement();
        String sql = "CREATE TABLE IF NOT EXISTS users (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "email TEXT NOT NULL," +
                "password TEXT NOT NULL," +
                "role TEXT NOT NULL" +
                ")";
        String createJobs = "CREATE TABLE IF NOT EXISTS jobs (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "title TEXT NOT NULL," +
                "company TEXT NOT NULL," +
                "location TEXT," +
                "salary TEXT," +
                " description TEXT" +
                ")";
        String createApps = "CREATE TABLE IF NOT EXISTS applications (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "job_id INTEGER," +
                "seeker_id INTEGER" +
                ")";
        stmt.execute(createApps);
        stmt.execute(createJobs);

        stmt.execute(sql);

    }

}
