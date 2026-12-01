package modele;
import java.util.Collection;
import java.util.Objects;

public class Salle {
	private String nSalle;
	private String tSal;
	private int capacite;
	
	public Salle(String nSalle, String tSal, int capacite) {
		super();
		this.nSalle = nSalle;
		this.tSal = tSal;
		this.capacite = capacite;
	}

	/**
	 * @return the nSalle
	 */
	public String getNSalle() {
		return nSalle;
	}

	/**
	 * @param nSalle the nSalle to set
	 */
	public void setNSalle(String nSalle) {
		this.nSalle = nSalle;
	}

	/**
	 * @return the tSal
	 */
	public String getTSal() {
		return tSal;
	}

	/**
	 * @param tSal the tSal to set
	 */
	public void setTSal(String tSal) {
		this.tSal = tSal;
	}

	/**
	 * @return the capacite
	 */
	public int getCapacite() {
		return capacite;
	}

	/**
	 * @param capacite the capacite to set
	 */
	public void setCapacite(int capacite) {
		this.capacite = capacite;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nSalle);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Salle)) {
			return false;
		}
		Salle other = (Salle) obj;
		return Objects.equals(nSalle, other.nSalle);
	}

	@Override
	public String toString() {
		return "Salle [nSalle=" + nSalle + ", tSal=" + tSal + ", capacite=" + capacite + "]";
	}
}
