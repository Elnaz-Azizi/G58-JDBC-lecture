package se.lexicon;

import se.lexicon.dao.StudentDao;
import se.lexicon.dao.StudentDaoImpl;
import se.lexicon.db.DatabaseConnection;
import se.lexicon.model.Student;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    void main() {
        Student student = new Student("John", "G1");

        // Try-with-resources: opens a database connection
        // The connection is automatically closed when the block finishes
        try (Connection connection = DatabaseConnection.getConnection()) {

            //connection.setAutoCommit(false);
            // Disable auto-commit if you want full control over transactions
            // If disabled, you must manually call commit() or rollback()

            try {
                StudentDao studentDao = new StudentDaoImpl(connection);

                student = studentDao.save(student);

                System.out.println("student = " + student);

                studentDao.findAll().forEach(System.out::println);
                //connection.commit(); // make them permanent

            } catch (Exception e) {

                // Rollback cancels all changes made in this transaction
                // Useful if something goes wrong
                //connection.rollback(); // undo everything in this transaction

                e.printStackTrace();
            }


        } catch (SQLException e) {
            e.printStackTrace();

        }


            /*
            Every SQL statement that modifies data (INSERT, UPDATE, DELETE) is treated as
            its own transaction and is committed immediately after it succeeds.
            With setAutoCommit(false):
            JDBC starts treating your work as one ongoing transaction.
            Nothing is permanently saved until you explicitly call:
                connection.commit() → permanently saves all changes made since the last commit/rollback
                connection.rollback() → undoes all changes made since the last commit/rollback

            To get all-or-nothing behavior across multiple database operations.
            Example: if you insert a student and then insert related records—if the second step fails,
             you can rollback so you don’t end up with half-finished data.
             */


    }
}
