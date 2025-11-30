package org.example;

import java.util.Scanner;

public class UserInterface {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the reservation details");
        String input = sc.nextLine();
        Utility utils = new Utility();
        try {
            Tourism tourism = utils.parseDetails(input);
            System.out.println("Booking Id - " + tourism.getBookingId());
            System.out.println("Passport Number - " + tourism.getPassportNumber());
            System.out.println("Booking Name - " + tourism.getBookingName());
            System.out.println("Tourism type - " + tourism.getTourismType());
            System.out.println("Place of visit - " + tourism.getPlaceOfVisit());
            System.out.println("Number of People - " + tourism.getNumberOfPeople());
            System.out.println("Phone Number - " + tourism.getContactNumber());

            if (tourism instanceof InternationalTourism) {
                InternationalTourism it = (InternationalTourism) tourism;  // why ?
                System.out.println("Trip Hotel Package - " + it.getTripHotelPackage());
                System.out.println("No of Days - " + it.getNoOfDays());
                System.out.println("Food Type - " + it.getFoodType());

            } else if (tourism instanceof MedicalTourism) {
                MedicalTourism mt = (MedicalTourism) tourism;  // why ?
                System.out.println("Hospital Type - " + mt.getHospitalType());
                System.out.println("Sponsor Type - " + mt.getSponsorType());

            }
            else{
                System.out.println(" Invalid Tourism type");
            }

            double totalCharge = tourism.calculateTourCharge();
            System.out.println("Tour amount need to pay "+ totalCharge);
        }
        catch (InvalidPassportNumberException e){
            System.out.println(e.getMessage());
            System.out.println("Please provide a valid record");
        } catch (Exception e) {
            System.out.println("Error processing input" + e.getMessage());
        }
        finally {
            sc.close();
        }
    }
}
