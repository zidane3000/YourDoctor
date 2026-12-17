package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class allergologue extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.93675,-5.52882)).title("Dr. Lekbir Bencheikh").snippet(
                "Meknès" +
                "Adresse : bd Allal Ben Abdallah, rue Settat imm.2 n°1 MEKNES" +
                " TEL :05355-27791").icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
