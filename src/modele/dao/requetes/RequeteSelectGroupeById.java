package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.Groupe;

public class RequeteSelectGroupeById extends Requete<Groupe>{
	
	@Override
	public String requete() {
		return "SELECT * FROM groupe WHERE grpC = ?";
	}

	@Override
	public void parametres(PreparedStatement prSt, String... id) throws SQLException {
		prSt.setString(1, id[0]);
	}
	
	@Override
	public void parametres(PreparedStatement prSt, Groupe donnee) throws SQLException {
		prSt.setString(1, donnee.getGrpC());
	}

	
}
