package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class neurologue extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.89935,-5.55155))
                .title("Dr Mouni Neurologue Meknes")
                .snippet("Adresse:16 avenue Hassan II résidence l'oranger, appt 8 A côté de la pharmacie nouvelle، Meknes 50000.Tel :+212535510646")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89878,-5.55072))
                .title("Benchemsi Anas")
                .snippet("Adresse:10 Rue du Tetouan, Meknès 50000.Tel :+212535511424")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89917,-5.54925))
                .title("Pr Hassani Rachid")
                .snippet("Adresse:Rue Antsirabé, Meknès.Tel :+212535525108")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90012,-5.54601))
                .title("Dr abdelhadi rouimi")
                .snippet("Adresse:20 rue el houcine ben ali immeuble idrissi bureau n°20, 4étage ,v.n, Meknès 50000.Tel :+212535528486")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
