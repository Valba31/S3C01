package modele.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Collection;
import java.util.Iterator;

import modele.Mat;

public class DaoMat extends DaoModele<Mat> implements Dao<Mat>{
	@Override
	public void create(Mat donnees) {
		DaoTest.insertMat(donnees);
	}

	@Override
	public void update(Mat donnees) {
		DaoTest.updateMat(donnees);
	}

	@Override
	public void delete(Mat donnees) {
		DaoTest.deleteMat(donnees);
	}

	@Override
	public Collection<Mat> findAll() {
		return DaoTest.selectMat();
	}

	@Override
	public Mat findById(String... id) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	protected Mat creerInstance(ResultSet curseur) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

}
