package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import modele.Groupe;

public class DaoGroupe extends DaoModele<Groupe> implements Dao<Groupe>{
	@Override
	public void create(Groupe donnees) {
		DaoTest.insertGroupe(donnees);
	}

	@Override
	public void update(Groupe donnees) {
		DaoTest.updateGroupe(donnees);
	}

	@Override
	public void delete(Groupe donnees) {
		DaoTest.deleteGroupe(donnees);
	}

	@Override
	public Collection<Groupe> findAll() {
		return DaoTest.selectGroupe();
	}

	@Override
	public Groupe findById(String... id) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Groupe creerInstance(ResultSet curseur) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}
}
