package com.example.cemenghui03.entity;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Local unit tests for {@link Item4}.
 */
public class Item4Test {

    @Test
    public void constructor_setsAllFields() {
        Item4 item = new Item4(5, "News name", "Intro", "Full content", "2025-06-01");

        assertEquals(5, item.getImg());
        assertEquals("News name", item.getName());
        assertEquals("Intro", item.getIntroduction());
        assertEquals("Full content", item.getContent());
        assertEquals("2025-06-01", item.getDate());
    }

    @Test
    public void setters_updateFields() {
        Item4 item = new Item4(0, "n", "i", "c", "d");

        item.setImg(11);
        item.setName("Updated name");
        item.setIntroduction("Updated intro");
        item.setContent("Updated content");
        item.setDate("2026-07-11");

        assertEquals(11, item.getImg());
        assertEquals("Updated name", item.getName());
        assertEquals("Updated intro", item.getIntroduction());
        assertEquals("Updated content", item.getContent());
        assertEquals("2026-07-11", item.getDate());
    }
}
