package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class chirurgien extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.90367,-5.53259))
                .title("Docteur Tadlaoui Hbibi Mostafa cabinet de chirurgie")
                .snippet("Adresse:Angle rue Tarfaya et My Ali Chrif 2ème étage N°10 V.N، Meknes 50000 .Tel :+212535520999")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90516,-5.54751))
                .title("Cabinet Dr Benlahbib Abdelaziz")
                .snippet("Adresse:20 Rue de Tarfaya, Meknès 50000.Tel :+212535517301")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90294,-5.54998))
                .title("DR. Mohammed Ouali Alami")
                .snippet("14 Rue d'Accra, Meknès 50000 .Tel :+212535400503")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
