package modele.dao.requetes;

import modele.Salle;

public class RequeteSelectSalle extends Requete<Salle>{
	
	public String requete() {
		return "SELECT * FROM salle";
	}

}
