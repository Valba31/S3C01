package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import modele.Enseignant;
import modele.dao.requetes.RequeteSelectCreneau;

public class DaoEnseignant extends DaoModele<Enseignant> implements Dao<Enseignant>{
	@Override
	public void create(Enseignant donnees) {
		DaoTest.insertEnseignant(donnees);
	}

	@Override
	public void update(Enseignant donnees) {
		DaoTest.updateEnseignant(donnees);
	}

	@Override
	public void delete(Enseignant donnees) {
		return this.find(new RequeteSelectEnseignant());
	}

	@Override
	public Collection<Enseignant> findAll() {
		return DaoTest.selectEnseignant();
	}

	@Override
	public Enseignant findById(String... id) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Enseignant creerInstance(ResultSet curseur) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}
}
