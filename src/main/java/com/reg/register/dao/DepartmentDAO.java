package com.reg.register.dao;

import javafx.collections.ObservableList;
import java.sql.SQLException;

public interface DepartmentDAO {
    ObservableList<String> findAllNames() throws SQLException;
}
