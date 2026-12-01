package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import modele.Statut;

public class DaoStatut extends DaoModele<Statut> implements Dao<Statut>{
	@Override
	public void create(Statut donnees) {
		DaoTest.insertStatut(donnees);
	}

	@Override
	public void update(Statut donnees) {
		DaoTest.updateStatut(donnees);
	}

	@Override
	public void delete(Statut donnees) {
		DaoTest.deleteStatut(donnees);
	}

	@Override
	public Collection<Statut> findAll() {
		return DaoTest.selectStatut();
	}

	@Override
	public Statut findById(String... id) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Statut creerInstance(ResultSet curseur) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
