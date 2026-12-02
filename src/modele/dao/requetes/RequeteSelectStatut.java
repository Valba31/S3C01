package modele.dao.requetes;

import modele.Statut;

public class RequeteSelectStatut extends Requete<Statut>{
	public String requete() {
		return "SELECT * FROM statut";
	}

}
