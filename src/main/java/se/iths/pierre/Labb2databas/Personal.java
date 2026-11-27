package se.iths.pierre.Labb2databas;

public class Personal {


    private Integer personalid;
    private String firstName;
    private String lastName;
    private String email;
    private Integer sectionid;


    public Personal(Integer personalid, String firstName, String lastName, String email, Integer sectionid) {
        this.personalid = personalid;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.sectionid = sectionid;
    }

    public String getFirstName() {
        return firstName;

    }

    public String getLastName() {
        return lastName;

    }

}



