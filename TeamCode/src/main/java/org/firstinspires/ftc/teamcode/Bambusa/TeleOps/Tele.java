package org.firstinspires.ftc.teamcode.Bambusa.TeleOps;

import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Bambusa.Settings.Controls;
import org.firstinspires.ftc.teamcode.Bambusa.Subsystems.Robot;

import java.util.List;

// TODO -> For MAX -> Teach Matthew team mutability of objects vs. primitives :)

@TeleOp(name = "teleop my beloved", group="COMPETITION")
public class Tele extends OpMode {

    private List<LynxModule> hubs;
    public Controls controls;
    public Robot robot;

    @Override
    public void init() {
        // Getting hubs
        hubs = hardwareMap.getAll(LynxModule.class);

        // Enable manual bulk caching
        for (LynxModule hub : hubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }

        // Controls
        controls = new Controls(gamepad1, gamepad2);

        // Robot
        robot = new Robot(hardwareMap, controls);
    }

    @Override
    public void init_loop() {

    }

    @Override
    public void start() {
        robot.init();
    }

    @Override
    public void loop() {
        // Read bulk snapshot
        for (LynxModule hub : hubs) {
            hub.clearBulkCache();
        }

        // Run robot
        robot.update(telemetry);

        telemetry.addLine(" Hi, this is a piece of telemetry. ");
    }

    @Override
    public void stop() {
        telemetry.clearAll();
        telemetry.addLine(" Why you stop me :( ");
        telemetry.update();
    }
}
