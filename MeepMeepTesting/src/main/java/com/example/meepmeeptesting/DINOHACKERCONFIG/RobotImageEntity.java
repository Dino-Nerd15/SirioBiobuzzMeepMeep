package com.example.meepmeeptesting.DINOHACKERCONFIG;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;
import com.noahbres.meepmeep.MeepMeep;
import com.noahbres.meepmeep.core.entity.Entity;
import com.noahbres.meepmeep.core.util.FieldUtil;
import com.noahbres.meepmeep.roadrunner.entity.RoadRunnerBotEntity;

import org.jetbrains.annotations.NotNull;

import javax.imageio.ImageIO;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class RobotImageEntity implements Entity {
    private final MeepMeep meepMeep;
    private final RoadRunnerBotEntity bot;
    private BufferedImage robotImage;
    private final double widthInches;
    private final double heightInches;

    public RobotImageEntity(MeepMeep meepMeep, RoadRunnerBotEntity bot, String imagePath, double widthInches, double heightInches) {
        this.meepMeep = meepMeep;
        this.bot = bot;
        this.widthInches = widthInches;
        this.heightInches = heightInches;
        try {






            //---------------------------------------------------------------------------------------------------------
            //Agrega // para comentar el diseño que no quieres usar y elimínalos del diseño que quieres usar

            //Robot real
            this.robotImage = ImageIO.read(new File("MeepMeepTesting/Robotimage.png"));

            //Robot con logo
            //this.robotImage = ImageIO.read(new File("MeepMeepTesting/SIRIOLOGO.png"));

            //Robot naranja
            //this.robotImage = ImageIO.read(new File("MeepMeepTesting/null"));


            //---------------------------------------------------------------------------------------------------------








        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(long deltaTime) {}

    @Override
    public void render(Graphics2D gfx, int canvasWidth, int canvasHeight) {
        if (robotImage == null) return;

        Pose2d pose = bot.getPose();
        Vector2d screenCoords = FieldUtil.fieldCoordsToScreenCoords(pose.position);
        double pxW = FieldUtil.scaleInchesToPixel(widthInches, canvasWidth, canvasHeight);
        double pxH = FieldUtil.scaleInchesToPixel(heightInches, canvasWidth, canvasHeight);

        AffineTransform oldTransform = gfx.getTransform();
        gfx.translate(screenCoords.x, screenCoords.y);
        gfx.rotate(-pose.heading.toDouble());
        gfx.drawImage(robotImage, (int) (-pxW / 2), (int) (-pxH / 2), (int) pxW, (int) pxH, null);
        gfx.setTransform(oldTransform);

    }

    @Override
    public int getZIndex() {
        return bot.getZIndex() + 1;
    }

    @Override
    public void setCanvasDimensions(double canvasWidth, double canvasHeight) {}

    @NotNull
    @Override
    public MeepMeep getMeepMeep() {
        return null;
    }

    @NotNull
    @Override
    public String getTag() {
        return "";
    }

    @Override
    public void setZIndex(int i) {

    }
}