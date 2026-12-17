package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class generaliste extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.86960129963499, -5.576749421673429))
                .title("Dr MOUATASSIM Asmaa")
                .snippet("imm A15 appt 5, 1 Quartier El Mansour, Meknès.Tel :+212550121068")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.88428081524327, -5.568852998540514))
                .title("Cabinet Médical Dr Siham ARRACH")
                .snippet("Abd Elkarim Elkhattabi، Sbata، Meknes.Tel :+212649932359")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.87273694219613, -5.550141908637058))
                .title("Dr berkane abdelmalek")
                .snippet("15 diour tazi hay ssmba roua, Meknès 50000.")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90344589575624, -5.546622850380274))
                .title("Dr ZYANI Ahmed Abdelilah")
                .snippet("bureau 25 angle, Rue de Tarfaya, Meknès.Tel :+212535552699")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.863044583615505, -5.57777939014882))
                .title("Dr. Mohdi Alaoui Belghit")
                .snippet(" Meknes.Tel :+212535464516")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.85798416500163, -5.587478258074887))
                .title("Cabinet Dr KARIM Réda")
                .snippet("Lotissement al Mountazah 2 , Immeuble 26 , 1er étage Appartement N 3, Meknès.Tel :+212532015580")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
