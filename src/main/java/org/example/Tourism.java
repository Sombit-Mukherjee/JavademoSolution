package org.example;

public abstract class Tourism {

    protected String bookingId;
    protected String passportNumber;//how is it a string and not int ?
    protected String bookingName;
    protected String tourismType;
    protected String placeOfVisit;
    protected int numberOfPeople;
    protected String contactNumber;


    public String getBookingId() {
        return bookingId;
    }

    public void setBookingId(String bookingId){
        this.bookingId = bookingId;
    }

    public  String getPassportNumber(){
        return passportNumber;
    }
    public void setPassportNumber(String passportNumber){
        this.passportNumber = passportNumber;
    }
    public  String getBookingName(){
        return bookingName;
    }
    public void setBookingName(String bookingName){
        this.bookingName = bookingName;
    }
    public  String getTourismType(){
        return tourismType;
    }
    public void setTourismType(String tourismType){
        this.tourismType = tourismType;
    }
    public  String getPlaceOfVisit(){
        return placeOfVisit;
    }
    public void setPlaceOfVisit(String placeOfVisit){
        this.placeOfVisit = placeOfVisit;
    }
    public  int getNumberOfPeople(){
        return numberOfPeople;
    }
    public void setNumberOfPeople(){
        this.numberOfPeople = numberOfPeople;
    }
    public  String getContactNumber(){
        return contactNumber;
    }
    public void setContactNumber(String contactNumber){
        this.contactNumber = contactNumber;
    }

    public Tourism(String bookingId, String passportNumber, String bookingName, String tourismType, String placeOfVisit, int numberOfPeople, String contactNumber)
    {
        this.bookingId = bookingId;
        this.passportNumber = passportNumber;
        this.bookingName = bookingName;
        this.tourismType = tourismType;
        this.placeOfVisit = placeOfVisit;
        this.numberOfPeople = numberOfPeople;
        this.contactNumber = contactNumber;
    }

    public abstract double calculateTourCharge();




}
