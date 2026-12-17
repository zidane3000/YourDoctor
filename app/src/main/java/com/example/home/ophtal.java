package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class ophtal extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.90238,-5.54703))
                .title("Dr HAJIB Ahmed")
                .snippet("Adresse:Rue Taroudant, Meknès.Tel :+212535515288")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90649,-5.59641))
                .title("Dr Daoudi")
                .snippet("Adresse: Meknès.Tel :+212535552872")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89800,-5.54624))
                .title("Docteur Mohamed Errai")
                .snippet("Adresse:Appt 3, Rés l'oranger, 16 Ave Hassan II, Meknes 50000.Tel :+212535517686")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89654,-5.53690))
                .title("Ophtalmologie dr Douhal")
                .snippet("Adresse:Unnamed Road, Meknes.Tel :...")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90238,-5.54531))
                .title("Dr.Abaik Taoufik")
                .snippet("Adresse:appt 9,etage, 27 Ave Mohammed V, Meknès.Tel :+212535515905")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
