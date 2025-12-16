package se.lexicon.dao;

import se.lexicon.model.Attendance;

import java.util.List;

public interface AttendanceDao {
    Attendance save(Attendance attendance); // Create or Update

    List<Attendance> findAll(); // Read all

}
