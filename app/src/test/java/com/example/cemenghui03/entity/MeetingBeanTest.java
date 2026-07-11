package com.example.cemenghui03.entity;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Local unit tests for {@link MeetingBean}.
 */
public class MeetingBeanTest {

    private MeetingBean newMeeting() {
        return new MeetingBean(
                "Quality Summit",
                "Annual quality summit",
                "2025-09-20",
                "Beijing",
                "CEQMA",
                "Registration, Keynote, Panel",
                "回执信息",
                8);
    }

    @Test
    public void constructor_setsAllFields() {
        MeetingBean meeting = newMeeting();

        assertEquals("Quality Summit", meeting.getName());
        assertEquals("Annual quality summit", meeting.getDesc());
        assertEquals("2025-09-20", meeting.getData());
        assertEquals("Beijing", meeting.getLocation());
        assertEquals("CEQMA", meeting.getCompany());
        assertEquals("Registration, Keynote, Panel", meeting.getProcess());
        assertEquals("回执信息", meeting.getAttendence());
        assertEquals(8, meeting.getImg());
    }

    @Test
    public void setters_updateFields() {
        MeetingBean meeting = newMeeting();

        meeting.setName("New name");
        meeting.setDesc("New desc");
        meeting.setData("2030-01-01");
        meeting.setLocation("Shanghai");
        meeting.setCompany("New Co");
        meeting.setProcess("New process");
        meeting.setAttendence("New attendence");
        meeting.setImg(20);

        assertEquals("New name", meeting.getName());
        assertEquals("New desc", meeting.getDesc());
        assertEquals("2030-01-01", meeting.getData());
        assertEquals("Shanghai", meeting.getLocation());
        assertEquals("New Co", meeting.getCompany());
        assertEquals("New process", meeting.getProcess());
        assertEquals("New attendence", meeting.getAttendence());
        assertEquals(20, meeting.getImg());
    }
}
