package vue;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

import controleur.GestionAfficherCreneau;
import controleur.GestionTableCreneau;
import modele.dao.DaoCreneau;

import java.awt.Font;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AfficherCreneau extends JInternalFrame{

	private static final long serialVersionUID = 1L;
	private JTable TableCreneau;
	private JTable TableMatiere;
	private JTable TableSalle;
	private JTable TableEnseignant;
	private JButton BoutonCharger;
	private JButton BoutonInserer;
	private JButton BoutonMAJ;
	private JButton BoutonSupprimer;
	private JButton BoutonAnnuler2;
	private GestionAfficherCreneau gestionClic;
	private GestionTableCreneau gestionTable;
	private DaoCreneau dao;

	/**
	 * Create the frame.
	 */
	public AfficherCreneau() {
		gestionClic = new GestionAfficherCreneau(this);
		gestionTable = new GestionTableCreneau(this);
		
		setBounds(100, 100, 613, 366);
		getContentPane().setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 10, 577, 90);
		getContentPane().add(scrollPane);
		
		TableCreneau = new JTable();
		TableCreneau.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
				{null, null, null, null, null, null},
			},
			new String[] {
				"Debsemc", "JourC", "HeureDC", "HeureFC", "TypeC", "GrpC"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, false, false, true, true, false
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		scrollPane.setViewportView(TableCreneau);
		TableCreneau.setToolTipText("");
		this.TableCreneau.getSelectionModel().addListSelectionListener(this.gestionTable);
		
		JScrollPane jsp2 = new JScrollPane();
		jsp2.setBounds(10, 109, 213, 41);
		getContentPane().add(jsp2);
		
		TableMatiere = new JTable();
		TableMatiere.setEnabled(false);
		jsp2.setViewportView(TableMatiere);
		TableMatiere.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null},
				{null, null},
				{null, null},
				{null, null},
			},
			new String[] {
				"MatC", "IntC"
			}
		));
		
		JScrollPane jsp = new JScrollPane();
		jsp.setBounds(345, 110, 242, 77);
		getContentPane().add(jsp);
		
		TableSalle = new JTable();
		TableSalle.setEnabled(false);
		TableSalle.setFont(new Font("Tahoma", Font.PLAIN, 8));
		jsp.setViewportView(TableSalle);
		TableSalle.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null},
				{null, null, null},
				{null, null, null},
				{null, null, null},
				{null, null, null},
				{null, null, null},
			},
			new String[] {
				"NSalle", "TSal", "Capacite"
			}
		));
		
		JScrollPane scrollPane_3 = new JScrollPane();
		scrollPane_3.setBounds(10, 166, 307, 70);
		getContentPane().add(scrollPane_3);
		
		TableEnseignant = new JTable();
		TableEnseignant.setEnabled(false);
		scrollPane_3.setViewportView(TableEnseignant);
		TableEnseignant.setModel(new DefaultTableModel(
			new Object[][] {
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
				{null, null, null, null},
			},
			new String[] {
				"IdEnseign", "Nom", "Prenom", "Statut"
			}
		));
		
		this.BoutonCharger = new JButton("Charger");
		BoutonCharger.addActionListener(this.gestionClic);
		BoutonCharger.setFont(new Font("Tahoma", Font.PLAIN, 8));
		BoutonCharger.setBounds(10, 240, 69, 20);
		getContentPane().add(BoutonCharger);
		
		this.BoutonInserer = new JButton("Inserer");
		BoutonInserer.addActionListener(this.gestionClic);
		BoutonInserer.setFont(new Font("Tahoma", Font.PLAIN, 8));
		BoutonInserer.setBounds(89, 240, 69, 20);
		getContentPane().add(BoutonInserer);
		
		this.BoutonMAJ = new JButton("Mise à jour");
		BoutonMAJ.addActionListener(this.gestionClic);
		BoutonMAJ.setFont(new Font("Tahoma", Font.PLAIN, 8));
		BoutonMAJ.setBounds(169, 240, 69, 20);
		getContentPane().add(BoutonMAJ);
		
		this.BoutonSupprimer = new JButton("Supprimer");
		BoutonSupprimer.addActionListener(this.gestionClic);
		BoutonSupprimer.setFont(new Font("Tahoma", Font.PLAIN, 8));
		BoutonSupprimer.setBounds(248, 240, 69, 20);
		getContentPane().add(BoutonSupprimer);
		
		this.BoutonAnnuler2 = new JButton("Annuler");
		BoutonAnnuler2.addActionListener(this.gestionClic);
		BoutonAnnuler2.setFont(new Font("Tahoma", Font.PLAIN, 8));
		BoutonAnnuler2.setBounds(327, 240, 68, 20);
		getContentPane().add(BoutonAnnuler2);
		TableEnseignant.getColumnModel().getColumn(0).setMaxWidth(93);
		TableEnseignant.getColumnModel().getColumn(1).setMaxWidth(79);

	}
	
	public JTable getTableCreneau() {
		return this.TableCreneau;
	}
	
	public JTable getTableMatiere() {
		return this.TableMatiere;
	}
	
	public JTable getTableSalle() {
		return this.TableSalle;
	}
	
	public JTable getTableEnseignant() {
		return this.TableEnseignant;
	}

	/**
	 * @return the boutonCharger
	 */
	public JButton getBoutonCharger() {
		return BoutonCharger;
	}

	/**
	 * @return the boutonInserer
	 */
	public JButton getBoutonInserer() {
		return BoutonInserer;
	}

	/**
	 * @return the boutonMAJ
	 */
	public JButton getBoutonMAJ() {
		return BoutonMAJ;
	}

	/**
	 * @return the boutonSupprimer
	 */
	public JButton getBoutonSupprimer() {
		return BoutonSupprimer;
	}

	/**
	 * @return the boutonAnnuler2
	 */
	public JButton getBoutonAnnuler2() {
		return BoutonAnnuler2;
	}
	
	
}
