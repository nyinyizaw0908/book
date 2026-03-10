package dao;

import java.sql.Connection;

import javax.naming.InitialContext;
import javax.sql.DataSource;

public class DAO {
	//【教科書見て修正】
	static DataSource ds ; 

	public Connection getConnection() throws Exception {
		if (ds==null) {
			//【教科書見て修正】
			InitialContext ic=new InitialContext();
			//【教科書見て修正】
			ds=(DataSource)ic.lookup("java:/comp/env/jdbc/book");
		}
		return ds.getConnection();
	}
}
