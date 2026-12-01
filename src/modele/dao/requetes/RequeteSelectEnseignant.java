package modele.dao.requetes;

import modele.Enseignant;

public class RequeteSelectEnseignant extends Requete<Enseignant>{

	@Override
	public String requete() {
		return "SELECT * FROM enseignant";
	}

}
