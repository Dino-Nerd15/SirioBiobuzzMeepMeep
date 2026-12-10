package com.example.meepmeeptesting.DINOHACKERCONFIG;

import com.noahbres.meepmeep.core.colorscheme.ColorManager;
import com.noahbres.meepmeep.core.colorscheme.ColorScheme;
import java.awt.Color;
import java.io.File;

public class ColorSchemeOrangeLight extends ColorScheme {
    @Override
    public boolean isDark() {
        return false;
    }

    @Override
    public Color getBOT_BODY_COLOR() {
        return new Color(250, 120, 0);
    }

    public File getBOT_LOGO(){
        return new File("StudioProjects/BIOBUZZ/MeepMeepBiobuzz/Biobuzz bot up.png");
    }
    @Override
    public Color getBOT_WHEEL_COLOR() {
        return new Color(204, 85, 0);
    }

    @Override
    public Color getBOT_DIRECTION_COLOR() {
        return new Color(204, 85, 0);
    }

    @Override
    public Color getAXIS_X_COLOR() {
        return ColorManager.COLOR_PALETTE.getGRAY_900();
    }

    @Override
    public Color getAXIS_Y_COLOR() {
        return ColorManager.COLOR_PALETTE.getGRAY_900();
    }

    @Override
    public Color getTRAJECTORY_PATH_COLOR() {
        return ColorManager.COLOR_PALETTE.getORANGE_500();
    }

    @Override
    public Color getTRAJECTORY_TURN_COLOR() {
        return ColorManager.COLOR_PALETTE.getPURPLE_600();
    }

    @Override
    public Color getTRAJECTORY_MARKER_COLOR() {
        return ColorManager.COLOR_PALETTE.getGREEN_600();
    }

    @Override
    public double getAXIS_NORMAL_OPACITY() {
        return 0.2;
    }

    @Override
    public double getAXIS_HOVER_OPACITY() {
        return 0.8;
    }

    @Override
    public Color getTRAJECTORY_SLIDER_BG() {
        return ColorManager.COLOR_PALETTE.getGRAY_200();
    }

    @Override
    public Color getTRAJECTORY_SLIDER_FG() {
        return new Color(255, 115, 0);
    }

    @Override
    public Color getTRAJECTORY_TEXT_COLOR() {
        return ColorManager.COLOR_PALETTE.getGRAY_900();
    }

    @Override
    public Color getUI_MAIN_BG() {
        return ColorManager.COLOR_PALETTE.getGRAY_200();
    }
}