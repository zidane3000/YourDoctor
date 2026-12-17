package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class gynecologue extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.90088682296526, -5.546209926752188))
                .title("Dr Mohamed HALADI")
                .snippet("20 Rue houcine ben ali Meknes 50000.Tel :+212535400055")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89793032061374, -5.548119659366238))
                .title("Dr Bousfiha najoua , gynécologie-obstétrique")
                .snippet("26 avenue idriss 2 , bureau n 10 , 3 Eme Etage, Bureaux place administrative, VN، Meknes 50000.Tel :+212535525849")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90167045698283, -5.547518844453556))
                .title("Dr Miloudi Ahmed Gynécologue - Obstétricien")
                .snippet("Angle rue Tarfaya et My Ali Chrif 1er Etage, N2, Meknès 50000.Tel :+212535520575")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89998513921105, -5.551504542557863))
                .title("Dr Naziha ADMI Gynécologue Obstétrique")
                .snippet("18 Ave Hassan II, Meknes 50000.Tel :+212535517687")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.87311914766786, -5.579105683342653))
                .title("Dr melkaoui fatima gynecologue")
                .snippet("n81، Meknes 50000.Tel :+212671792302")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
