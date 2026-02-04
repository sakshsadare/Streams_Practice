package com.Project.Setter;
import java.util.*;

public class PortalCredentialsCreator {

    public List<UserNme> createListOfUserNAmes(List<Student>studentList){
        Set<String>unique = new HashSet<>();
        List<UserNme> result = new ArrayList<>();

        for (Student s : studentList){
            String user = (s.getFirstName()+"."+s.getLastName()).toLowerCase();

            if(!unique.contains(user)){
                unique.add(user);
                result.add(new UserNme(user));
            }
        }
        return result;

    }
    //create random passwords
    public List<CreatePassWord>createListOfRandomPasswords(List<Student>studentsList){
        List<CreatePassWord>passwords = new ArrayList<>();
        Random random = new Random();

        for(Student s : studentsList ){
            int length = 8 + random.nextInt(13);
            StringBuilder sb = new StringBuilder();

            for(int i = 0; i<length;i++){
                char ch = (char)(33+random.nextInt(94));
                sb.append(ch);
            }
            passwords.add(new CreatePassWord(sb.toString()));
        }
        return passwords;
    }

    public List<UserNme> createListOfUserNames(List<Student> students) {
    }
}
