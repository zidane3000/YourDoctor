package com.example.home;

import org.junit.Test;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.xml.parsers.DocumentBuilderFactory;

import static org.junit.Assert.*;

public class NavigationContractTest {
    // Historical order of the specialties on the home screen.
    private static final String[] DESTINATIONS = {
            "dentiste", "cardio", "generaliste", "gastrologue", "gynecologue",
            "radiologue", "dermatologue", "neurologue", "pediatre", "allergologue",
            "psychiatre", "orl", "ophtal", "veterinaire", "rhumatologue", "chirurgien",
            "pneumologue"
    };

    private static NodeList elements(String file, String tag) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        return factory.newDocumentBuilder().parse(new File("src/main", file))
                .getElementsByTagName(tag);
    }

    @Test public void allCardsOpenTheExpectedDeclaredActivityExactlyOnce() throws Exception {
        Map<String, String> expected = new HashMap<>();
        for (int i = 0; i < DESTINATIONS.length; i++) {
            expected.put("card" + (i + 1), DESTINATIONS[i]);
        }

        Set<String> cards = new HashSet<>();
        NodeList views = elements("res/layout/activity_main.xml", "*");
        for (int i = 0; i < views.getLength(); i++) {
            Element view = (Element) views.item(i);
            String id = view.getAttribute("android:id").replaceFirst("^@\\+?id/", "");
            if (id.startsWith("card") || view.getTagName().endsWith("CardView")) {
                assertTrue("Duplicate card: " + id, cards.add(id));
            }
        }
        assertEquals(expected.keySet(), cards);

        Set<String> activities = new HashSet<>();
        NodeList entries = elements("AndroidManifest.xml", "activity");
        for (int i = 0; i < entries.getLength(); i++) {
            String name = ((Element) entries.item(i)).getAttribute("android:name")
                    .replaceFirst("^(com\\.example\\.home)?\\.", "");
            assertTrue("Duplicate activity: " + name, activities.add(name));
        }
        assertTrue(activities.remove("MainActivity"));
        assertTrue(activities.remove("splash"));
        assertEquals(new HashSet<>(expected.values()), activities);

        String source = new String(Files.readAllBytes(Paths.get(
                "src/main/java/com/example/home/MainActivity.java")), StandardCharsets.UTF_8);
        Matcher calls = Pattern.compile("\\bbind\\s*\\(\\s*R\\.id\\.(\\w+)\\s*,\\s*(\\w+)\\.class\\s*\\)\\s*;")
                .matcher(source.replaceAll("(?s)/\\*.*?\\*/|//[^\\r\\n]*", ""));
        Map<String, String> actual = new HashMap<>();
        Set<String> targets = new HashSet<>();
        while (calls.find()) {
            String card = calls.group(1);
            String destination = calls.group(2);
            assertNull("Duplicate binding: " + card, actual.put(card, destination));
            assertTrue("Duplicate destination: " + destination, targets.add(destination));
        }
        assertEquals(expected, actual);
    }
}
