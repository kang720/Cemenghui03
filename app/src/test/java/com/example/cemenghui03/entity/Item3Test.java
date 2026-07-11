package com.example.cemenghui03.entity;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Local unit tests for {@link Item3}.
 */
public class Item3Test {

    @Test
    public void constructor_setsAllFields() {
        Item3 item = new Item3(3, "Cooperation content", "ACME Corp");

        assertEquals(3, item.getImg());
        assertEquals("Cooperation content", item.getContent());
        assertEquals("ACME Corp", item.getCompany());
    }

    @Test
    public void setters_updateFields() {
        Item3 item = new Item3(0, "old", "old co");

        item.setImg(99);
        item.setContent("new content");
        item.setCompany("New Co");

        assertEquals(99, item.getImg());
        assertEquals("new content", item.getContent());
        assertEquals("New Co", item.getCompany());
    }
}
