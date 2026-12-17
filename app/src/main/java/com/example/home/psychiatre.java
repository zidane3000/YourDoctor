package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class psychiatre extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.89915,-5.54909))
                .title("dr belaizi mohamed")
                .snippet("50000, Meknès 50000.Tel :+212535511932")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89676,-5.54634))
                .title("Dr hind amine")
                .snippet("n, 19, bd Idriss ll, 2 et.n3 v, Meknès.Tel :+212535514140")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89746,-5.54596))
                .title("Mabrouki Jaouad")
                .snippet("37, Av. Allal Ben Abdellah Imm. Alwatanya, 5°Et., Meknès, 50000.Tel :+212535510189")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89843,-5.55128))
                .title("Rahmani Hamid")
                .snippet("6 Rue Kenitra, Meknès.Tel :+212535523366")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
