/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.facility;
import View.facilityView;

public class facilityController {
    private facility model;
    private facilityView view;

    public facilityController(facility model, facilityView view) {
        this.model = model;
        this.view = view;
    }

    // تحديث العرض بناءً على البيانات
    public void updateView() {
        view.displayFacility(model);
    }

    // تحديث بيانات المرفق
    public void setFacilityName(String name) {
        model.setName(name);
    }

    public void setFacilityType(String type) {
        model.setType(type);
    }

    public void setFacilityLocation(String location) {
        model.setLocation(location);
    }
}
