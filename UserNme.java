package com.Project.Setter;

public class UserNme {
    private String UserName;
    public UserNme(String UserName){
        this.UserName = UserName;

    }

    public String getUserName() {
        return UserName;
    }

    @Override
    public String toString() {
        return "com.Project.Setter.UserNme{" +
                "UserName='" + UserName + '\'' +
                '}';
    }
}
