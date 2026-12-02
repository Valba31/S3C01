package modele.dao.requetes;

import modele.Groupe;

public class RequeteSelectGroupe extends Requete<Groupe>{
	public String requete() {
		return "SELECT * FROM groupe";
	}
}
