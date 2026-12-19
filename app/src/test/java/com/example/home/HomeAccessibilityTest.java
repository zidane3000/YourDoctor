package com.example.home;

import org.junit.Before;
import org.junit.Test;
import org.w3c.dom.Element;
import org.w3c.dom.Node;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.parsers.DocumentBuilderFactory;

import static org.junit.Assert.*;

// Static layout contracts. Device testing is still needed for actual focus and font rendering.
public class HomeAccessibilityTest {
    private Element scroll;
    private Element column;
    private List<Element> buttons;
    private final Map<String, String> style = new HashMap<>();

    private static Element resource(String path) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        return factory.newDocumentBuilder().parse(new File("src/main/res", path + ".xml"))
                .getDocumentElement();
    }

    private static List<Element> children(Element parent) {
        List<Element> elements = new ArrayList<>();
        for (Node node = parent.getFirstChild(); node != null; node = node.getNextSibling()) {
            if (node instanceof Element) elements.add((Element) node);
        }
        return elements;
    }

    private String attr(Element button, String name) {
        String key = "android:" + name;
        return button.hasAttribute(key) ? button.getAttribute(key) : style.getOrDefault(key, "");
    }

    @Before public void readHome() throws Exception {
        scroll = resource("layout/activity_main");
        assertEquals(1, children(scroll).size());
        column = children(scroll).get(0);
        buttons = children(column);
        assertEquals("TextView", buttons.remove(0).getTagName());
        assertEquals(17, buttons.size());
        for (Element entry : children(resource("values/styles"))) {
            if (entry.getAttribute("name").equals("SpecialtyButton")) {
                for (Element item : children(entry)) {
                    style.put(item.getAttribute("name"), item.getTextContent().trim());
                }
            }
        }
        for (Element button : buttons) {
            assertEquals("@style/SpecialtyButton", button.getAttribute("style"));
        }
    }

    @Test public void smallScreensCanScrollAndLargeTextCanWrap() {
        assertEquals("ScrollView", scroll.getTagName());
        assertEquals("vertical", column.getAttribute("android:orientation"));
        assertEquals("wrap_content", column.getAttribute("android:layout_height"));
        assertEquals("match_parent", column.getAttribute("android:layout_width"));
        for (Element button : buttons) {
            assertEquals("match_parent", attr(button, "layout_width"));
            assertEquals("wrap_content", attr(button, "layout_height"));
            assertNotEquals("true", attr(button, "singleLine"));
            assertEquals("", attr(button, "maxLines"));
            assertEquals("", attr(button, "lines"));
            assertFalse(attr(button, "ellipsize").matches("start|end|middle|marquee"));
            String size = attr(button, "textSize");
            assertTrue(size.endsWith("sp"));
        }
    }

    @Test public void keyboardTargetsHaveVisibleFocus() throws Exception {
        for (Element button : buttons) {
            assertTrue(button.getTagName().endsWith(".MaterialButton"));
            assertEquals("true", attr(button, "focusable"));
            assertEquals("true", attr(button, "clickable"));
            assertNotEquals("false", attr(button, "enabled"));
            assertTrue(Integer.parseInt(attr(button, "minHeight").replace("dp", "")) >= 48);
        }
        assertEquals("@color/specialty_stroke", style.get("strokeColor"));
        assertTrue(Integer.parseInt(style.get("strokeWidth").replace("dp", "")) > 0);
        List<Element> states = children(resource("color/specialty_stroke"));
        Element focus = states.get(0);
        assertEquals("true", focus.getAttribute("android:state_focused"));
        assertNotEquals(states.get(states.size() - 1).getAttribute("android:color"),
                focus.getAttribute("android:color"));
    }

    @Test public void eachDestinationKeepsItsFrenchLabelInTraversalOrder() throws Exception {
        String[] labels = {
                "Dentiste", "Cardiologue", "Médecin généraliste", "Gastro-entérologue",
                "Gynécologue", "Radiologue", "Dermatologue et vénérologue", "Neurologue",
                "Pédiatre", "Allergologue", "Psychiatre", "ORL", "Ophtalmologue",
                "Vétérinaire", "Rhumatologue", "Chirurgien", "Pneumologue"
        };
        Map<String, String> strings = new HashMap<>();
        for (Element entry : children(resource("values/strings"))) {
            strings.put("@string/" + entry.getAttribute("name"), entry.getTextContent());
        }
        for (int i = 0; i < labels.length; i++) {
            Element button = buttons.get(i);
            assertEquals("@+id/card" + (i + 1), attr(button, "id"));
            assertEquals(labels[i], strings.get(attr(button, "text")));
        }
    }
}
