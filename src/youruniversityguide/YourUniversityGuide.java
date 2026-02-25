
package youruniversityguide;

import Controller.facilityController;
import Controller.notificationController;
import Model.facility;
import Model.notification;
import View.facilityView;
import View.notificationView;

public class YourUniversityGuide {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
   // إنشاء كائنات المرافق
        facility facility1 = new facility("Engineering College", "College", "Building A");
        facility facility2 = new facility("Library", "Library", "Building B");

        // إنشاء كائنات الإعلانات
        notification notification1 = new notification("Class has been cancelled", "Alert");
        notification notification2 = new notification("New event scheduled", "Event");

        // إنشاء العرض والمتحكم
        facilityView facilityView = new facilityView();
        facilityController facilityController = new facilityController(facility1, facilityView);

        // عرض بيانات المرفق
        System.out.println("Displaying Facility 1:");
        facilityController.updateView();

        // تحديث بيانات المرفق
        facilityController.setFacilityName("Computer Science College");
        facilityController.setFacilityType("College");
        facilityController.setFacilityLocation("Building C");

        // عرض البيانات بعد التحديث
        System.out.println("\nDisplaying Updated Facility 1:");
        facilityController.updateView();

        // تغيير المرفق وعرضه
        facilityController = new facilityController(facility2, facilityView);
        System.out.println("\nDisplaying Facility 2:");
        facilityController.updateView();

        // إنشاء العرض والمتحكم للتنبيهات
        notificationView notificationView = new notificationView();
        notificationController notificationController = new notificationController(notification1, notificationView);

        // عرض التنبيه
        System.out.println("\nDisplaying Notification 1:");
        notificationController.updateView();

        // تحديث بيانات التنبيه
        notificationController.setNotificationMessage("Class is rescheduled");
        notificationController.setNotificationType("Alert");

        // عرض التنبيه بعد التحديث
        System.out.println("\nDisplaying Updated Notification 1:");
        notificationController.updateView();

        // تغيير التنبيه وعرضه
        notificationController = new notificationController(notification2, notificationView);
        System.out.println("\nDisplaying Notification 2:");
        notificationController.updateView();    }
    
}
