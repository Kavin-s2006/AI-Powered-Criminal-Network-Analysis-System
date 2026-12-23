package com.crimenet.casework;

import jakarta.persistence.*;

@Entity
@Table(name="persons")
public class PersonRecord {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String displayName;
    @Column(nullable=false, unique=true) private String referenceCode;
    @Column(length=1500) private String notes;
    protected PersonRecord() {}
    public PersonRecord(String displayName,String referenceCode,String notes){
        this.displayName=displayName;this.referenceCode=referenceCode;this.notes=notes;
    }
    public Long getId(){return id;} public String getDisplayName(){return displayName;}
    public String getReferenceCode(){return referenceCode;} public String getNotes(){return notes;}
}
