package edu.ucdavis.ecs160.hw1;

public class LoggingUser implements User{
    private User wrappedUser;

    public LoggingUser(User user){
        this.wrappedUser = user;
    }

    @Override 
    public String getName(){
        System.out.println("[LOG] AdminUser.getName()");
        return wrappedUser.getName();
    }

    @Override 
    public String getEmail(){
        System.out.println("[LOG] AdminUser.getEmail()");
        return wrappedUser.getEmail();
    }

    @Override 
    public void setEmail(String email){
        System.out.println("[LOG] AdminUser.setEmail(\"" + email + "\")");
        wrappedUser.setEmail(email);
    }
}