package com.example.meepmeeptesting.DINOHACKERCONFIG;

import com.acmerobotics.roadrunner.Pose2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;


public class MeepMeepTesting2 {
    public static <val> void main(String[] args) throws IOException {
        MeepMeep meepMeep = new MeepMeep(600);
        BufferedImage customField = null;
        File file = new File("MeepMeepTesting/FIELD-2026-BIOBUZZ-DINOHACKER.png");
        customField = ImageIO.read(file);


        if (customField != null) {
            meepMeep.setBackground(customField);

        File directorio = new File("MeepMeepTesting");

        try {
            customField = ImageIO.read(file);
        } catch (IOException e) {
            e.printStackTrace();
        }

        RoadRunnerBotEntity myBot = new DefaultBotBuilder(meepMeep)
                .setColorScheme(new ColorSchemeOrangeLight())
                .setDimensions(17.0,17.0)
                // Set bot constraints: maxVel, maxAccel, maxAngVel, maxAngAccel, track width
                .setConstraints(60, 60, Math.toRadians(180), Math.toRadians(180), 15)
                .build();

        myBot.runAction(myBot.getDrive().actionBuilder
                //BLUE ALLIANCE INIT POS
                        //near flower to intake in garden
                        //(new Pose2d(-34, 56, (Math.toRadians(180))))
                        //near flower to shootblue1fromflower
                        (new Pose2d(62, 60, (Math.toRadians(90))))
                        //GARDEN

                //Just park

                        .setTangent(Math.toRadians(0))
                        .lineToX(38)
                        .waitSeconds(1)




                //ShootBlue1fromFlower
                //.splineToConstantHeading(new Vector2d(-60,12),Math.toRadians(180))
                //.waitSeconds(5)
                //.lineToX(-35)
                //.waitSeconds(0.1)
                //.lineToY(60)
                //.splineToConstantHeading(new Vector2d(-50, 60), Math.toRadians(180))
                //.lineToX(-62)



                //Test 1
                //.lineToX(-60)
                //        .waitSeconds(3)
                //        .lineToX(-50)
                //        .splineTo(new Vector2d(50,30), Math.toRadians(0))
                //        .splineToConstantHeading(new Vector2d(60,10), Math.toRadians(0))
                //        .waitSeconds(5)


                //Library of movements
                //lineToX(0)
                //lineToY(0)
                //lineTo(new Vector2d(0,0))
                //strafeTo(new Vector2d(0,0))
                //splineTo(newVector2d(0,0),Math.toRadians(0))
                //splineToConstantHeading(newVector2d(0,0),Math.toRadians(0))
                //splineToLinear(newVector2d(0,0),Math.toRadians(0))
                //.waitSeconds(5)
                //shoot.spinUp(3600)
                .build());



        meepMeep
                //.setBackground(MeepMeep.Background.FIELD_DECODE_OFFICIAL)
                .setDarkMode(false)
                .setBackgroundAlpha(0.95f)
                .addEntity(myBot)
                .addEntity(new RobotImageEntity(meepMeep, myBot, "src/main/resources/robot.png", 18.0, 18.0));
                meepMeep.start();


    }
}}