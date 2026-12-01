package vue;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JTextField;

import controleur.GestionConnexion;

import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Connexion extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldLogin;
	private JTextField textFieldMdp;
	private JButton BoutonConnecter;
	private JButton BoutonAnnuler;
	private GestionConnexion gestionClic;

	/**
	 * Create the frame.
	 */
	public Connexion() {
		gestionClic = new GestionConnexion(this);
		
		setBounds(100, 100, 450, 300);
		getContentPane().setLayout(null);
		
		textFieldLogin = new JTextField();
		textFieldLogin.setBounds(108, 57, 169, 18);
		getContentPane().add(textFieldLogin);
		textFieldLogin.setColumns(10);
		
		textFieldMdp = new JTextField();
		textFieldMdp.setBounds(108, 100, 169, 18);
		getContentPane().add(textFieldMdp);
		textFieldMdp.setColumns(10);
		
		JLabel LabelLogin = new JLabel("Login :");
		LabelLogin.setFont(new Font("Tahoma", Font.PLAIN, 12));
		LabelLogin.setBounds(10, 59, 53, 12);
		getContentPane().add(LabelLogin);
		
		JLabel LabelMDP = new JLabel("Mot de passe :");
		LabelMDP.setFont(new Font("Tahoma", Font.PLAIN, 12));
		LabelMDP.setBounds(10, 102, 88, 12);
		getContentPane().add(LabelMDP);
		
		this.BoutonConnecter = new JButton("Connecter");
		BoutonConnecter.addActionListener(this.gestionClic);
		BoutonConnecter.setBounds(60, 149, 84, 20);
		getContentPane().add(BoutonConnecter);
		
		this.BoutonAnnuler = new JButton("Annuler");
		BoutonAnnuler.addActionListener(this.gestionClic);
		BoutonAnnuler.setBounds(178, 149, 84, 20);
		getContentPane().add(BoutonAnnuler);

	}
	

	public String getValeurChLogin() {
		return textFieldLogin.getText();
	}

	public String getValeurPasswordField() {
		return textFieldMdp.getText();
	}


	public JButton getBoutonConnecter() {
		return BoutonConnecter;
	}


	public JButton getBoutonAnnuler() {
		return BoutonAnnuler;
	}

	
}
