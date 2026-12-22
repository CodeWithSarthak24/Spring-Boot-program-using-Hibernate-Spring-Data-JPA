package com.sarthak.hibernate.booleanToStringConvertor;

import jakarta.persistence.AttributeConverter;

public class BooleanToStringConvertor implements AttributeConverter<Boolean, String> {

	@Override
	public String convertToDatabaseColumn(Boolean attribute) {
		
		if(attribute == null) {
			return null;
		}
		
//		if(attribute == true) {
//			return "Yes";
//		}
//		return "No";
//		
//		if(attribute) {
//			return "Yes";
//	}
//	return "No";
		
		return attribute ? "yes" : "no";
		
		}

	@Override
	public Boolean convertToEntityAttribute(String s) {
		
		if(s == null) {
			return null;
		}
		
		
//		if(s == "Yes") {
//			return true;
//		}
//		return false;
//	}
		
		return "yes".equals(s);
	}

}
