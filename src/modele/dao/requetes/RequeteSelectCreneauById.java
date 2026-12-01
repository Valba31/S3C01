package modele.dao.requetes;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import modele.Creneau;

public class RequeteSelectCreneauById extends Requete<Creneau> {

	@Override
	public String requete() {
		return "SELECT * FROM creneau WHERE debsemc = ? AND jourc = ? AND heuredc = ? AND grpc = ?";
	}
	
	@Override
	public void parametres(PreparedStatement prSt, String... id) throws SQLException {
		prSt.setDate(1, Date.valueOf(id[0]));
		prSt.setString(2, id[1]);
		prSt.setString(3, id[2]);
		prSt.setString(4, id[3]);
	}
	
	@Override
	public void parametres(PreparedStatement prSt, Creneau donnee) throws SQLException {
		prSt.setDate(1, Date.valueOf(donnee.getDebsemC()));
		prSt.setString(2, donnee.getJourC());
		prSt.setString(3, donnee.getHeureDC());
		prSt.setString(4, donnee.getGrpC().getGrpC());
	}

}
