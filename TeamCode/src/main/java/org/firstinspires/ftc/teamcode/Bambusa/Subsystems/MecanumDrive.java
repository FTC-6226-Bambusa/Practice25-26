package org.firstinspires.ftc.teamcode.Bambusa.Subsystems;

import com.bylazar.configurables.annotations.Configurable;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.Bambusa.Helpers.MathPlus;
import org.firstinspires.ftc.teamcode.Bambusa.Settings.Configuration;

@Configurable
public class MecanumDrive {
    // Drive motors
    public DcMotor fl, fr, bl, br;

    // IMU
    public IMU imu;

    // boi boi boi boi boi boi beanzzzz breathe in.... boiiiiiii
    public MecanumDrive(HardwareMap hardwareMap) {
        // Wheel motors
        fl = hardwareMap.get(DcMotor.class, Configuration.MecanumDrive.Names.fl);
        fr = hardwareMap.get(DcMotor.class, Configuration.MecanumDrive.Names.fr);
        bl = hardwareMap.get(DcMotor.class, Configuration.MecanumDrive.Names.bl);
        br = hardwareMap.get(DcMotor.class, Configuration.MecanumDrive.Names.br);

        // IMU
        imu = hardwareMap.get(IMU.class, Configuration.MecanumDrive.Names.imu);

        // Initializing
        init();
    }

    public void init() {
        // Initializing IMU and setting IMU direction
        imu.initialize(new IMU.Parameters(Configuration.MecanumDrive.imuOrientation));
        imu.resetYaw();

        // Setting motor directions
        fl.setDirection(Configuration.MecanumDrive.Directions.fl);
        fr.setDirection(Configuration.MecanumDrive.Directions.fr);
        bl.setDirection(Configuration.MecanumDrive.Directions.bl);
        br.setDirection(Configuration.MecanumDrive.Directions.br);
    }

    // Field centric drive
    public void run(double forward, double strafe, double turn, double boost, boolean resetYaw) {
        double y = forward;
        double x = strafe;
        double rx = turn;

        // Resets forward direction to current robot forward direction
        if (resetYaw) {
            imu.resetYaw();
        }

        double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);

        // Rotate the movement direction counter to the bot's rotation
        double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
        double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

        rotX = rotX * 1.1;  // Counteract imperfect strafing

        // Denominator is the largest motor power (absolute value) or 1
        double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
        double flP = (rotY + rotX + rx) / denominator;
        double blP = (rotY - rotX + rx) / denominator;
        double frP = (rotY - rotX - rx) / denominator;
        double brP = (rotY + rotX - rx) / denominator;

        // Speed modification
        double factor = MathPlus.lerp(Configuration.MecanumDrive.normalSpeed,
                                      Configuration.MecanumDrive.boostSpeed,
                                      boost);

        // Applying motor power
        fl.setPower(flP * factor);
        bl.setPower(blP * factor);
        fr.setPower(frP * factor);
        br.setPower(brP * factor);
    }
}
