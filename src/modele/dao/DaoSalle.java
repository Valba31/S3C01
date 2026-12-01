package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import modele.Salle;

public class DaoSalle extends DaoModele<Salle> implements Dao<Salle> {
	@Override
	public void create(Salle donnees) {
		DaoTest.insertSalle(donnees);
	}

	@Override
	public void update(Salle donnees) {
		DaoTest.updateSalle(donnees);
	}

	@Override
	public void delete(Salle donnees) {
		DaoTest.deleteSalle(donnees);
	}

	@Override
	public Collection<Salle> findAll() {
		return DaoTest.selectSalle();
	}

	@Override
	public Salle findById(String... id) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Salle creerInstance(ResultSet curseur) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
