package modele;
import java.util.Collection;
import java.util.Objects;

public class Statut {
	private String grade;
	private float nbHeureSt;
	
	public Statut(String grade, float nbHeureSt) {
		this.grade = grade;
		this.nbHeureSt = nbHeureSt;
	}

	/**
	 * @return the grade
	 */
	public String getGrade() {
		return grade;
	}

	/**
	 * @param grade the grade to set
	 */
	public void setGrade(String grade) {
		this.grade = grade;
	}

	/**
	 * @return the nbHeureSt
	 */
	public float getNbHeurSt() {
		return nbHeureSt;
	}

	/**
	 * @param nbHeureSt the nbHeureSt to set
	 */
	public void setNbHeurSt(float nbHeureSt) {
		this.nbHeureSt = nbHeureSt;
	}

	@Override
	public int hashCode() {
		return Objects.hash(grade);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Statut)) {
			return false;
		}
		Statut other = (Statut) obj;
		return Objects.equals(grade, other.grade);
	}

	@Override
	public String toString() {
		return "Statut [grade=" + grade + ", nbHeureSt=" + nbHeureSt + "]";
	}
	
}
