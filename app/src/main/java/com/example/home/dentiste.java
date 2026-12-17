package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class dentiste extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.86282595536128, -5.578006361315124))
                .title(" Cabinet dentaire Dr. Kaoutar Silorh")
                .snippet("N° 43, Appt 8 (2° étage), Avenue Med VI Lot Hafida Marjane 2 .Tel :+212 5354-58038")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng( 33.86829715676737, -5.5536181085537155))
                .title(" Bouhfna Hafid (Dentiste)")
                .snippet("5, Av. Madrassa, Zitoune, Meknès ,Tel :+212 534-103603")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng( 33.88054588775031, -5.565678338001171))
                .title(" Ksourou Sara (Dentiste)")
                .snippet("198, Av Abdelkrim El Khattabi, Sbata , Meknès ,Tel :+212 5355-38309")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng( 33.89826166483203, -5.544429372970839 ))
                .title(" RIAHI ALI - CHIRURGIEN DENTISTE")
                .snippet("28 Rue Amir Abdelkader، 2ème étage - App num 3، Meknès .Tel :+212 5355-22016")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(  33.896981758072236, -5.548287306274901))
                .title(" Cabinet Dentaire Dr. Yassir Houari")
                .snippet("App20. imm 26. Avenue Idriss 2. hamria, 50000 Meknes .Tel :+212535524585")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
