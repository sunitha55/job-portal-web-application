package dto;

import java.sql.Date;

public class Applicant {
	
	 private String name;
	 private String email;
	 private String jobTitle;
	 private Date applyDate;
	 
	 
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public String getEmail() {
		 return email;
	 }
	 public void setEmail(String email) {
		 this.email = email;
	 }
	 public String getJobTitle() {
		 return jobTitle;
	 }
	 public void setJobTitle(String jobTitle) {
		 this.jobTitle = jobTitle;
	 }
	 public Date getApplyDate() {
		 return applyDate;
	 }
	 public void setApplyDate(Date applyDate) {
		 this.applyDate = applyDate;
	 }
	 
	 
}