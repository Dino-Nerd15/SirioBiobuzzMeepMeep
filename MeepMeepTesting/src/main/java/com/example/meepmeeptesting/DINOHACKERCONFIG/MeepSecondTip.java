package com.example.meepmeeptesting.DINOHACKERCONFIG;

import com.acmerobotics.roadrunner.Pose2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.roadrunner.DefaultBotBuilder;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;


public class MeepSecondTip {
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
                        (new Pose2d(62, 10, (Math.toRadians(180))))
                        //GARDEN

                //SecondTip
                //Alinear
                //.lineToX(60)
                //esperar
                .waitSeconds(10)
                //Disparar pollen
                //.stopAndAdd(new ShootP())
                .waitSeconds(3)
                //.stopAndAdd(new Intake())
                .waitSeconds(2)
                //.stopAndAdd(new StopShootP())
                //.stopAndAdd(new StopIntake())
                //Parquear
                .setTangent(Math.toRadians(0))
                .lineToX(40)
                .setTangent(Math.toRadians(90))
                .lineToY(55)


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