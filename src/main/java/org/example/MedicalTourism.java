package org.example;

public class MedicalTourism extends Tourism{
    private  String hospitalType;
    private String sponsorType;


    String getHospitalType(){
        return hospitalType;
    }
    void setHospitalType(){
        this.hospitalType = hospitalType;
    }

    String getSponsorType(){
        return sponsorType;
    }

    void setSponsorType(){
        this.sponsorType = sponsorType;
    }

    public MedicalTourism(String bookingId, String passportNumber, String bookingName, String tourismType, String placeOfVisit, int numberOfPeople, String contactNumber, String hospitalType, String sponsorType){
        super(bookingId,passportNumber,bookingName,tourismType, placeOfVisit,numberOfPeople,contactNumber);
        this.hospitalType = hospitalType;
        this.sponsorType = sponsorType;
    }

    public double calculateTourCharge(){
        double HospitalCharge = 0;
        if (hospitalType.equalsIgnoreCase("Tier 1")){
            HospitalCharge = 50000;
        }
        else if (hospitalType.equalsIgnoreCase("Tier 2")){
            HospitalCharge = 30000;
        }
        else{
            HospitalCharge = 20000;
        }

        double PersonCharge = 0;
        if (placeOfVisit.equalsIgnoreCase("Australia")){
            PersonCharge = 25000;
        } else if (placeOfVisit.equalsIgnoreCase("United States")) {
            PersonCharge = 40000;
        } else if (placeOfVisit.equalsIgnoreCase("London")) {
            PersonCharge = 30000;
        }
        double TripPack = PersonCharge * numberOfPeople;
        double TourCharge = TripPack + HospitalCharge;

        double disc = 0;
        if (sponsorType.equalsIgnoreCase("GovermentSponsor")){
            disc = 0.25;
        } else if (sponsorType.equalsIgnoreCase("NgoSponsor")) {
            disc = 0.5;
        }

        //double TripPack = PersonCharge * numberOfPeople;
        //double TourCharge = TripPack + HospitalCharge;
        double Discount = TourCharge * disc;
        double Amount = TourCharge - Discount;

        return Amount;
    }

}
