/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Model.notification;


public class notificationView {
    public void displayNotification(notification notification) {
        System.out.println("Notification Message: " + notification.getMessage());
        System.out.println("Notification Type: " + notification.getType());
    }
}