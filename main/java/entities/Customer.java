package entities;

public class Customer extends Account {
    private String phone;
    private String address;



    //constructor
    public Customer() {}

    public Customer(int id, String name, String password, String phone, String address) {
        super(id, name, password);
        this.phone = phone;
        this.address = address;
    }

    //get set
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

}
