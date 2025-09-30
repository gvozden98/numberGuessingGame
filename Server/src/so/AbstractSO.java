/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import db.DatabaseBroker;
import db.DatabaseConnection;
import java.sql.*;

/**
 *
 * @author Ognjen
 */
public abstract class AbstractSO {

    protected DatabaseBroker dbbr;
    private Connection connection;

    public AbstractSO() throws Exception {
        this.connection = DatabaseConnection.getInstance().getConnection();
        this.dbbr = new DatabaseBroker();
    }

    public void execute(Object obj) throws Exception {
        try {
            validate(obj);
            executeOperation(obj);
            commit();
        } catch (Exception e) {
            rollback();
            throw e;
        } finally {
            //connection.close()
        }
    }

    public void commit() throws SQLException {
        connection.commit();
    }

    public void rollback() throws SQLException {
        connection.rollback();
    }

    public abstract void validate(Object obj) throws Exception;

    public abstract void executeOperation(Object obj) throws Exception;

}
