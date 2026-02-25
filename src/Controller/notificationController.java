/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.notification;
import View.notificationView;

public class notificationController {
    private notification model;
    private notificationView view;

    public notificationController(notification model, notificationView view) {
        this.model = model;
        this.view = view;
    }

    // تحديث العرض بناءً على بيانات التنبيه
    public void updateView() {
        view.displayNotification(model);
    }

    // تحديث بيانات التنبيه
    public void setNotificationMessage(String message) {
        model.setMessage(message);
    }

    public void setNotificationType(String type) {
        model.setType(type);
    }
}