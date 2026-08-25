package com.java.student.model.dto.requests;

public class TeacherCreationRequestDto {
    private String firstName;
    private String lastName;
    private String middleName;
    private String email;
    private String phoneNumber;
    private String address;

    public String getFirstName(){
        return firstName;
    }

    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMiddleName() {
        return middleName;

    }
    public void setMiddleName(String middleName){
        this.middleName = middleName;
    }

    public String getEmail(){
        return email;
    }

    public void setEmail(String email){
        this.email = email;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber){
      this.phoneNumber = phoneNumber;
    }
    public String getAddress(){
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    @Override
    public  String toString() {
        return "TeacherCreationRequestDto{"+
                "firstname='" + firstName + '\'' +
                ", lastname='" + lastName + '\'' +
                ", middlename=' " + middleName + '\'' +
                ", email=' " + email + '\'' +
                ",phonenumber=' " + phoneNumber + '\'' +
                ",address=' " + address + '}';

    }

}
