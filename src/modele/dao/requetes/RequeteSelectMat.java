package modele.dao.requetes;

import modele.Mat;

public class RequeteSelectMat extends Requete<Mat>{
	public String requete() {
		return "SELECT * FROM mat";
	}
}
