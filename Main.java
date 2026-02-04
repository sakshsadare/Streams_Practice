/**
 * Project setup
 * creating packages & class files
 * Writing Student.java with fields, constructor, getter/setter, equals,hashCode,toString
 * Creating UserName.java
 * Creating PassWord.java
 * creating portal credentials
 * creating main.java and running the code
 */

package com.Project.Setter;
import java.util.*;

public class Main{
    public static void main(String[]args){

        List<Student> students = List.of(
                new Student((byte) 1, "Sakshi", "Sadare", (byte) 1),
                new Student((byte) 2, "John", "Doe", (byte) 2),
                new Student((byte) 3, "Sakshi", "Sadare", (byte) 3) // duplicate name test
        );

        PortalCredentialsCreator creator = new PortalCredentialsCreator();

        List<UserNme>usernames = creator.createListOfUserNames(students);
        List<CreatePassWord>passwords = creator.createListOfRandomPasswords(students);

        System.out.println("Usernames:");
        usernames.forEach(System.out::println);

        System.out.println("\nPasswords:");
        passwords.forEach(System.out::println);

    }
}