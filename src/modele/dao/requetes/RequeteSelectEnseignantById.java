package modele.dao.requetes;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.Creneau;
import modele.Enseignant;
import modele.Statut;

public class RequeteSelectEnseignantById extends Requete<Enseignant> {

	@Override
	public String requete() {
		return "SELECT * FROM creneau WHERE idenseign = ?";
	}
	
	@Override
	public void parametres(PreparedStatement prSt, String... id) throws SQLException {
		prSt.setString(1, id[0]);
	}
	
	@Override
	public void parametres(PreparedStatement prSt, Enseignant donnee) throws SQLException {
		prSt.setString(1, donnee.getIdEnseign());
	}

}

