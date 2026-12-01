package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import vue.AfficherCreneau;
import vue.Connexion;
import vue.FenetrePrincipale;

public class GestionFenetrePrincipale implements ActionListener {
	private FenetrePrincipale fenetrePrincipale;
	
	public GestionFenetrePrincipale(FenetrePrincipale fenetrePrincipale) {
		this.fenetrePrincipale = fenetrePrincipale;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if ((e.getSource()) == this.fenetrePrincipale.getItemMenuQuitter()) {
			this.fenetrePrincipale.dispose();
			
		} else if ((e.getSource()) == this.fenetrePrincipale.getItemMenuConnecter()) {
			Connexion fenetreConnexion = new Connexion();
			this.fenetrePrincipale.getLayeredPane().add(fenetreConnexion);
			fenetreConnexion.setVisible(true);
			this.fenetrePrincipale.getItemMenuConnecter().setEnabled(false);
			
		} else if ((e.getSource()) == this.fenetrePrincipale.getItemMenuDéconnecter()) {
			this.fenetrePrincipale.setEstConnecte(false);
			this.fenetrePrincipale.getItemMenuDéconnecter().setEnabled(false);
			this.fenetrePrincipale.getItemMenuConnecter().setEnabled(true);
			
		} else if ((e.getSource()) == this.fenetrePrincipale.getItemMenuCreneau()) {
			AfficherCreneau fenetreCreneau = new AfficherCreneau();
			this.fenetrePrincipale.getLayeredPane().add(fenetreCreneau);
			fenetreCreneau.setVisible(true);
		}
	}

}
