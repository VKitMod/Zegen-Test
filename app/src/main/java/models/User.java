package models;

public class User {
    private String id;
    private String name;
    private String Email;

    public User(String id, String name, String Email){
        this.id = id;
        this.name = name;
        this.Email = Email;
    }

    public String getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return Email;
    }
}
