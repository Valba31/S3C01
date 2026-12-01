package modele;
import java.util.Collection;
import java.util.Objects;

public class Groupe {
	private String grpC;
	private int eff;
	private String anneeC;
	
	public Groupe(String grpC, int eff, String anneeC) {
		super();
		this.grpC = grpC;
		this.eff = eff;
		this.anneeC = anneeC;
	}

	/**
	 * @return the grpC
	 */
	public String getGrpC() {
		return grpC;
	}

	/**
	 * @param grpC the grpC to set
	 */
	public void setGrpC(String grpC) {
		this.grpC = grpC;
	}

	/**
	 * @return the eff
	 */
	public int getEff() {
		return eff;
	}

	/**
	 * @param eff the eff to set
	 */
	public void setEff(int eff) {
		this.eff = eff;
	}

	/**
	 * @return the anneeC
	 */
	public String getAnneeC() {
		return anneeC;
	}

	/**
	 * @param anneeC the anneeC to set
	 */
	public void setAnneeC(String anneeC) {
		this.anneeC = anneeC;
	}

	@Override
	public int hashCode() {
		return Objects.hash(grpC);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Groupe)) {
			return false;
		}
		Groupe other = (Groupe) obj;
		return Objects.equals(grpC, other.grpC);
	}

	@Override
	public String toString() {
		return "Groupe [grpC=" + grpC + ", eff=" + eff + ", anneeC=" + anneeC + "]";
	} 
	
}
