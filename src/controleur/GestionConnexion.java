package controleur;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;

import javax.swing.JOptionPane;

import modele.dao.UtOracleDataSource;
import vue.Connexion;
import vue.FenetrePrincipale;

public class GestionConnexion implements ActionListener {
	private Connexion connexion;
	
	
	public GestionConnexion (Connexion connexion) {
		this.connexion = connexion;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if ((e.getSource()) == this.connexion.getBoutonConnecter()) {
			FenetrePrincipale fenetreMere = (FenetrePrincipale) this.connexion.getTopLevelAncestor();
			
			String login = this.connexion.getValeurChLogin();
			String mdp = this.connexion.getValeurPasswordField();
			
			try {
				UtOracleDataSource.creerAcces(login, mdp);
				
				fenetreMere.setEstConnecte(true);
				fenetreMere.activerItems(true);
				this.connexion.dispose();
				
			} catch (SQLException e1) {
				JOptionPane.showMessageDialog(
						this.connexion,
						"login ou mot de passe incorrect",
						"Erreur de connexion",
						JOptionPane.ERROR_MESSAGE);
			}
			
		} else if ((e.getSource()) == this.connexion.getBoutonAnnuler()) {
			this.connexion.dispose();
		}
	}

}
