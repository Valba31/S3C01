package modele;
import java.util.Collection;
import java.util.Objects;

public class Creneau {
	private String debsemC;
	private String jourC;
	private String heureDC;
	private String typeC;
	private String heureFC;
	private Groupe grpC;
	private Mat mat;
	private Collection<Salle> SalC;
	private Collection<Enseignant> EnsC;
	
	public Creneau(String debsemC, String jourC, String heureDC, String typeC, String heureFC, Mat mat, Groupe grpC) {
		super();
		this.debsemC = debsemC;
		this.jourC = jourC;
		this.heureDC = heureDC;
		this.typeC = typeC;
		this.heureFC = heureFC;
		this.grpC = grpC;
		this.mat = mat;
	}

	/**
	 * @return the debsemC
	 */
	public String getDebsemC() {
		return debsemC;
	}

	/**
	 * @param debsemC the debsemC to set
	 */
	public void setDebsemC(String debsemC) {
		this.debsemC = debsemC;
	}

	/**
	 * @return the jourC
	 */
	public String getJourC() {
		return jourC;
	}

	/**
	 * @param jourC the jourC to set
	 */
	public void setJourC(String jourC) {
		this.jourC = jourC;
	}

	/**
	 * @return the heureDC
	 */
	public String getHeureDC() {
		return heureDC;
	}

	/**
	 * @param heureDC the heureDC to set
	 */
	public void setHeureDC(String heureDC) {
		this.heureDC = heureDC;
	}

	/**
	 * @return the typeC
	 */
	public String getTypeC() {
		return typeC;
	}

	/**
	 * @param typeC the typeC to set
	 */
	public void setTypeC(String typeC) {
		this.typeC = typeC;
	}

	/**
	 * @return the heureFC
	 */
	public String getHeureFC() {
		return heureFC;
	}

	/**
	 * @param heureFC the heureFC to set
	 */
	public void setHeureFC(String heureFC) {
		this.heureFC = heureFC;
	}

	/**
	 * @return the grpC
	 */
	public Groupe getGrpC() {
		return grpC;
	}

	/**
	 * @param grpC the grpC to set
	 */
	public void setGrpC(Groupe grpC) {
		this.grpC = grpC;
	}

	/**
	 * @return the mat
	 */
	public Mat getMat() {
		return mat;
	}

	/**
	 * @param mat the mat to set
	 */
	public void setMat(Mat mat) {
		this.mat = mat;
	}

	/**
	 * @return the salC
	 */
	public Collection<Salle> getSalC() {
		return SalC;
	}

	/**
	 * @param salC the salC to set
	 */
	public void setSalC(Collection<Salle> salC) {
		SalC = salC;
	}

	/**
	 * @return the ensC
	 */
	public Collection<Enseignant> getEnsC() {
		return EnsC;
	}

	/**
	 * @param ensC the ensC to set
	 */
	public void setEnsC(Collection<Enseignant> ensC) {
		EnsC = ensC;
	}

	@Override
	public int hashCode() {
		return Objects.hash(debsemC, grpC, heureDC, jourC);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Creneau)) {
			return false;
		}
		Creneau other = (Creneau) obj;
		return Objects.equals(debsemC, other.debsemC) && Objects.equals(grpC, other.grpC)
				&& Objects.equals(heureDC, other.heureDC) && Objects.equals(jourC, other.jourC);
	}

	@Override
	public String toString() {
		return "Creneau [debsemC=" + debsemC + ", jourC=" + jourC + ", heureDC=" + heureDC + ", typeC=" + typeC
				+ ", heureFC=" + heureFC + ", grpC=" + grpC + ", mat=" + mat + ", SalC=" + SalC + ", EnsC=" + EnsC
				+ "]";
	}

	
}
