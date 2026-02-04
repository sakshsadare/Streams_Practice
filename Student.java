package com.Project.Setter;
import java.util.Objects;


public class Student {
    private byte rollNumber;
    private final String firstName;
    private final String lastName;
    private byte year;

    //Constructor1
    public Student(byte firstName, String lastName, String rollNumber, byte year) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.rollNumber = rollNumber;
        this.year = year;
    }

    //Constructor2
    public Student(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    //Getters

    public byte getRollNumber() {
        return rollNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public byte getYear() {
        return year;
    }

    //Setters

    public void setRollNumber(byte rollNumber) {
        this.rollNumber = rollNumber;
    }

    public void setYear(byte year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNumber=" + rollNumber +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", year=" + year +
                '}';
    }

    @Override
    public boolean equals(Object o){
        if(this == o) return true;
        if(!(o instanceof Student)) return false;
        Student student = (Student) o;
        return rollNumber == student.rollNumber && Objects.equals(firstName,student.firstName)&&Objects.equals(lastName,student.lastName);

    }

    @Override
    public int hashCode() {
        return Objects.hash(rollNumber, firstName,lastName);

    }
}



