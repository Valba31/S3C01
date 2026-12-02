package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.Salle;

public class RequeteSelectSalleById extends Requete<Salle>{
	
	@Override
	public String requete() {
		return "SELECT * FROM salle WHERE nSalle = ?";
	}

	@Override
	public void parametres(PreparedStatement prSt, String... id) throws SQLException {
		prSt.setString(1, id[0]);
	}
	
	@Override
	public void parametres(PreparedStatement prSt, Salle donnee) throws SQLException {
		prSt.setString(1, donnee.getNSalle());
	}

}
