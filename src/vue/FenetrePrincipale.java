package vue;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import controleur.GestionFenetrePrincipale;

import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class FenetrePrincipale extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JMenuItem ItemMenuQuitter;
	private JMenuItem ItemMenuConnecter;
	private JMenuItem ItemMenuDéconnecter;
	private JMenuItem ItemMenuCreneau;
	private boolean estConnecte;
	private GestionFenetrePrincipale gestionClic;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FenetrePrincipale frame = new FenetrePrincipale();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FenetrePrincipale() {
		gestionClic = new GestionFenetrePrincipale(this);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 793, 552);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JMenuBar menuBar = new JMenuBar();
		menuBar.setBounds(10, 10, 217, 40);
		contentPane.add(menuBar);
		
		JMenu MenuFichier = new JMenu("Fichier");
		menuBar.add(MenuFichier);
		
		this.ItemMenuQuitter = new JMenuItem("Quitter");
		ItemMenuQuitter.addActionListener(this.gestionClic);
		MenuFichier.add(ItemMenuQuitter);
		
		JMenu MenuConnexion = new JMenu("Connexion");
		menuBar.add(MenuConnexion);
		
		this.ItemMenuConnecter = new JMenuItem("Connecter");
		ItemMenuConnecter.addActionListener(this.gestionClic);
		MenuConnexion.add(ItemMenuConnecter);
		
		this.ItemMenuDéconnecter = new JMenuItem("Déconnecter");
		ItemMenuDéconnecter.addActionListener(this.gestionClic);
		MenuConnexion.add(ItemMenuDéconnecter);
		
		JMenu MenuAffichage = new JMenu("Affichage");
		menuBar.add(MenuAffichage);
		
		this.ItemMenuCreneau = new JMenuItem("Creneau");
		ItemMenuCreneau.addActionListener(this.gestionClic);
		MenuAffichage.add(ItemMenuCreneau);
		
		this.activerItems(estConnecte);

	}
	
	/**
	 * @return the itemMenuQuitter
	 */
	public JMenuItem getItemMenuQuitter() {
		return ItemMenuQuitter;
	}

	/**
	 * @return the itemMenuConnecter
	 */
	public JMenuItem getItemMenuConnecter() {
		return ItemMenuConnecter;
	}

	/**
	 * @return the itemMenuDéconnecter
	 */
	public JMenuItem getItemMenuDéconnecter() {
		return ItemMenuDéconnecter;
	}

	/**
	 * @return the itemMenuCreneau
	 */
	public JMenuItem getItemMenuCreneau() {
		return ItemMenuCreneau;
	}

	public boolean getEstConnecte() {
		return this.estConnecte;
	}
	
	public void setEstConnecte(boolean estConnecte) {
		this.estConnecte = estConnecte;
	}
	
	public void activerItems(boolean actif) {
		this.ItemMenuDéconnecter.setEnabled(actif);
		this.ItemMenuCreneau.setEnabled(actif);
	}
	
	
}
