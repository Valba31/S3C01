package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import modele.Creneau;
import modele.Groupe;
import modele.Mat;
import modele.dao.DaoCreneau;
import modele.dao.DaoGroupe;
import vue.SaisirCreneau;

public class GestionSaisirCreneau implements ActionListener {
	private SaisirCreneau saisirCreneau;
	private JTable jtable;
	private DaoGroupe daoGroupe = new DaoGroupe();
	private DaoCreneau daoCreneau = new DaoCreneau();
	
	public GestionSaisirCreneau(SaisirCreneau saisirCreneau, JTable jtable) {
		this.saisirCreneau = saisirCreneau;
		this.jtable = jtable;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if ((e.getSource()) == this.saisirCreneau.getBoutonInserer()) {
			DefaultTableModel modele = (DefaultTableModel) jtable.getModel();
			String debSemC = this.saisirCreneau.getTextFieldDebSemC().getText();
			String jourC = (String) this.saisirCreneau.getTextFieldJourC().getText();
			String heureDC = (String) this.saisirCreneau.getTextFieldHeureDC().getText();
			String heureFC = (String) this.saisirCreneau.getTextFieldHeureFC().getText();
			String typeC = (String) this.saisirCreneau.getTextFieldTypeC().getText();
			String idGroupe = (String) this.saisirCreneau.getTextFieldIdGrpC().getText();
			Groupe grpC;
			Mat mat = null;
			try {
				grpC = this.daoGroupe.findById(idGroupe);
				
				Creneau nouveauCreneau = new Creneau(debSemC, jourC, heureDC, typeC, heureFC, mat, grpC);
				this.daoCreneau.create(nouveauCreneau);
				
				DefaultTableModel mdl = (DefaultTableModel) jtable.getModel();
				mdl.addRow(new Object[6]);
				int numLigne = mdl.getRowCount() - 1;
				
				this.jtable.setValueAt(nouveauCreneau.getDebsemC(), numLigne, 0);
				this.jtable.setValueAt(nouveauCreneau.getJourC(), numLigne, 1);
				this.jtable.setValueAt(nouveauCreneau.getHeureDC(), numLigne, 2);
				this.jtable.setValueAt(nouveauCreneau.getHeureFC(), numLigne, 3);
				this.jtable.setValueAt(nouveauCreneau.getTypeC(), numLigne, 4);
				this.jtable.setValueAt(nouveauCreneau.getGrpC(), numLigne, 5);
				
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}			
			
			this.saisirCreneau.dispose();
			
		} else if ((e.getSource()) == this.saisirCreneau.getBoutonAnnuler3()) {
			this.saisirCreneau.dispose();
		}
	}

}
