package com.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Passport")
public class Passport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int passportNo;

    private String issuedate;

    // ✅ inverse side (NO @Id here)
    @OneToOne(mappedBy = "passport")
    private User user;

    public Passport() {}

    public Passport(String issuedate) {
        this.issuedate = issuedate;
    }

    public int getPassportNo() {
        return passportNo;
    }

    public void setPassportNo(int passportNo) {
        this.passportNo = passportNo;
    }

    public String getIssuedate() {
        return issuedate;
    }

    public void setIssuedate(String issuedate) {
        this.issuedate = issuedate;
    }

    @Override
    public String toString() {
        return "Passport [passportNo=" + passportNo + ", issuedate=" + issuedate + "]";
    }
}