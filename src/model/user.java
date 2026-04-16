package src.model;

public class user {
    public  String name;
    public String email;
    public String password;
    public String course;
    public String college;
    public long contact;
    public int id;

    public user(String name, String email, String password, String course, String college, long contact) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.course = course;
        this.college = college;
        this.contact = contact;
    }

    // Getters
    public   String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public long getContact() {
        return contact;
    }

    public String getPassword() {
        return password;
    }

    public String getCourse() {
        return course;
    }

    public String getCollege() {
        return college;
    }

}
