package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;

import modele.Creneau;
import modele.Groupe;
import modele.Mat;
import modele.dao.requetes.RequeteSelectCreneau;
import modele.dao.requetes.RequeteSelectCreneauById;

public class DaoCreneau extends DaoModele<Creneau> implements Dao<Creneau>{
	@Override
	public void create(Creneau donnees) {
		DaoTest.insertCreneau(donnees);
	}

	@Override
	public void update(Creneau donnees) {
		DaoTest.updateCreneau(donnees);
	}

	@Override
	public void delete(Creneau donnees) {
		DaoTest.deleteCreneau(donnees);
	}

	@Override
	public Collection<Creneau> findAll() throws SQLException {
		return this.find(new RequeteSelectCreneau());
	}

	@Override
	public Creneau findById(String... id) throws SQLException {
		return this.findById(new RequeteSelectCreneauById(), id);
	}

	@Override
	protected Creneau creerInstance(ResultSet curseur) throws SQLException {
		String debsemc = curseur.getDate("DEBSEMC").toString();
		String jourc = curseur.getString("JOURC");
		String heuredc = curseur.getString("HEUREDC");
		String typec = curseur.getString("TYPEC");
		String heurefc = curseur.getString("HEUREFC");
		
		DaoGroupe daoGroupe = new DaoGroupe();
		Groupe groupe = null;
		String grpc = curseur.getString("GRPC");
		if(grpc != null) {
			groupe = daoGroupe.findById(grpc);
		}
		
		DaoMat daoMat = new DaoMat();
		Mat mat = null;
		String matc = curseur.getString("MATC");
		if (matc != null) {
			mat = daoMat.findById(matc);
		}
		
		return new Creneau(debsemc, jourc, heuredc, typec, heurefc, mat, groupe);
	}

}
