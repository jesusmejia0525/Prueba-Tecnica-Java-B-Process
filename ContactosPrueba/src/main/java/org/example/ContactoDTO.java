package org.example;

public class ContactoDTO {
    private int contactID;
    private String name;
    private String name1;
    private String email;
    private String postalZip;
    private String address;

    public ContactoDTO(int contactID, String name, String name1, String email, String postalZip, String address) {
        this.contactID = contactID;
        this.name = name;
        this.name1 = name1;
        this.email = email;
        this.postalZip = postalZip;
        this.address = address;
    }

    public int getContactID() {
        return contactID;
    }

    public String getName() {
        return name;
    }

    public String getName1() {
        return name1;
    }

    public String getEmail() {
        return email;
    }

    public String getPostalZip() {
        return postalZip;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return "ContactoDTO{" +
                "contactID=" + contactID +
                ", name='" + name + '\'' +
                ", lastName='" + name1 + '\'' +
                ", email='" + email + '\'' +
                ", postalZip='" + postalZip + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
