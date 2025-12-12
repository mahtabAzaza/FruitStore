package entities;

public class Account {


    protected int id;
    protected String name;
    protected String password;

    //constructor
    public Account() {}


    public Account(int id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }


    // Get / Set
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

}




