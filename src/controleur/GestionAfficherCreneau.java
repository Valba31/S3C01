package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.Collection;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import modele.Creneau;
import modele.Groupe;
import modele.Mat;
import modele.dao.Dao;
import modele.dao.DaoCreneau;
import vue.AfficherCreneau;
import vue.FenetrePrincipale;
import vue.SaisirCreneau;

public class GestionAfficherCreneau implements ActionListener {
	private AfficherCreneau afficherCreneau;
	private Dao<Creneau> dao = new DaoCreneau();
	
	public GestionAfficherCreneau(AfficherCreneau afficherCreneau) {
		this.afficherCreneau = afficherCreneau;
		
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if ((e.getSource()) == this.afficherCreneau.getBoutonCharger()) {
			Collection<Creneau> listeCreneaux;
			try {
				listeCreneaux = this.dao.findAll();
				DefaultTableModel modele = (DefaultTableModel) this.afficherCreneau.getTableCreneau().getModel();
				modele.setRowCount(listeCreneaux.size());
				
				int indexLigne = 0;
				for (Creneau c : listeCreneaux) {
					this.ecrireLigneTableCreneau(c, indexLigne);
					indexLigne++;
				}
			} catch (SQLException e1) {
				e1.printStackTrace();
			}
			
			
		} else if ((e.getSource()) == this.afficherCreneau.getBoutonInserer()) {
			JTable laTable = this.afficherCreneau.getTableCreneau();
			SaisirCreneau saisirCreneau = new SaisirCreneau(laTable);
			FenetrePrincipale fenetreMere = (FenetrePrincipale) this.afficherCreneau.getTopLevelAncestor();
			fenetreMere.getLayeredPane().add(saisirCreneau);
			saisirCreneau.setVisible(true);
			saisirCreneau.moveToFront();
			
		} else if ((e.getSource()) == this.afficherCreneau.getBoutonMAJ()) {
			JTable laTable = this.afficherCreneau.getTableCreneau();
			int numeroLigne = laTable.getSelectedRow();
			
			if (numeroLigne >= 0) {
				String debSemC = (String) laTable.getValueAt(numeroLigne, 0);
				String jourC = (String) laTable.getValueAt(numeroLigne, 1);
				String heureDC = (String) laTable.getValueAt(numeroLigne, 2);
				Groupe groupe = (Groupe) laTable.getValueAt(numeroLigne, 5);
				String grpC = groupe.getGrpC();
				
				Creneau ancienCreneau;
				try {
					ancienCreneau = this.dao.findById(debSemC, jourC, heureDC, grpC);
					Creneau ligneModifiee = lireLigneTableCreneau(numeroLigne);
					
					if (ancienCreneau != null) {
						ancienCreneau.setTypeC(ligneModifiee.getTypeC());
						ancienCreneau.setHeureFC(ligneModifiee.getHeureFC());
						this.dao.update(ancienCreneau);
					}
				} catch (SQLException e1) {
					e1.printStackTrace();
				}
				
			}
			
		} else if ((e.getSource()) == this.afficherCreneau.getBoutonSupprimer()) {
			JTable laTable = this.afficherCreneau.getTableCreneau();
			int numeroLigne = laTable.getSelectedRow();
			
			if (numeroLigne >= 0) {
				String debSemC = (String) laTable.getValueAt(numeroLigne, 0);
				String jourC = (String) laTable.getValueAt(numeroLigne, 1);
				String heureDC = (String) laTable.getValueAt(numeroLigne, 2);
				Groupe groupe = (Groupe) laTable.getValueAt(numeroLigne, 5);
				String grpC = groupe.getGrpC();
				
				Creneau creneauSupp;
				try {
					creneauSupp = this.dao.findById(debSemC, jourC, heureDC, grpC);
					this.dao.delete(creneauSupp);
				} catch (SQLException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
				
				DefaultTableModel modele = (DefaultTableModel) laTable.getModel();
				modele.removeRow(numeroLigne);
				
				GestionTableCreneau.viderTable(this.afficherCreneau.getTableMatiere());
				GestionTableCreneau.viderTable(this.afficherCreneau.getTableSalle());
				GestionTableCreneau.viderTable(this.afficherCreneau.getTableEnseignant());
			}
		} else if ((e.getSource()) == this.afficherCreneau.getBoutonAnnuler2()) {
			this.afficherCreneau.dispose();
		}
	}
	
	public Creneau lireLigneTableCreneau(int numeroLigne) {
		JTable table = this.afficherCreneau.getTableCreneau();
		
		String debSemC = (String) table.getValueAt(numeroLigne, 0);
		String jourC = (String) table.getValueAt(numeroLigne, 1);
	    String heureDC = (String) table.getValueAt(numeroLigne, 2);
	    String typeC = (String) table.getValueAt(numeroLigne, 3);
	    String heureFC = (String) table.getValueAt(numeroLigne, 4);
	    Groupe idGrpC = (Groupe) table.getValueAt(numeroLigne, 5);
	    Mat matC = (Mat) table.getValueAt(numeroLigne, 6);
	    
	    return new Creneau(debSemC, jourC, heureDC, typeC, heureFC, matC, idGrpC);	
	}
	
	public void ecrireLigneTableCreneau(Creneau creneau, int numeroLigne) {
		JTable table = this.afficherCreneau.getTableCreneau();
		
		table.setValueAt(creneau.getDebsemC(), numeroLigne, 0);
		table.setValueAt(creneau.getJourC(), numeroLigne, 1);
		table.setValueAt(creneau.getHeureDC(), numeroLigne, 2);
		table.setValueAt(creneau.getTypeC(), numeroLigne, 3);
		table.setValueAt(creneau.getHeureFC(), numeroLigne, 4);
		table.setValueAt(creneau.getGrpC(), numeroLigne, 5);
	}

}
