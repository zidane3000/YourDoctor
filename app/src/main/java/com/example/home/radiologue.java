package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class radiologue extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.90088,-5.54805))
                .title("Radiologie volubilis meknes")
                .snippet("Adresse:Imm 6 Rue Pasteur, Meknès  .Tel :+212535527317")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89978,-5.54894))
                .title("Cabinet" +" Centre De Radiologie Et D'imagerie Médicale NAKHIL")
                .snippet("Adresse:17, Rue Antsirabé RDC N°9 -V.N- Meknès، Rue Antsirabé, Meknes .Tel :+212535524478")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89925,-5.55163))
                .title(" Radiologie")
                .snippet("Ave Hassan II, Meknes .Tel :+212535516366")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
