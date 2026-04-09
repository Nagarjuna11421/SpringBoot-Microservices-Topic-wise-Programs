package com.data.jpa.customgen.generator;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;
@Component
public class TimeGenerator {
	
	public String generateDateAndTimeId() {
		// to get date and time
				LocalDateTime dateAndTime = LocalDateTime.now();
				// convert date obj into String obj
				String dateAndTimeString = dateAndTime.toString();

				// split date and time based delimeter "T"
				String[] dateAndTimeArray = dateAndTimeString.split("T");
				// Date part
				String datepart = dateAndTimeArray[0];
				// Time Part
				String timepart = dateAndTimeArray[1];

				// split datepart also
				String[] datesArray = datepart.split("-");

				// to split to get date format YYYY-MM-DD to String format YYYYMMDD
				StringBuilder stringBuilder = new StringBuilder();
				for (String date : datesArray) {
					stringBuilder.append(date); //date part -> YYYYMMDD
				}

				// split timepart
				//System.out.println((timepart));
				// to split based on "." to get time format HH-MI-SS to String format HHMISS
				// . is consider as regular expression spl operator. So use "\\" before "."
				String[] timeSplit = timepart.split("\\.");

				// only time part hh:mi:ss and without milliseconds
				String timePartWithoutMilliSec = timeSplit[0];
				
				// split only time part based on ":"
				String[] timePart = timePartWithoutMilliSec.split(":");
				String time = timePart[0]+timePart[1]; //hour part + minute part. No need sec part
				stringBuilder.append(time);
				/*for (String time : timePart) {
					stringBuilder.append(time);
				}*/
			
				// builder obj to string conversion
				String dateAndTimeInString = stringBuilder.toString();

				//System.out.println(dateAndTimeInString);
		return dateAndTimeInString;
	}

}
