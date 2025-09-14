/**
 * Class to connect to OLB DB. Can be used to connect to other types of DB as well when required
 * Created By - Roland Castelino - 16 Feb 2020
 */
package com.quantum.steps.db;

import com.quantum.steps.AutomationData;
import com.quantum.steps.Logger;

import java.sql.*;

public class DataBaseConnection {

    private static Connection connection = null;
    private static Statement statement = null;
    private static ResultSet result = null;
    private static int count = 0;
    /**
     * Connect to OLB Data Base
     * @return Connection
     * @throws Exception
     */
    private static Connection connectOLBDatabase() throws Exception {
        Logger.logAction("Connecting to OLB Database");
        Connection conn;
        String db = "olbq1";
        //if testData variable db is set up for use, then use it otherwise use olbq1.
        if (DataBaseOLB.database != null){
            db = DataBaseOLB.database;
        }
        try {
            String dbDriver = "oracle.jdbc.driver.OracleDriver";
            String dbURL = "jdbc:oracle:thin:@10.197.192.212:1521/" + db;
            //dbURL = "jdbc:oracle:thin:@(DESCRIPTION=(ADDRESS_LIST=(ADDRESS=(PROTOCOL=TCP)(HOST=bcdbocbql-rac)(PORT=1521)))(CONNECT_DATA=(SERVICE_NAME=OLBQ1)))";
            String password = "project";
            //There are 2 OLB databases. QA3 points to one DB, and all other QA env's point to another DB. Hence at runtime, based on Web or Mobile QA env, we got to connect to the appropriate OLB DB
            if ((AutomationData.Environments.getSITEnv()).equals("SIT3")) {
                dbURL = "jdbc:oracle:thin:@(DESCRIPTION=(FAILOVER=on)(CONNECT_TIMEOUT=5)(TRANSPORT_CONNECT_TIMEOUT=3)(RETRY_COUNT=3)(LOAD_BALANCE=on)(ADDRESS_LIST=(ADDRESS=(PROTOCOL=TCP)(HOST=bcdbocbql-rac.srv.bmogc.net)(PORT=1521))(ADDRESS=(PROTOCOL=TCP)(HOST=bcdbocbfl-rac.srv.bmogc.net)(PORT=1521)))(CONNECT_DATA=(SERVICE_NAME=OLBQ2active)))";
                password = "project";
            }
            Class.forName(dbDriver);
            conn = DriverManager.getConnection(dbURL, "olbuser", password);
        } catch (Exception ex) {
            Logger.logWarning(String.format("Exception while connecting to OLB data base - %s", ex.getMessage()));
            throw new Exception("Error - Unable to connect to OLB Data Base");
        }
        return conn;
    }

    /**
     * Query the Data Base
     * @param query query to DB
     * @return Result Set of Query
     * @throws Exception
     */
    public static ResultSet queryDatabase(String query) throws Exception {
        Logger.logAction("Querying the OLB Database");
        try {
            connection = connectOLBDatabase();
            statement = connection.createStatement();
            result = statement.executeQuery(query);
        } catch (Exception ex) {
            Logger.logWarning(String.format("Got an exception while Querying to Database - %s", ex.getMessage()));
            throw new Exception("Error - Unable to query to OLB Data Base");
        }
        return result;
    }

    /**
     * update the Data Base
     * @param query query to DB
     * @return count
     * @throws Exception
     */
    public static int updateDatabase(String query) throws Exception {
        Logger.logAction("Updating the OLB Database");
        try {
            connection = connectOLBDatabase();
            statement = connection.createStatement();
            count = statement.executeUpdate(query);
        } catch (Exception ex) {
            Logger.logWarning(String.format("Got an exception while Querying to Database - %s", ex.getMessage()));
            throw new Exception("Error - Unable to update to OLB Data Base");
        }
        return count;
    }

    /**
     * Close OLB Database connection
     * @throws Exception
     */
    private static void closeOLBDatabase() throws Exception {
        if (result != null) {
            try {
                result.close();
            } catch (SQLException ex) {
                Logger.logWarning(String.format("Exception while closing result set - %s", ex.getMessage()));
            }
        }
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException ex) {
                Logger.logWarning(String.format("Exception while closing statement - %s", ex.getMessage()));
            }
        }
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ex) {
                Logger.logWarning(String.format("Exception while closing connection - %s", ex.getMessage()));
            }
        }
    }

    /**
     * Query DB and get value of column from DB
     * @param query query to DB
     * @param dbColumn value to get
     * @return String value from DB column
     * @throws Exception
     */
    public static String queryDataBaseAndGetValueOf(String query, String dbColumn) throws Exception {
        ResultSet result = DataBaseConnection.queryDatabase(query);
        String columnValue = "";
        while (result.next()) {
            columnValue = result.getString(dbColumn);
        }
        DataBaseConnection.closeOLBDatabase();
        return columnValue;
    }
}
