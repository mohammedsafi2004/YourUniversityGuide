/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Model.facility;

public class facilityView {
    public void displayFacility(facility facility) {
        System.out.println("Facility Name: " + facility.getName());
        System.out.println("Facility Type: " + facility.getType());
        System.out.println("Facility Location: " + facility.getLocation());
    }
}