package com.example.cemenghui03.entity;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.Test;

/**
 * Local unit tests for {@link Item2}.
 */
public class Item2Test {

    @Test
    public void allArgsConstructor_setsAllFields() {
        Item2 item = new Item2(42, "10:00", "Keynote", "Alice");

        assertEquals(42, item.getImg());
        assertEquals("10:00", item.getTime());
        assertEquals("Keynote", item.getTitle());
        assertEquals("Alice", item.getAuthor());
    }

    @Test
    public void defaultConstructor_leavesFieldsAtDefaults() {
        Item2 item = new Item2();

        assertEquals(0, item.getImg());
        assertNull(item.getTime());
        assertNull(item.getTitle());
        assertNull(item.getAuthor());
    }

    @Test
    public void setters_updateFields() {
        Item2 item = new Item2();

        item.setImg(7);
        item.setTime("12:30");
        item.setTitle("Workshop");
        item.setAuthor("Bob");

        assertEquals(7, item.getImg());
        assertEquals("12:30", item.getTime());
        assertEquals("Workshop", item.getTitle());
        assertEquals("Bob", item.getAuthor());
    }
}
