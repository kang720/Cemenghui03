package com.example.cemenghui03.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

/**
 * Local unit tests for {@link Item1}.
 */
public class Item1Test {

    @Test
    public void constructor_setsAllFields() {
        Item1 item = new Item1("Annual Meeting", "2025-01-01");

        assertEquals("Annual Meeting", item.getTitle());
        assertEquals("2025-01-01", item.getDate());
    }

    @Test
    public void setters_updateFields() {
        Item1 item = new Item1("old", "2000-01-01");

        item.setTitle("new title");
        item.setDate("2030-12-31");

        assertEquals("new title", item.getTitle());
        assertEquals("2030-12-31", item.getDate());
    }

    @Test
    public void constructor_allowsNullValues() {
        Item1 item = new Item1(null, null);

        assertNull(item.getTitle());
        assertNull(item.getDate());
    }
}
