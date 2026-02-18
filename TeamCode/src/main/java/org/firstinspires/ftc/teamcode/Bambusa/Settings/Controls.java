package org.firstinspires.ftc.teamcode.Bambusa.Settings;

import com.qualcomm.robotcore.hardware.Gamepad;

public class Controls {
    // Gamepad 1 and Gamepad 2
    public Gamepad g1, g2;

    // Drive controls
    public Drive drive;

    public Controls(Gamepad gamepad1, Gamepad gamepad2) {
        g1 = gamepad1;
        g2 = gamepad2;

        drive = new Drive();
    }

    // Drive controls
    public class Drive {
        // Forward motion of the robot
        public double forward() {
            return -g1.left_stick_y; // Inverted
        }

        // Strafing motion of the robot
        public double strafe() {
            return g1.left_stick_x;
        }

        // Turning
        public double turn() {
            return g1.right_stick_x;
        }

        // Lerp to boost speed
        public double boost() {
            return g1.right_trigger;
        }

        // Resets robot forward direction to current heading
        public boolean resetIMU() {
            return g1.options;
        }
    }
}
