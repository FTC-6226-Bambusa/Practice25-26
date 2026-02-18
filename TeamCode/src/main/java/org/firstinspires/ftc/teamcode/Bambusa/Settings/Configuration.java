package org.firstinspires.ftc.teamcode.Bambusa.Settings;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.hardware.DcMotorSimple;

@Configurable
public class Configuration {
    // Drive Train
    public static class MecanumDrive {
        // Whether to enable field centric or robot centric drive
        public static boolean useFieldCentricDrive = true;

        // IMU orientation
        public static RevHubOrientationOnRobot imuOrientation = new RevHubOrientationOnRobot(RevHubOrientationOnRobot.LogoFacingDirection.LEFT,
                                                                                             RevHubOrientationOnRobot.UsbFacingDirection.UP);

        // Speed
        public static double normalSpeed = 0.7;
        public static double boostSpeed = 1.0;

        // Motor directions
        public static class Directions {
            public static DcMotorSimple.Direction bl = DcMotorSimple.Direction.REVERSE;
            public static DcMotorSimple.Direction br = DcMotorSimple.Direction.REVERSE;
            public static DcMotorSimple.Direction fl = DcMotorSimple.Direction.REVERSE;
            public static DcMotorSimple.Direction fr = DcMotorSimple.Direction.REVERSE;
        }

        // Hardware map names
        public static class Names {
            public static String bl = "backLeftMotor";
            public static String br = "backRightMotor";
            public static String fl = "frontLeftMotor";
            public static String fr = "frontRightMotor";

            public static String imu = "imu";
        }
    }

    // Localization
    public static class Localization {
        public static class Directions {
            // Get Matthew to do this
        }

        public static class Names {
            public static String rightOdo = "rightOdo";
            public static String leftOdo = "leftOdo";
            public static String strafeOdo = "strafeOdo";
        }
    }
}
