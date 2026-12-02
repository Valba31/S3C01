package modele.dao.requetes;

import modele.Creneau;

public class RequeteSelectCreneau extends Requete<Creneau>{
	public String requete() {
		return "SELECT * FROM creneau WHERE rownum < 20";
	}
}
