package org.example;

import java.util.regex.Pattern;

public class Utility {
    public boolean validatePassportNumber(String passportNumber) throws InvalidPassportNumberException{
       String regex ="^[A_Z][1-9][A-Z]\\d[0-9]{5}$";

       if(Pattern.matches(regex,passportNumber)){
           return true;
       }
       else {
           throw new InvalidPassportNumberException("Passport Number "+ passportNumber+ " is not valid");
       }
    }
    public Tourism parseDetails(String input) throws InvalidPassportNumberException {
        String[] details = input.split(":");
        String bookingId = details[0];
        String passportNumber = details[1];
        String bookingName = details[2];
        String tourismType = details[3];
        String placeOfVisit = details[4];
        int numberOfPeople = Integer.parseInt(details[5]);
        String contactNumber = details[6];

        if (tourismType.equalsIgnoreCase("International Tourism")){
            String tripHotelPackage = details[7];
            int noOfDays = Integer.parseInt(details[8]);
            String foodType = details[9];

            return new InternationalTourism(bookingId, passportNumber,bookingName,tourismType,placeOfVisit,numberOfPeople,contactNumber,tripHotelPackage, noOfDays,foodType);
        } else if (tourismType.equalsIgnoreCase("Medical Tourism")){
            String hospitalType = details[7];
            String sponsorType = details[8];

            return new MedicalTourism(bookingId, passportNumber,bookingName,tourismType,placeOfVisit,numberOfPeople,contactNumber,hospitalType,sponsorType);
        }
        return null;
    }

}
