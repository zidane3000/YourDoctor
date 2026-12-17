package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class orl extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.90125,-5.54668))
                .title("Dr. BENNIS Khalid")
                .snippet("Adresse:Boulevard Allal Ben Abdallah, Meknès 50000.Tel :+212535525515")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90324,-5.54565))
                .title("Dr. Lahlou Mustapha")
                .snippet("Adresse:Rue El Houcine Ben Ali, résidence Atlas B, Ave Mohammed V, Meknès.Tel :+212535524244")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90096,-5.54480))
                .title("Cabinet d'ORL et de Chirurgie cervico-faciale DR ALJ Zineb")
                .snippet("Adresse:Avenue Allal Ben Abdellah, Espace Al mostakbal Immeuble 33, ville nouvelle Etage 4 bureau 13, Meknès 50000.Tel :+212666446464")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
