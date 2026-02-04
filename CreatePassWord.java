package com.Project.Setter;

public class CreatePassWord {
    private String passWord;

    public CreatePassWord(String passWord){
        this.passWord = passWord;
    }

    public String getPassWord() {
        return passWord;
    }

    @Override
    public String toString() {
        return "CreatePassWord{" +
                "passWord='" + passWord + '\'' +
                '}';
    }
}
