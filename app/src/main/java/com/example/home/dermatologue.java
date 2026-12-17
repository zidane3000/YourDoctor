package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class dermatologue extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.87017968384175, -5.576046398967975))
                .title(" cabinet Dr Alaoui Elharrouni AICHA")
                .snippet("3ème étage, N 14-imm.9 Lot. Rizana، Avenue Mohammed VI، Meknes 50050.Tel :+212535470617")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng( 33.89646439976427, -5.543406466631753))
                .title("DR BOUIDIDA BAHAA")
                .snippet("Appt n°6. 2ème étage. Immeuble, n°8 Ave Nehru, Meknes 50000.Tel :+212535522404")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90070729218112, -5.546182215913363))
                .title("Cabinet Dr Salma SALIM ")
                .snippet("N, Bureaux El Idrissi, 20 angle rue El Houssine Ben Ali et rue Tarfaya, Étage 3, N°14, V, Meknès 50000.Tel :+212535517859")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng( 33.897550761075344, -5.545266293181888))
                .title("Dr. BenKirane dermatologue")
                .snippet("Boulevard Allal Ben Abdallah, Meknès, Morocco.Tel :+212535527120")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89843025317636, -5.544192900571931))
                .title("Cabinet de dermatologie Dr Laamari Kaoutar")
                .snippet("N, Bureaux LMROWA, Rue Al Amir Mly Abdel Kader, Etage 4, Bureau 19 V, Meknès 50000.Tel :+212535511613")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
