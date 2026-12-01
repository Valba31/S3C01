package modele.dao;

import java.sql.Connection;
import java.sql.SQLException;

import oracle.jdbc.pool.OracleDataSource;

public class UtOracleDataSource extends OracleDataSource {
	private static UtOracleDataSource instance;
	private static Connection connection;

	private UtOracleDataSource(String login, String mdp) throws SQLException {
		OracleDataSource ods = new OracleDataSource();
		
		ods.setURL("jdbc:oracle:thin:@telline.univ-tlse3.fr:1521:etupre");
		ods.setUser(login);
		ods.setPassword(mdp);
		
		UtOracleDataSource.connection = ods.getConnection();
	}
	
	public static void creerAcces(String login, String mdp) throws SQLException {
		if (instance == null || connection == null || connection.isClosed()) {
			instance = new UtOracleDataSource(login, mdp);
		}
	}
	
	public static Connection getConnectionBD() {
		return connection;
	}
	
	public static void Deconnecter() throws SQLException {
		if (connection != null && !connection.isClosed()) {
			connection.close();
		}
		connection = null;
		instance = null;
	}

}