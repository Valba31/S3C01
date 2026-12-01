package modele;
import java.util.Collection;
import java.util.Objects;

public class Mat {
	private String matC;
	private String intC;
	
	public Mat(String matC, String intC) {
		super();
		this.matC = matC;
		this.intC = intC;
	}

	/**
	 * @return the matC
	 */
	public String getMatC() {
		return matC;
	}

	/**
	 * @param matC the matC to set
	 */
	public void setMatC(String matC) {
		this.matC = matC;
	}

	/**
	 * @return the intC
	 */
	public String getIntC() {
		return intC;
	}

	/**
	 * @param intC the intC to set
	 */
	public void setIntC(String intC) {
		this.intC = intC;
	}

	@Override
	public int hashCode() {
		return Objects.hash(matC);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj) {
			return true;
		}
		if (!(obj instanceof Mat)) {
			return false;
		}
		Mat other = (Mat) obj;
		return Objects.equals(matC, other.matC);
	}

	@Override
	public String toString() {
		return "Mat [matC=" + matC + ", intC=" + intC + "]";
	}
}
