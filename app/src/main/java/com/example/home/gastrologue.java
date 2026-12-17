package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class gastrologue extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.89691135579756, -5.548184890761887))
                .title("Dr Nora Bousfiha gastro entérologue et proctologue")
                .snippet("26 Avenue Idriss II Bureaux Place Administrative، Meknes 50000.Tel :+212535526385")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.903395005605276, -5.544163939186445))
                .title(" Dr ABDALLAOUI Ouafae Medecine Interne")
                .snippet("Angle rue Tarfaya et my Ali Chrif 3ème étage N17, Meknès 50000.Tel :+212535521144")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.899408081769444, -5.546785814075281))
                .title(" Dr. BENHALLAM Abdelahad Gastro-entérologue")
                .snippet("15 Ave Mohammed V, Meknes ,Tel :+212535515253")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
