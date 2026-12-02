package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.Statut;

public class RequeteSelectStatutById extends Requete<Statut> {

	@Override
	public String requete() {
		return "SELECT * FROM statut WHERE grade = ?";
	}

	@Override
	public void parametres(PreparedStatement prSt, String... id) throws SQLException {
		prSt.setString(1, id[0]);
	}
	
	@Override
	public void parametres(PreparedStatement prSt, Statut donnee) throws SQLException {
		prSt.setString(1, donnee.getGrade());
	}
}
