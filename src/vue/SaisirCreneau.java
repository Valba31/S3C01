package vue;

import java.awt.EventQueue;

import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;

import controleur.GestionSaisirCreneau;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class SaisirCreneau extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	private JTextField textFieldDebSemC;
	private JTextField textFieldJourC;
	private JTextField textFieldHeureDC;
	private JTextField textFieldIdGrpC;
	private JTextField textFieldHeureFC;
	private JTextField textFieldTypeC;
	private JButton boutonInserer;
	private JButton boutonAnnuler3;
	private GestionSaisirCreneau gestionClic;
	private JTable tableCreneau;

	/**
	 * Create the frame.
	 */
	public SaisirCreneau(JTable tableCreneau) {
		this.tableCreneau = tableCreneau;
		
		gestionClic = new GestionSaisirCreneau(this, this.tableCreneau);
		
		setBounds(100, 100, 372, 303);
		getContentPane().setLayout(null);
		
		JLabel labelDebSemC = new JLabel("debSemC :");
		labelDebSemC.setBounds(10, 26, 77, 12);
		getContentPane().add(labelDebSemC);
		
		textFieldDebSemC = new JTextField();
		textFieldDebSemC.setBounds(88, 23, 116, 18);
		getContentPane().add(textFieldDebSemC);
		textFieldDebSemC.setColumns(10);
		
		textFieldJourC = new JTextField();
		textFieldJourC.setColumns(10);
		textFieldJourC.setBounds(88, 58, 116, 18);
		getContentPane().add(textFieldJourC);
		
		JLabel labelJourC = new JLabel("JourC :");
		labelJourC.setBounds(10, 61, 77, 12);
		getContentPane().add(labelJourC);
		
		JLabel labelHeureDC = new JLabel("HeureDC :");
		labelHeureDC.setBounds(10, 99, 77, 12);
		getContentPane().add(labelHeureDC);
		
		textFieldHeureDC = new JTextField();
		textFieldHeureDC.setColumns(10);
		textFieldHeureDC.setBounds(88, 96, 116, 18);
		getContentPane().add(textFieldHeureDC);
		
		textFieldIdGrpC = new JTextField();
		textFieldIdGrpC.setColumns(10);
		textFieldIdGrpC.setBounds(88, 131, 116, 18);
		getContentPane().add(textFieldIdGrpC);
		
		JLabel labelIdGrpC = new JLabel("Identifiant GrpC :");
		labelIdGrpC.setBounds(10, 134, 92, 12);
		getContentPane().add(labelIdGrpC);
		
		JLabel labelHeureFC = new JLabel("HeureFC :");
		labelHeureFC.setBounds(10, 170, 77, 12);
		getContentPane().add(labelHeureFC);
		
		textFieldHeureFC = new JTextField();
		textFieldHeureFC.setColumns(10);
		textFieldHeureFC.setBounds(88, 167, 116, 18);
		getContentPane().add(textFieldHeureFC);
		
		textFieldTypeC = new JTextField();
		textFieldTypeC.setColumns(10);
		textFieldTypeC.setBounds(88, 202, 116, 18);
		getContentPane().add(textFieldTypeC);
		
		JLabel labelTypeC = new JLabel("TypeC :");
		labelTypeC.setBounds(10, 205, 77, 12);
		getContentPane().add(labelTypeC);
		
		this.boutonInserer = new JButton("Inserer");
		boutonInserer.addActionListener(this.gestionClic);
		boutonInserer.setBounds(25, 243, 84, 20);
		getContentPane().add(boutonInserer);
		
		this.boutonAnnuler3 = new JButton("Annuler");
		boutonAnnuler3.addActionListener(this.gestionClic);
		boutonAnnuler3.setBounds(156, 243, 84, 20);
		getContentPane().add(boutonAnnuler3);

	}
	/**
	 * @return the textFieldDebSemC
	 */
	public JTextField getTextFieldDebSemC() {
		return textFieldDebSemC;
	}

	/**
	 * @return the textFieldJourC
	 */
	public JTextField getTextFieldJourC() {
		return textFieldJourC;
	}

	/**
	 * @return the textFieldHeureDC
	 */
	public JTextField getTextFieldHeureDC() {
		return textFieldHeureDC;
	}

	/**
	 * @return the textFieldIdGrpC
	 */
	public JTextField getTextFieldIdGrpC() {
		return textFieldIdGrpC;
	}

	/**
	 * @return the textFieldHeureFC
	 */
	public JTextField getTextFieldHeureFC() {
		return textFieldHeureFC;
	}

	/**
	 * @return the textFieldTypeC
	 */
	public JTextField getTextFieldTypeC() {
		return textFieldTypeC;
	}

	/**
	 * @return the boutonInserer
	 */
	public JButton getBoutonInserer() {
		return boutonInserer;
	}

	/**
	 * @return the boutonAnnuler3
	 */
	public JButton getBoutonAnnuler3() {
		return boutonAnnuler3;
	}

	
}
