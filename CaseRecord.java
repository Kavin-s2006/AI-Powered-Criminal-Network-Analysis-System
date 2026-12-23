package com.crimenet.casework;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name="cases")
public class CaseRecord {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @Column(nullable=false) private String title;
    @Column(nullable=false, unique=true) private String referenceCode;
    @Column(nullable=false) private String status = "OPEN";
    @Column(length=2000) private String description;
    private LocalDateTime createdAt = LocalDateTime.now();
    protected CaseRecord() {}
    public CaseRecord(String title, String referenceCode, String description) {
        this.title=title; this.referenceCode=referenceCode; this.description=description;
    }
    public Long getId(){return id;} public String getTitle(){return title;}
    public String getReferenceCode(){return referenceCode;} public String getStatus(){return status;}
    public String getDescription(){return description;} public LocalDateTime getCreatedAt(){return createdAt;}
    public void setStatus(String status){this.status=status;}
}
