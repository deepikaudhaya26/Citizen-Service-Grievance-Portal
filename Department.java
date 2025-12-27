package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long departmentId;

    private String departmentName;
    private String contactEmail;
    private String contactPhone;

    // Getters and Setters
    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }
 
    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }
 
    public String getContactEmail() {
        return contactEmail;
    }
 
    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }
 
    public String getContactPhone() {
        return contactPhone;
    }
 
    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }
}











// package com.examly.springapp.model;

// import jakarta.persistence.*;

// @Entity
// public class Department {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long departmentId;

//     private String departmentName;
//     private String contactEmail;
//     private String contactPhone;

//     // Constructors
//     public Department() {}

//     public Department(String departmentName, String contactEmail, String contactPhone) {
//         this.departmentName = departmentName;
//         this.contactEmail = contactEmail;
//         this.contactPhone = contactPhone;
//     }

//     // Getters and Setters
//     public Long getDepartmentId() {
//         return departmentId;
//     }

//     public void setDepartmentId(Long departmentId) {
//         this.departmentId = departmentId;
//     }

//     public String getDepartmentName() {
//         return departmentName;
//     }

//     public void setDepartmentName(String departmentName) {
//         this.departmentName = departmentName;
//     }

//     public String getContactEmail() {
//         return contactEmail;
//     }

//     public void setContactEmail(String contactEmail) {
//         this.contactEmail = contactEmail;
//     }

//     public String getContactPhone() {
//         return contactPhone;
//     }

//     public void setContactPhone(String contactPhone) {
//         this.contactPhone = contactPhone;
//     }
// }
