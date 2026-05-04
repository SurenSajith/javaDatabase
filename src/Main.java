import java.sql.Connection;

public class Main {

    public static void main(String[] args) {
        DbFunctions db=new DbFunctions();
        Connection conn=db.connect_to_db("tuttb","postgres","123");
        db.createTable(conn, "employee");
//        db.delete_table(conn,"employee");
//        // write your code here
    }

}