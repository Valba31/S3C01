package modele.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import modele.dao.requetes.Requete;

public abstract class DaoModele<T> implements Dao<T> {
	protected abstract T creerInstance(ResultSet curseur) throws SQLException;
	
	public List<T> select(PreparedStatement prSt) throws SQLException {
		ArrayList<T> result = new ArrayList<T>();
		ResultSet curseur = prSt.executeQuery();
		
		while (curseur.next()) {
			T instance = this.creerInstance(curseur);
			result.add(instance);
		}
		
		curseur.close();
		prSt.close();
		
		return result;
	}
	
	public int miseAJour(Requete<T> req, T donnee) throws SQLException {
		Connection cn = UtOracleDataSource.getConnectionBD();
		PreparedStatement prSt = cn.prepareStatement(req.requete());
		
		req.parametres(prSt, donnee);
		int nbLignes = prSt.executeUpdate();
		
		prSt.close();
		
		return nbLignes;
	}
	
	public List<T> find(Requete<T> req, String... id) throws SQLException {
		Connection cn = UtOracleDataSource.getConnectionBD();
		PreparedStatement prSt = cn.prepareStatement(req.requete());
		
		req.parametres(prSt, id);
		
		return this.select(prSt);
	}
	
	public T findById(Requete<T> req, String... id) throws SQLException {
		List<T> liste = this.find(req, id);
		
		if (liste.isEmpty()) {
			return null;
		}
		
		return liste.get(0);
	}
}
