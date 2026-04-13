package com.reg.register.dao;

import javafx.collections.ObservableList;
import java.sql.SQLException;

public interface FacultyDAO {
    ObservableList<String> findAllNames() throws SQLException;
}
