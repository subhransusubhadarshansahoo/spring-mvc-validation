package com.subhransu.spring_mvc_validation;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.NumberFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
//@NotNull
//@NotEmpty
//@NotBlank
//@Size
//@Min
//@Max
//@Positive
//@PositiveOrZero
//@Negative
//@NegativeOrZero(if you create a suitable field)
//@Email
//@Pattern
//@Past
//@PastOrPresent
//@Future
//@FutureOrPresent

public class Student {

@NotBlank(message ="required field")   // it handel the empty space
@Size(max =50,message = "name must be with in 50 character")
@Pattern(regexp = "^[A-Za-z]+(?: [A-Za-z]+)*$",message = "the firstname only contains character")
 private String firstName;
@NotBlank(message ="required field")
@Size(max=40,message ="lastName  can not be greater than 40")
@Pattern(regexp ="^[A-Za-z]*$",message ="the last name only contain character")
 private String lastName;


@Email
@NotBlank(message ="email is required")
 private String email;
 @NotBlank
@Size(min=10,max=10,message="mobile number must be of 10 digit")
 @Pattern(regexp ="^[6-9][0-9]*$",message = "mobile number contains only digit")
 private String  mobileNumber;
//@Positive(message ="age can not be negative ")
@Min(value = 4,message ="age must be greater than 3")
 private Integer age;
@Past
 private LocalDate dob;
@FutureOrPresent
 private LocalDate admissionDate;
@Positive(message ="course fees can not be less than 0")
@NotNull(message = "enter the course fees")
 private BigDecimal courseFees;
@NotBlank(message ="required")
 private String gender;
@NotBlank(message ="required")
 private String department;
@NotEmpty(message ="atLeast one skill is required ")
 private List<String> skills;
@NotBlank(message = "required")
@Size(max = 200,message = "not more than 200")
 private  String address;

 public String getFirstName() {
  return firstName;
 }

 public void setFirstName(String firstName) {
  this.firstName = firstName;
 }

 public String getLastName() {
  return lastName;
 }

 public void setLastName(String lastName) {
  this.lastName = lastName;
 }

 public String getEmail() {
  return email;
 }

 public void setEmail(String email) {
  this.email = email;
 }

 public String getMobileNumber() {
  return mobileNumber;
 }

 public void setMobileNumber(String mobileNumber) {
  this.mobileNumber = mobileNumber;
 }

 public Integer getAge() {
  return age;
 }

 public void setAge(Integer age) {
  this.age = age;
 }

 public LocalDate getDob() {
  return dob;
 }

 public void setDob(LocalDate dob) {
  this.dob = dob;
 }

 public LocalDate getAdmissionDate() {
  return admissionDate;
 }

 public void setAdmissionDate(LocalDate admissionDate) {
  this.admissionDate = admissionDate;
 }

 public BigDecimal getCourseFees() {
  return courseFees;
 }

 public void setCourseFees(BigDecimal courseFees) {
  this.courseFees = courseFees;
 }

 public String getGender() {
  return gender;
 }

 public void setGender(String gender) {
  this.gender = gender;
 }

 public String getDepartment() {
  return department;
 }

 public void setDepartment(String department) {
  this.department = department;
 }

 public List<String> getSkills() {
  return skills;
 }

 public void setSkills(List<String> skills) {
  this.skills = skills;
 }

 public String getAddress() {
  return address;
 }

 public void setAddress(String address) {
  this.address = address;
 }
}
