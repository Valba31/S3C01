package controleur;

import java.sql.SQLException;
import java.util.Collection;

import javax.swing.JTable;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import modele.Creneau;
import modele.Enseignant;
import modele.Groupe;
import modele.Mat;
import modele.Salle;
import modele.dao.Dao;
import modele.dao.DaoCreneau;
import modele.dao.DaoEnseignant;
import modele.dao.DaoMat;
import modele.dao.DaoSalle;
import vue.AfficherCreneau;

public class GestionTableCreneau implements ListSelectionListener {
	private AfficherCreneau afficherCreneau;
	private Dao<Creneau> daoCreneau = new DaoCreneau();
	private Dao<Mat> daoMatiere = new DaoMat();
	private Dao<Salle> daoSalle = new DaoSalle();
	private Dao<Enseignant> daoEnseignant = new DaoEnseignant();
	
	public GestionTableCreneau(AfficherCreneau afficherCreneau) {
		this.afficherCreneau = afficherCreneau;
	}

	@Override
	public void valueChanged(ListSelectionEvent e) {
		JTable tableCreneau = this.afficherCreneau.getTableCreneau();
		int numeroLigne = tableCreneau.getSelectedRow();
		
		if (numeroLigne < 0) {
			viderTable(this.afficherCreneau.getTableMatiere());
			viderTable(this.afficherCreneau.getTableSalle());
			viderTable(this.afficherCreneau.getTableEnseignant());
		} else {
			String debSemC = (String) tableCreneau.getValueAt(numeroLigne, 0);
			String jourC = (String) tableCreneau.getValueAt(numeroLigne, 1);
			String heureDC = (String) tableCreneau.getValueAt(numeroLigne, 2);
			Groupe groupe = (Groupe) tableCreneau.getValueAt(numeroLigne, 5);
			String grpC = groupe.getGrpC();
			
			Creneau creneauSelectionne;
			try {
				creneauSelectionne = daoCreneau.findById(debSemC, jourC, heureDC, grpC);
				viderTable(this.afficherCreneau.getTableMatiere());
				viderTable(this.afficherCreneau.getTableSalle());
				viderTable(this.afficherCreneau.getTableEnseignant());
				
				if (creneauSelectionne.getMat() != null) {
					JTable tableMat = this.afficherCreneau.getTableMatiere();
					tableMat.setValueAt(creneauSelectionne.getMat().getMatC(), 0, 0);
					tableMat.setValueAt(creneauSelectionne.getMat().getIntC(), 0, 1);
				}
				
				if (creneauSelectionne.getSalC() != null ) {
					Collection<Salle> salle = creneauSelectionne.getSalC();
					JTable tableSalle = this.afficherCreneau.getTableSalle();
					int ligneSalle = 0;
					for (Salle s : salle) {
						tableSalle.setValueAt(s.getNSalle(), ligneSalle, 0);
						tableSalle.setValueAt(s.getTSal(), ligneSalle, 1);
						tableSalle.setValueAt(s.getCapacite(), ligneSalle, 2);
						
						ligneSalle ++;
					}
				}
				
				if (creneauSelectionne.getEnsC() != null) {
					Collection<Enseignant> ens = creneauSelectionne.getEnsC();
					JTable tableEns = this.afficherCreneau.getTableEnseignant();
					int ligneEns = 0;
					for (Enseignant enseignant : ens) {
						tableEns.setValueAt(enseignant.getIdEnseign(), ligneEns, 0);
						tableEns.setValueAt(enseignant.getNom(), ligneEns, 1);
						tableEns.setValueAt(enseignant.getPrenom(), ligneEns, 2);
						tableEns.setValueAt(enseignant.getStatut(), ligneEns, 3);
						
						ligneEns ++;
					}
				}
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			
			
		}
		
	}
	
	public static void viderTable (JTable jTable) {
		int nbLigne = jTable.getRowCount();
		int nbColonne = jTable.getColumnCount();
		
		for (int i = 0; i < nbLigne; i++) {
			for (int j = 0; j < nbColonne; j++) {
				jTable.setValueAt(null, i, j);
			}
		}
	}

}
