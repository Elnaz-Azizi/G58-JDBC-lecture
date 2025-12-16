package se.lexicon;

import java.sql.*;
import java.time.LocalDateTime;

public class JdbcDemo {
    void main() {

        ex2();

    }


    static void ex1() {
        try (
                // Step 1: Create a connection
                Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_db", "root", "root");
                // Step 2: Create a statement
                Statement statement = connection.createStatement();
                // Step 3: Prepared and Execute a query
                ResultSet resultSet = statement.executeQuery("SELECT id, name, class_group, create_date FROM student");
        ) {
            // Step 4: Process the result set
            // executeQuery (Fetching records): used for SELECT statements that return a result set
            // executeUpdate (Modifying data): used for INSERT, Update, DELETE statements
            // execute (running stored procedures || unknown queries): Can be used for both SELECT and non-SELECT statements
            // executeBatch (Bulk Inserting): execute multiple queries

            // todo: add the result set into the collection
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String classGroup = resultSet.getString("class_group");
                LocalDateTime createDate = resultSet.getTimestamp("create_date").toLocalDateTime();
                System.out.println("ID: " + id + " | Name: " + name + " | Class: " + classGroup + " | Created At: " + createDate);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    static void ex2() {
        try (
                Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/student_db", "root", "root");
                PreparedStatement preparedStatement = connection
                        .prepareStatement(
                                "SELECT id, name, class_group, create_date FROM student where class_group LIKE ?"
                        );

        ) {
            preparedStatement.setString(1, "G1");

            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                String classGroup = resultSet.getString("class_group");
                LocalDateTime createDate = resultSet.getTimestamp("create_date").toLocalDateTime();
                System.out.println("ID: " + id + " | Name: " + name + " | Class: " + classGroup + " | Created At: " + createDate);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
