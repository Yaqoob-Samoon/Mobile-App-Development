package com.example.class_form;

public class Voter {
    private String name;
    private String cnic;
    private String age;
    private String gender;
    private String province;
    private String city;
    private String electoralArea;
    private String politicalParty;
    private String contactNumber;
    private boolean isFirstTimeVoter;

    public Voter(String name, String cnic, String age, String gender, String province, String city, String electoralArea, String politicalParty, String contactNumber, boolean isFirstTimeVoter) {
        this.name = name;
        this.cnic = cnic;
        this.age = age;
        this.gender = gender;
        this.province = province;
        this.city = city;
        this.electoralArea = electoralArea;
        this.politicalParty = politicalParty;
        this.contactNumber = contactNumber;
        this.isFirstTimeVoter = isFirstTimeVoter;
    }

    // Getters for all data members
    public String getName() { return name; }
    public String getCnic() { return cnic; }
    public String getAge() { return age; }
    public String getGender() { return gender; }
    public String getProvince() { return province; }
    public String getCity() { return city; }
    public String getElectoralArea() { return electoralArea; }
    public String getPoliticalParty() { return politicalParty; }
    public String getContactNumber() { return contactNumber; }
    public boolean isFirstTimeVoter() { return isFirstTimeVoter; }
}
