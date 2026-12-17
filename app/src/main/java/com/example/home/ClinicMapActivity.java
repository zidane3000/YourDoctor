package com.example.home;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MarkerOptions;

public abstract class ClinicMapActivity extends AppCompatActivity {
    private static final int REQUEST_LOCATION = 42;
    private static final String LOCATION = Manifest.permission.ACCESS_COARSE_LOCATION;
    private final LatLngBounds.Builder bounds = new LatLngBounds.Builder();
    private GoogleMap map;

    protected abstract void addClinics();

    protected final void addClinic(MarkerOptions marker) {
        bounds.include(marker.getPosition());
        map.addMarker(marker);
    }

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        if (!BuildConfig.HAS_MAPS_KEY) {
            Toast.makeText(this, R.string.missing_key, Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        setContentView(R.layout.clinic_map);
        Button locate = findViewById(R.id.locate);
        locate.setOnClickListener(view -> {
            if (ContextCompat.checkSelfPermission(this, LOCATION) == PackageManager.PERMISSION_GRANTED) {
                showLocation();
            } else {
                ActivityCompat.requestPermissions(this, new String[]{LOCATION}, REQUEST_LOCATION);
            }
        });
        SupportMapFragment fragment = (SupportMapFragment)
                getSupportFragmentManager().findFragmentById(R.id.clinic_map);
        fragment.getMapAsync(ready -> {
            if (isFinishing() || isDestroyed()) return;
            map = ready;
            map.getUiSettings().setZoomControlsEnabled(true);
            addClinics();
            locate.setEnabled(true);
            if (state == null) {
                map.setOnMapLoadedCallback(() -> {
                    map.setOnMapLoadedCallback(null);
                    int padding = Math.round(32 * getResources().getDisplayMetrics().density);
                    LatLngBounds area = bounds.build();
                    map.moveCamera(area.northeast.equals(area.southwest)
                            ? CameraUpdateFactory.newLatLngZoom(area.getCenter(), 15)
                            : CameraUpdateFactory.newLatLngBounds(area, padding));
                });
            }
        });
    }

    @Override
    public void onRequestPermissionsResult(int code, @NonNull String[] permissions,
                                           @NonNull int[] results) {
        super.onRequestPermissionsResult(code, permissions, results);
        if (code == REQUEST_LOCATION) showLocation();
    }

    private void showLocation() {
        if (map != null && ContextCompat.checkSelfPermission(this, LOCATION)
                == PackageManager.PERMISSION_GRANTED) {
            map.setMyLocationEnabled(true);
            findViewById(R.id.locate).setVisibility(android.view.View.GONE);
        } else {
            Toast.makeText(this, R.string.no_location, Toast.LENGTH_SHORT).show();
        }
    }
}
