package com.example.home;

import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class pediatre extends ClinicMapActivity {
    @Override
    protected void addClinics() {
        addClinic(new MarkerOptions().position(new LatLng(33.90295,-5.54831))
                .title("Cabinet De Pédiatrie à Meknès Dr Noureddine ZAHER")
                .snippet("Résidence Karzazi, Appartement N° 4 premier étage، Rue d'Accra, Meknes 50000.Tel :+212535401111")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90452,-5.54540))
                .title("Cabinet de Pédiatrie Dr.Tayache Ibtissam طب الاطفال والرضع الدكتورة الطياش ابتسام")
                .snippet("Adresse:Rue de Tarfaya, étage 3, bureau 15، Meknes 50000.Tel :+212535521290")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89882,-5.54591))
                .title("Dr Filali Ansary Omar د. فيلالي أنصاري عمر")
                .snippet("Adresse:28 شارع محمد الخامس،, Meknès.Tel :+212535528729")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90281,-5.55295))
                .title("Pédiatre belmjdoub بلمجدوب")
                .snippet("Adresse:37 Ave Hassan II, Meknes.Tel :+212661174535")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.89954,-5.54677))
                .title("Pédiatre Dr Zoubida BALLAZIRI")
                .snippet("Adresse:2ème étage, V. N, 9 rue benzert, Av Idriss II N° 4, Meknès.Tel :+212535525040")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90153,-5.54952))
                .title("Cabinet de Pediatrie Dr Fellat Rachida")
                .snippet("Adresse:4 Rue Dakhla, Meknès 50000.Tel :+212661062455")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90238,-5.54660))
                .title("Cabinet de Pediatrie Dr Hamdouch Seddik")
                .snippet("Adresse:6 Rue Hussein Ben Ali, Meknes 50000.Tel :+212661159021")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.87622,-5.54099))
                .title("Dr AMOR Raja Pédiatre")
                .snippet("Adresse:Angle Rue Tarfaya et My Ali Chrif 3ème étage N°20 VN, Meknès 50000.Tel :+212535516597")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90011,-5.54797))
                .title("Cabinet pédiatrique El Hassani")
                .snippet("Adresse:Bureaux Place administrative, 26 Av. Idriss 2 Bureau N°16 4ème étage (en face station Total, Meknès 50000.Tel :+212535527704")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
        addClinic(new MarkerOptions().position(new LatLng(33.90153,-5.55175))
                .title("Cabinet de pédiatrie Dr Gnioui Noura")
                .snippet("Adresse:Bureau 13, 4éme étage, Résidences les orangers, Avenue Hassan 2 Prés de la pharmacie nouvelle, Meknès 50000.Tel :+212535528468")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_VIOLET)));
    }
}
