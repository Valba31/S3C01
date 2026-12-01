package modele;
import java.util.Collection;
import java.util.Objects;

public class Enseignant {
	private String idEnseign;
	private String nom;
	private String prenom;
	private float nbHDisp;
	private Statut statut;
	
	public Enseignant(String idEnseign, String nom, String prenom, float nbHDisp, Statut statut) {
		super();
		this.idEnseign = idEnseign;
		this.nom = nom;
		this.prenom = prenom;
		this.nbHDisp = nbHDisp;
		this.statut = statut;
	}

	/**
	 * @return the idEnseign
	 */
	public String getIdEnseign() {
		return idEnseign;
	}

	/**
	 * @param idEnseign the idEnseign to set
	 */
	public void setIdEnseign(String idEnseign) {
		this.idEnseign = idEnseign;
	}

	/**
	 * @return the nom
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * @param nom the nom to set
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}

	/**
	 * @return the prenom
	 */
	public String getPrenom() {
		return prenom;
	}

	/**
	 * @param prenom the prenom to set
	 */
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	/**
	 * @return the nbHDisp
	 */
	public float getNbHDisp() {
		return nbHDisp;
	}

	/**
	 * @param nbHDisp the nbHDisp to set
	 */
	public void setNbHDisp(float nbHDisp) {
		this.nbHDisp = nbHDisp;
	}

	/**
	 * @return the statut
	 */
	public Statut getStatut() {
		return statut;
	}

	/**
	 * @param statut the statut to set
	 */
	public void setStatut(Statut statut) {
		this.statut = statut;
	}

	@Override
	public int hashCode() {
		return Objects.hash(idEnseign);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Enseignant)) {
			return false;
		}
		Enseignant other = (Enseignant) obj;
		return Objects.equals(idEnseign, other.idEnseign);
	}

	@Override
	public String toString() {
		return "Enseignant [idEnseign=" + idEnseign + ", nom=" + nom + ", prenom=" + prenom + ", nbHDisp=" + nbHDisp
				+ ", statut=" + statut + "]";
	}
}
