package librarymanagementsystems;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddBook {

    public void addBook(int id, String title, String author) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO books VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);

            pst.setInt(1, id);
            pst.setString(2, title);
            pst.setString(3, author);

            pst.executeUpdate();

            System.out.println("Book Added Successfully");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}