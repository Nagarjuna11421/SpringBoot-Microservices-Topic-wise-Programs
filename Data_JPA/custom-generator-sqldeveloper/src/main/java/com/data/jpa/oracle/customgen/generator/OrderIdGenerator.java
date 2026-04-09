package com.data.jpa.oracle.customgen.generator;

import java.io.Serializable;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class OrderIdGenerator implements IdentifierGenerator{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7769207199706972751L;
	

	@Override
	public Serializable generate(SharedSessionContractImplementor session, Object object) {
		
		LocalDate todayDate = LocalDate.now();
		// create date pattern Obj from yyyy-mm-dd to yyyyMMdd [ dd->day of month ]
		DateTimeFormatter dateTimePattern = DateTimeFormatter.ofPattern("yyyyMMdd");
		// format the LocalDate obj using DateTimeFormatter obj pattern
		String dateFormat = todayDate.format(dateTimePattern);
		
		String idPrefix = "#OR"+dateFormat+"P";
		String idSuffix = "";
		
		// query for sequence
		String idSeqQuery ="select order_id_seq.nextval from dual";
		
		try {
			Connection connection = session.getJdbcConnectionAccess().obtainConnection();
			Statement statement = connection.createStatement();
			ResultSet resultSet = statement.executeQuery(idSeqQuery);
			if(resultSet.next()) {
				int id = resultSet.getInt(1);
				String formattedId = String.format("%04d", id);
				idSuffix=formattedId;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
		return idPrefix+idSuffix;
	}

}
