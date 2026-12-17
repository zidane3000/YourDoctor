package com.example.home;

import org.junit.Test;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import static org.junit.Assert.*;

public class MapContractTest {
    private static String read(String path) throws IOException {
        return new String(Files.readAllBytes(Paths.get("src/main", path)), StandardCharsets.UTF_8);
    }

    @Test public void mapsKeyIsInjectedAndLocationIsOptional() throws IOException {
        String manifest = read("AndroidManifest.xml");
        assertTrue(manifest.contains("${MAPS_API_KEY}"));
        assertFalse(manifest.contains("ACCESS_FINE_LOCATION"));
        assertFalse(manifest.contains("ACCESS_BACKGROUND_LOCATION"));
    }

    @Test public void everySpecialtyHasMappedClinicsInMeknes() throws IOException {
        String manifest = read("AndroidManifest.xml");
        Matcher activities = Pattern.compile("android:name=\"\\.([a-z]+)\"").matcher(manifest);
        Pattern coordinates = Pattern.compile("new LatLng\\(\\s*([-0-9.]+)\\s*,\\s*([-0-9.]+)\\s*\\)");
        int specialties = 0;
        int markers = 0;
        while (activities.find()) {
            String name = activities.group(1);
            if (name.equals("splash")) continue;
            String source = read("java/com/example/home/" + name + ".java");
            Matcher points = coordinates.matcher(source);
            int count = 0;
            while (points.find()) {
                double lat = Double.parseDouble(points.group(1));
                double lng = Double.parseDouble(points.group(2));
                assertTrue(name, lat > 33 && lat < 34 && lng > -6 && lng < -5);
                count++;
            }
            assertTrue(name, count > 0);
            assertEquals(name, source.split("addClinic\\(", -1).length - 1, count);
            specialties++;
            markers += count;
        }
        assertEquals(17, specialties);
        assertEquals(67, markers);
    }
}
