package se.lexicon.dao;

import se.lexicon.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDaoImpl implements StudentDao {

    public final Connection connection;

    public StudentDaoImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public Student save(Student student) {

        String sql = "INSERT INTO student (name, class_group) VALUES (?, ?)";
        try (
                PreparedStatement preparedStatement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)
        ) {
            preparedStatement.setString(1, student.getName());
            preparedStatement.setString(2, student.getClassGroup());

            int affectedRows = preparedStatement.executeUpdate();
            if (affectedRows > 0) {
                try (
                        ResultSet resultSet = preparedStatement.getGeneratedKeys();
                ) {
                    if (resultSet.next()) {
                        student.setId(resultSet.getInt(1)); // Set the generated key
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return student;
    }

    @Override
    public List<Student> findAll() {
        List<Student> studentList = new ArrayList<>();
        try (
                PreparedStatement preparedStatement = connection.prepareStatement("SELECT * FROM student");
                ResultSet resultSet = preparedStatement.executeQuery();
        ) {
            while (resultSet.next()) {
                Student student = new Student(
                        resultSet.getInt("id"),
                        resultSet.getString("name"),
                        resultSet.getString("class_group"),
                        resultSet.getTimestamp("create_date").toLocalDateTime()
                );
                studentList.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentList;
    }


}
