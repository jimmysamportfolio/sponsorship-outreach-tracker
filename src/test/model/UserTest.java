package model;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

public class UserTest {
    private User testUser;

    @Test
    public void testConstructor() {
        testUser = new User(1, "Jimmy", "Partnerships Director");
        assertEquals(1, testUser.getId());
        assertEquals("Jimmy", testUser.getName());
        assertEquals("Partnerships Director", testUser.getPosition());
    }

}