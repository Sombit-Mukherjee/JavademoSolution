package org.example;

public class InternationalTourism extends Tourism{

     private String tripHotelPackage;
     private int noOfDays;
     private String foodType;

     public String getTripHotelPackage(){
         return tripHotelPackage;
     }

    public void setTripHotelPackage(String tripHotelPackage) {
        this.tripHotelPackage = tripHotelPackage;
    }

    public int getNoOfDays(){
         return noOfDays;
     }

    public void setNoOfDays(int noOfDays) {
        this.noOfDays = noOfDays;
    }

    public String getFoodType() {
        return foodType;
    }
    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public InternationalTourism(String bookingId, String passportNumber, String bookingName, String tourismType, String placeOfVisit, int numberOfPeople, String contactNumber,String tripHotelPackage,int noOfDays,String foodType){
         super(bookingId,passportNumber,bookingName,tourismType,placeOfVisit,numberOfPeople,contactNumber);
         this.tripHotelPackage = tripHotelPackage;
         this.noOfDays = noOfDays;
         this.foodType = foodType;

    }

    public double calculateTourCharge(){

        double Rent = 0;
        if (tripHotelPackage.equalsIgnoreCase("SUPERDELUXE")){
            Rent = 2500;
        } else if (tripHotelPackage.equalsIgnoreCase("DELUXE")) {
            Rent = 1000;
        }
        double RoomCharge = Rent * noOfDays;

        double PersonCharge = 0;
        if (placeOfVisit.equalsIgnoreCase("Australia")){
            PersonCharge = 60000;
        } else if (placeOfVisit.equalsIgnoreCase("United States")) {
            PersonCharge = 80000;
        } else if (placeOfVisit.equalsIgnoreCase("London")) {
            PersonCharge = 50000;
        }
        double TripPack = PersonCharge * numberOfPeople;

        double Food = 0;
        if(foodType.equalsIgnoreCase("NONVEG")){
            Food = 2000;
        }
        else if (foodType.equalsIgnoreCase("VEG")){
            Food = 1500;
        }
        //double RoomCharge = Rent * noOfDays;
        double FoodCharge = Food * noOfDays * numberOfPeople;
        //double TripPack = PersonCharge * numberOfPeople;
        double Amount = RoomCharge + FoodCharge + TripPack;

        return Amount;
    }


}
