package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class cardio extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.90016,-5.54845))
                .title("Cabinet" +" cardiologie Dr Basri Maha")
                .snippet("Adresse:Zankat Ferhat Hachehad, Meknes  .Tel :+212622028883")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89884,-5.54643))
                .title("Cabinet" +" Cabinet de Cardiologie Dr Saïd AMRIOUI")
                .snippet("Adresse:imm 14 Rue de I'Atlas, Meknès 50000 .Tel :+212535512623")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89925,-5.54877))
                .title(" Cabinet de Cardiologie Dr MECHTI Abdelilah")
                .snippet("Adresse:8 Rue d'Accra, Meknès 50000 .Tel :+212535515885")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90067,-5.54510))
                .title("Cabinet de Cardiologie Dr Guennoun Halim")
                .snippet("Adresse : 17 Rue de l'atlas, Meknès 50000 . Tel :+212535516161")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89974,-5.55051))
                .title(" Dr. FAYCAL BENTAYEB")
                .snippet("Adresse:10, rue Tétouan MEKNES .Tel :  05 35 52 09 36")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90195,-5.54870))
                .title("DR. Assal Khadija - Spécialiste en cardiologie et maladies vasculaires et hypertension artérielle ")
                .snippet("Adresse: Imm de Bureaux Amine , Angle Rue Tarfaya et Rue Mly Ali Cherif Appt 23 Etage, Meknès .Tel : +212661455471")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
