package com.crimenet.casework;

import jakarta.persistence.*;

@Entity
@Table(name="relationships")
public class Relationship {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @ManyToOne(optional=false) private PersonRecord personA;
    @ManyToOne(optional=false) private PersonRecord personB;
    @ManyToOne private CaseRecord caseRecord;
    @Column(nullable=false) private String relationshipType;
    @Column(length=1000) private String sourceNote;
    protected Relationship() {}
    public Relationship(PersonRecord a, PersonRecord b, CaseRecord c, String type, String note) {
        personA=a;personB=b;caseRecord=c;relationshipType=type;sourceNote=note;
    }
    public Long getId(){return id;} public PersonRecord getPersonA(){return personA;}
    public PersonRecord getPersonB(){return personB;} public CaseRecord getCaseRecord(){return caseRecord;}
    public String getRelationshipType(){return relationshipType;} public String getSourceNote(){return sourceNote;}
}
