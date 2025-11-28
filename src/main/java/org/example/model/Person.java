package org.example.model;

public class Person {
    private Integer personIdentity;
    private String name;
    private String email;



    public Person(Integer personIdentity, String name, String email) {
        this.personIdentity = personIdentity;
        this.name = name;
        this.email = email;
    }
    public Person(){

    }
    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public Integer getPersonIdentity() {
        return personIdentity;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPersonIdentity(Integer personIdentity) {
        this.personIdentity = personIdentity;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "personIdentity=" + personIdentity +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
};

