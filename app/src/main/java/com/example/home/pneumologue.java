package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class pneumologue extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.90126,-5.54986))
                .title("Cabinet de Pneumologie Dr MIQOI")
                .snippet("Adresse:شارع انتسيرابي، Meknes.Tel :+212535525859")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90013,-5.54600))
                .title("Bencheikh Kebir")
                .snippet("Adresse:Rue settat .Tel :+212535527791")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
