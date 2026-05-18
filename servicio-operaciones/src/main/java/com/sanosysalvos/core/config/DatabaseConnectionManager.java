package com.sanosysalvos.core.config;

    import java.sql.Connection;
    import java.sql.DriverManager;
    import java.sql.SQLException;

    public class DatabaseConnectionManager {
        private static DatabaseConnectionManager instance;
        private Connection connection;

        private String url = "jdbc:oracle:thin:@//localhost:1521/XEPDB1"; 
        private String user = "USER_OPERACIONES"; 
        private String password = "SecurePassword456";

        private DatabaseConnectionManager() {
            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                this.connection = DriverManager.getConnection(url, user, password);
                System.out.println("Conexión Singleton a DB Operaciones iniciada.");
            } catch (ClassNotFoundException | SQLException e) {
                System.err.println("Error de conexión en Operaciones: " + e.getMessage());
            }
        }

        public static synchronized DatabaseConnectionManager getInstance() {
            if (instance == null) {
                instance = new DatabaseConnectionManager();
            }
            return instance;
        }

        public Connection getConnection() {
            try {
                if (this.connection == null || this.connection.isClosed()) {
                    this.connection = DriverManager.getConnection(url, user, password);
                }
            } catch (SQLException e) {
                System.err.println("Error al recuperar la conexión de Operaciones: " + e.getMessage());
            }
            return this.connection;
        }
    }