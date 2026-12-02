package modele.dao.requetes;

import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.Mat;

public class RequeteSelectMatById extends Requete<Mat>{
	
	@Override
	public String requete() {
		return "SELECT * FROM mat WHERE matC = ?";
	}

	@Override
	public void parametres(PreparedStatement prSt, String... id) throws SQLException {
		prSt.setString(1, id[0]);
	}
	
	@Override
	public void parametres(PreparedStatement prSt, Mat donnee) throws SQLException {
		prSt.setString(1, donnee.getMatC());
	}
}
