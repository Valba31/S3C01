package rapport;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.Collection;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;

import modele.Creneau;
import modele.dao.Dao;
import modele.dao.DaoCreneau;

public class CreerRapport {

	public static void main(String[] args) throws SQLException {
		try {
			InputStream modele = new FileInputStream("vide.docx");
			OutputStream fileOut = new FileOutputStream("test.docx");
			
			
			XWPFDocument document = new XWPFDocument(modele);
			
			XWPFParagraph paragraph = document.createParagraph();
			paragraph.setStyle("Titre");
			XWPFRun run = paragraph.createRun();
			run.setText("Planning des cours...");
			
			XWPFParagraph paragraph2 = document.createParagraph();
			paragraph2.setAlignment(ParagraphAlignment.BOTH);
			XWPFRun run2 = paragraph2.createRun();
			run2.setBold(true);
			run2.setItalic(true);
			run2.addCarriageReturn();
			run2.addCarriageReturn();
			run2.setText("Veuillez trouvez ci-joint, l'ensemble des créneaux affichés dans la table.");
			run2.addCarriageReturn();
			run2.addCarriageReturn();
			
			Dao<Creneau> dao = new DaoCreneau();
			Collection<Creneau> creneaux = dao.findAll();
			
			XWPFTable tab = document.createTable();
			XWPFTableRow ligneEntete = tab.getRow(0);
			ligneEntete.getCell(0).setText("Début semaine");
			ligneEntete.addNewTableCell().setText("Jour de la semaine");
			ligneEntete.addNewTableCell().setText("Groupe");
			ligneEntete.addNewTableCell().setText("Heure de début du cours");
			ligneEntete.addNewTableCell().setText("Heure de fin de cours");
			ligneEntete.addNewTableCell().setText("Type du cours");
			ligneEntete.addNewTableCell().setText("Matière");
			
			for (Creneau c : creneaux) {
				XWPFTableRow ligne = tab.createRow();
				ligne.getCell(0).setText(c.getDebsemC());
				ligne.getCell(1).setText(c.getJourC());
				ligne.getCell(2).setText(c.getGrpC() != null ? c.getGrpC().getGrpC() : "");
				ligne.getCell(3).setText(c.getHeureDC());
				ligne.getCell(4).setText(c.getHeureFC());
				ligne.getCell(5).setText(c.getTypeC());
				ligne.getCell(6).setText(c.getMat() != null ? c.getMat().getMatC() : "");
			}
			
			miseEnFormeCellules(tab, 0, "92D050", true, false);
			for (int i = 1; i < tab.getNumberOfRows(); i++) {
				if (i % 2 == 0) {
					miseEnFormeCellules(tab, i, "CCFF66", false, false);
				} else {
					miseEnFormeCellules(tab, i, "99CCFF", false, false);
				}
			}
			
			XWPFParagraph paragraph3 = document.createParagraph();
			paragraph3.setAlignment(ParagraphAlignment.BOTH);
			XWPFRun run3 = paragraph3.createRun();
			run3.addCarriageReturn();
			run3.addCarriageReturn();
			run3.setText("Pour toute modification, vous devez contacter le service des plannings ou le secrétariat.");
			run3.addCarriageReturn();
			
			
			document.write(fileOut);
			document.close();
			modele.close();
			fileOut.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	private static void miseEnFormeCellules (XWPFTable tab, int ligne, String couleurFond, boolean gras, boolean italique) {
		XWPFTableRow row  = tab.getRow(ligne);
		for (XWPFTableCell cell : row.getTableCells()) {
			if (couleurFond != null) {
				cell.setColor(couleurFond);
			}
			cell.setVerticalAlignment(XWPFTableCell.XWPFVertAlign.CENTER);
			
			XWPFParagraph p = cell.getParagraphs().get(0);
			p.setAlignment(ParagraphAlignment.CENTER);
			
			XWPFRun r = p.getRuns().isEmpty() ? p.createRun() : p.getRuns().get(0);
			r.setBold(gras);		
			r.setItalic(italique);
		}
	}
}
