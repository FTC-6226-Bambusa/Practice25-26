package org.firstinspires.ftc.teamcode.Bambusa.Autos;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

public class Auto extends LinearOpMode {
    // Create variables here

    @Override
    public void runOpMode() throws InterruptedException {
        // This runs at the start

        waitForStart();
        if (isStopRequested()) return;

        while (opModeIsActive()) {
            // This runs in a loop
        }
    }
}
