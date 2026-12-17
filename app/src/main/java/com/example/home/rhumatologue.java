package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class rhumatologue extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.89800,-5.54624))
                .title("dMohamed Hossam Toufique R.")
                .snippet("Adresse:19,Boulevard Allal Ben Abdallah, 2°étage. n°6 V.N, Meknès.Tel :+212535524617")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
