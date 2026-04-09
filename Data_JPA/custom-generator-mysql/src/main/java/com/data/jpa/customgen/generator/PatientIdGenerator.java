package com.data.jpa.customgen.generator;

import java.io.Serializable;
import java.sql.Connection;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;
import org.springframework.beans.factory.annotation.Autowired;

public class PatientIdGenerator implements IdentifierGenerator {

	private static final long serialVersionUID = 5001528622730229233L;
	@Autowired
	TimeGenerator timeGenerator;
	@SuppressWarnings("deprecation")
	@Override
	public Serializable generate(SharedSessionContractImplementor session, Object object) {
//		TimeGenerator timeGenerator = new TimeGenerator();
		String dateAndTimeId = timeGenerator.generateDateAndTimeId();
		String opIdprefix = "MED" + dateAndTimeId + "OP";
		String opIdSuffix = "";
		String insertId = "insert into id_sequence values(null)"; // id is auto-increment, never give any number value except NULL
		String selectLastIdQuery = "select last_insert_id() from id_sequence";
		// String insertId ="";
		try {
//			session.unwrap(EntityManager.class);
			// insert a dummy value into ID primary column
			session.createNativeQuery(insertId).executeUpdate();

			// get the last record/id in the table id_sequence
			Long singleResult = (Long) session.createNativeQuery(selectLastIdQuery).getSingleResult();
		
			// arrange a formatting to the id like 000001, 000002, 000003 etc
			String id_sequence = String.format("%06d",singleResult);
			
			opIdSuffix = id_sequence;

		} catch (Exception e) {
			e.printStackTrace();
		}
		String customOpId = opIdprefix + opIdSuffix;
		return customOpId;
	}

}
