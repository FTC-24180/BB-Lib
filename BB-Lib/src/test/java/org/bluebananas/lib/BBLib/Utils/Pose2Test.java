package org.bluebananas.lib.BBLib.Utils;

import org.junit.Test;

import static org.junit.Assert.*;

public class Pose2Test {

    // --- Constructor Tests ---

    @Test
    public void testConstructorWithVectorAndDouble() {
        Vector2 vec = new Vector2(0.0, 0.0);
        double theta = 0.0;

        Pose2 pose = new Pose2(vec, theta);

        assertSame(vec, pose.vector);
        assertEquals(0.0, pose.t, 0.0);
    }

    @Test
    public void testConstructorWithNonZeroValues() {
        Vector2 vec = new Vector2(3.0, 4.0);
        double theta = Math.PI / 2;

        Pose2 pose = new Pose2(vec, theta);

        assertSame(vec, pose.vector);
        assertEquals(theta, pose.t, 0.0);
    }

    // --- Public Member Tests ---

    @Test
    public void testPublicMemberVector() {
        Vector2 vec = new Vector2(0.0, 0.0);
        Pose2 pose = new Pose2(vec, 0.0);

        assertNotNull(pose.vector);
        assertSame(vec, pose.vector);

        // Verify the vector inside the pose reflects the original
        assertEquals(0.0, pose.vector.x, 0.0);
        assertEquals(0.0, pose.vector.y, 0.0);
    }

    @Test
    public void testPublicMemberT() {
        Vector2 vec = new Vector2(0.0, 0.0);
        double theta = Math.PI;

        Pose2 pose = new Pose2(vec, theta);

        assertEquals(theta, pose.t, 0.0);
    }
}
