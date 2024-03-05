package br.gov.ba.alba.dto;

import java.io.Serializable;

public class ItemsCargo implements Serializable{
	
	private static final long serialVersionUID = 1L;
	
	private String id;	
//	private String createdAt;
//	private String externalId;	
	private String name;
//	private String description;
//	private String typeId;
	private String typeName;
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getTypeName() {
		return typeName;
	}
	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}
	



}
