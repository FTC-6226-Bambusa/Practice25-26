package org.firstinspires.ftc.teamcode.Bambusa.Subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Bambusa.Settings.Controls;

public class Robot {
    // Matthew you got this
    // TODO:
        // Create a variable for the Controls class (named control).
    public Controls controls;

        // Create a variable for the MecanumDrive class (named drive).
    public MecanumDrive drive;

        // Create a constructor for Robot -> EX: public Robot(HardwareMap hardwareMap, Controls controls)
    public Robot(HardwareMap hardwareMap, Controls controls) {
        // Controls
        this.controls = controls;

        // Drive
        this.drive = new MecanumDrive(hardwareMap);

        init();
    }

    public void init() {
        // Nothing yet
    }

    public void update(Telemetry telemetry) {
        // Driving robot
        drive.run(controls.drive.forward(),
                  controls.drive.strafe(),
                  controls.drive.turn(),
                  controls.drive.boost(),
                  controls.drive.resetIMU());
    }

}
