package modele;
import java.sql.SQLException;

import modele.Creneau;
import modele.Groupe;
import modele.Mat;
import modele.dao.DaoCreneau;
public class Test {
	public static void main(String[] args) throws SQLException {
		DaoCreneau dao = new DaoCreneau() ;
		System.out.println("\n---- Test de la methode findAll de DaoCreneau-------\n") ;
		for (Creneau cr : dao.findAll()) {
			System.out.println(cr.toString());
		}
		System.out.println("\n---- Test de la methode findById de DaoCreneau-------\n") ;
		System.out.println(dao.findById("19/09/16", "jeudi", "08:00", "InAS")) ;
		System.out.println("\n---- Test de la methode create de DaoCreneau-------\n") ;
		String fS2 = "S2" ;
		Groupe grp = new Groupe("InS1BUT1", 15, fS2) ;
		Creneau cr = new Creneau("02/10/22", "lundi", "08:00", "CM", "09:30",
				null, grp) ;
		dao.create(cr) ;
		System.out.println(dao.findById("02/10/22", "lundi", "08:00", grp.getGrpC())) ;
		System.out.println("\n---- Test de la methode update de DaoCreneau-------\n") ;
		Mat mat = new Mat("InTest", "Matiere test") ;
		Creneau cr1 = new Creneau("02/10/22", "lundi", "08:00", "CM", "09:30",
				mat, grp) ;
		dao.update(cr1) ;
		System.out.println(dao.findById("02/10/22", "lundi", "08:00", grp.getGrpC())) ;
		System.out.println("\n---- Test de la methode delete de DaoCreneau-------\n") ;
		Creneau cr2 = new Creneau("02/10/22", "lundi", "08:00", "CM", "09:30",
				mat, grp) ;
		dao.delete(cr2) ;
		System.out.println(dao.findById("02/10/22", "lundi", "08:00", grp.getGrpC())) ;
	}
}