package org.firstinspires.ftc.teamcode.drive;

import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;


//IMU, Sensores, DcMotorEx, setVel
//Biobuzz


@TeleOp(name="Albertorta")
public class Albertorta extends OpMode {


    boolean Encoder;

    //Definir Chassis
    DcMotorEx RF;//Control Puerto 2
    DcMotorEx RB;//Control Puerto 3
    DcMotorEx LF;//Expansion Puerto 1
    DcMotorEx LB;//Expansion Puerto 0


    //Definir mecanismos
    DcMotorEx shooterPollen;
    DcMotorEx shooterNectar;
    DcMotorEx intake;
    Servo Flower;

    boolean Ramppos = false;
    boolean flowerAbierta = false;


    public static double RPM_POLLEN = 4150;
    public static double RPM_NECTAR = 4600;

    final double TICKS_POR_REV = 28;
    final double RPM_MAX_MOTOR = 6000;

    // PIDF Shooter POLLEN
    public static double kP_POLLEN = 10.0;
    public static double kI_POLLEN = 0.0;
    public static double kD_POLLEN = 0.1;
    public static double kF_POLLEN = 11.70; // Base: 32767.0 / (6000 * 28 / 60)

    // PIDF Shooter NECTAR
    public static double kP_NECTAR = 10.0;
    public static double kI_NECTAR = 0.0;
    public static double kD_NECTAR = 0.1;
    public static double kF_NECTAR = 11.70; // Base: 32767.0 / (6000 * 28 / 60)


    ElapsedTime shootReset=new ElapsedTime();
    ElapsedTime Flowertime=new ElapsedTime();

    //Definir Variables


    //Time
    private ElapsedTime runTime = new ElapsedTime();


    //Variables Chassis
    double drive,
            strafe,
            turn;
    double Breaker = 0.75;


    //Definir IMU y parámetros
    private IMU imu; //Inertial Measurement Unit o Unidad de Medición Inercial
    private IMU.Parameters MyParameters;


    double InitYaw,//Dirección inicial
            Angle,//Ángulo inicial InitYaw
            AjustedYaw,//Ángulo de diferencia entre actual a InitYaw
            ZerodYaw;//Dirección original

    //ticks por Revolución
    private double ticksPerRevfromRF;
    private double ticksPerRevfromRB;
    private double ticksPerRevfromLF;
    private double ticksPerRevfromLB;

    double rpmATicks(double rpm) {
        return rpm * TICKS_POR_REV / 60.0;
    }
    void PIDF(DcMotorEx motor, double p, double i, double d, double f){
        motor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        motor.setVelocityPIDFCoefficients(p, i, d, f);
    }



    boolean IntakeblockbyShooter=true;//Bloqueo del intake al preshootear






    @Override
    public void init() {


        //Mapear Chassis
        RF = hardwareMap.get(DcMotorEx.class, "RF");
        RB = hardwareMap.get(DcMotorEx.class, "RB");
        LF = hardwareMap.get(DcMotorEx.class, "LF");
        LB = hardwareMap.get(DcMotorEx.class, "LB");




        //Mapear mecanismos
        shooterPollen=hardwareMap.get(DcMotorEx.class,"shooterPollen");
        shooterNectar=hardwareMap.get(DcMotorEx.class,"shooterNectar");
        intake=hardwareMap.get(DcMotorEx.class,"intake");
        Flower=hardwareMap.get(Servo.class,"Flower");


        //Invertir izq
        //LF.setDirection(DcMotor.Direction.REVERSE);
        LB.setDirection(DcMotor.Direction.REVERSE);


        shooterPollen.setDirection(DcMotorSimple.Direction.REVERSE);
        shooterPollen.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooterNectar.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);


        //Brake
        //Brake Freno
        RF.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        RB.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        LF.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        LB.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        intake.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);





        //IMU mapear y direccionar
        imu = hardwareMap.get(IMU.class, "imu");//mapear
        MyParameters = new IMU.Parameters(new RevHubOrientationOnRobot(//direccionar
                RevHubOrientationOnRobot.LogoFacingDirection.UP,
                RevHubOrientationOnRobot.UsbFacingDirection.FORWARD)
        );
        imu.initialize(MyParameters);//Configura la orientación del Hub
        imu.resetYaw();


        InitYaw = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);

        PIDF(shooterPollen, kP_POLLEN, kI_POLLEN, kD_POLLEN, kF_POLLEN);
        PIDF(shooterNectar, kP_NECTAR, kI_NECTAR, kD_NECTAR, kF_NECTAR);



        //Motor TPR
        //  ticksPerRevfromRF= RF.getMotorType().getTicksPerRev();
        // ticksPerRevfromRB= RB.getMotorType().getTicksPerRev();


        //   ticksPerRevfromLF= LF.getMotorType().getTicksPerRev();
        //  ticksPerRevfromLB= LB.getMotorType().getTicksPerRev();

        shootReset.reset();

        Flower.setPosition(0);
        Flowertime.reset();




    }




//--------------------------------------------------------------------------------------------------
    @Override
    public void loop(){
        //Chassis
        if ((gamepad1.backWasPressed()) && (Encoder=true)) {


            LF.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            LB.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            RF.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            RB.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
            Encoder=false;

        } else if ((gamepad1.backWasPressed()) && (Encoder=false)) {
            LF.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            LB.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            RF.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            RB.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
            Encoder=true;

            LF.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            LB.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            RF.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
            RB.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        }


        if (gamepad1.aWasPressed()){
            imu.resetYaw();
            InitYaw = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
        }

        //variables a gamepad,
        drive = gamepad1.left_stick_y;
        strafe = -gamepad1.left_stick_x;
        turn = gamepad1.right_stick_x;


        Angle = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.DEGREES);
        ZerodYaw = Angle;


        double Theta;
        double Real_Theta;
        double Power;


        Theta = Math.atan2(drive, strafe)*180/Math.PI;
        Real_Theta = Theta - Angle;
        Power = Math.hypot(drive, strafe);


        double Sin,
                Cos,
                MaxCosSin;


        Sin = Math.sin((Real_Theta*Math.PI/180)-(Math.PI/4));
        Cos = Math.cos((Real_Theta*Math.PI/180)-(Math.PI/4));
        MaxCosSin = Math.max(Math.abs(Sin), Math.abs(Cos));


        double RFpwr = Range.clip((Power * Sin/MaxCosSin - turn), -1,1);
        double RBpwr = Range.clip((Power * Cos/MaxCosSin - turn), -1,1);
        double LFpwr = Range.clip(-(Power * Sin/MaxCosSin + turn), -1,1);
        double LBpwr = Range.clip((Power * Cos/MaxCosSin + turn), -1,1);


        if (gamepad1.right_bumper) {
            RF.setPower(RFpwr);
            RB.setPower(RBpwr);
            LF.setPower(LFpwr);
            LB.setPower(LBpwr);
        }
        else {
            RF.setPower((RFpwr) * Breaker);
            RB.setPower((RBpwr) * Breaker);
            LF.setPower((LFpwr) * Breaker);
            LB.setPower((LBpwr) * Breaker);
        }







//-------------------------------------------------------------------------------------------------
        //Mecanismos
        //RPMShooters
        double velPollen = rpmATicks(RPM_POLLEN);
        double velNectar = rpmATicks(RPM_NECTAR);



        // Pollen
        if (gamepad2.bWasPressed()) {
            shootReset.reset();
        }
        if (gamepad2.b) {
            shooterPollen.setVelocity(velPollen);
        } else if (gamepad2.a) {
            shooterPollen.setPower(-0.3);
        } else {
            shooterPollen.setPower(0);
        }


        //Nectar
        if (gamepad2.yWasPressed()) {
            shootReset.reset();
        }
        if (gamepad2.y) {
            shooterNectar.setVelocity(velNectar);
        } else if (gamepad2.x) {
            shooterNectar.setPower(-0.5);
        } else {
            shooterNectar.setPower(0);
        }





        boolean disparando = gamepad2.b || gamepad2.y;


        //Intake

        //Activate/desactivate Intake blocker for PreShoot
        if(gamepad2.right_trigger_pressed&&gamepad2.left_trigger_pressed){
            if (IntakeblockbyShooter==true){
           IntakeblockbyShooter=false;
        } else if (IntakeblockbyShooter==false) {
            IntakeblockbyShooter=true;
        }}


        if (gamepad2.dpad_down) {//Reversa

            intake.setPower(-1);
            shootReset.reset();

        } else if (gamepad2.dpad_up&&IntakeblockbyShooter==false) {//Intake normal y libre
            intake.setVelocity(312 * 26);
            shootReset.reset();

        }else if (gamepad2.dpad_up&&IntakeblockbyShooter==true){//Intake con block activado
            if (shootReset.seconds() >= 2.85){//Preshoot cumplido, Intake enabled
                intake.setVelocity(312*26);
            } else {//Preshoot NO cumplido, Intake disabled
                intake.setVelocity(0);
            }


        } else if (disparando && shootReset.seconds() >= 2.85) {//AutoIntake when preshoot
            intake.setVelocity(312 * 26);

        } else {//else blocked
            intake.setPower(0);
        }









        if (gamepad2.leftBumperWasPressed()) {
            Ramppos = false; // Cancela la secuencia del right_bumper si estaba activa
            flowerAbierta = !flowerAbierta; // Invierte el estado actual (true <-> false)

            if (flowerAbierta) {
                Flower.setPosition(0.3); // Sale

            } else {
                Flower.setPosition(0.0); // Regresa

            }
        }

// --- CONTROL DE RIGHT BUMPER (SECUENCIA TEMPORIZADA) ---
        if (gamepad2.rightBumperWasPressed()) {
            Flowertime.reset();
            Ramppos = true;
            flowerAbierta = false; // Sincroniza el estado para el próximo clic en left_bumper
        }

        if (Ramppos) {
            Flower.setPosition(0.0);

            if (Flowertime.seconds() >= 0.5) {
                //Ramp.setPosition(0.3);
            }

            if (Flowertime.seconds() >= 1.0) {
                Ramppos = false;
            }
        }

       if (gamepad2.left_bumper){
           Flower.setPosition(1);
                if (Flowertime.seconds()>=1) {
                Flowertime.reset();
                }
            }

            else {
           Flower.setPosition(0.3);}

        //if (gamepad2.right_bumper){
         //   Flower.setPosition(0);
         //   Flowertime.reset();
          //  if (Flowertime.seconds()>=0.5){
          //      Ramp.setPosition(0);
          //      if (Flowertime.seconds()>=1) {
           //         Flowertime.reset();
           //     }
            //}

           // else {
            //    Flower.setPosition(1);
           // }
      //  }



        //  telemetry.addData("RF Revs: ", getMotorRevsfromRF());
        //  telemetry.addData("RB Revs: ", getMotorRevsfromRB());
        //  telemetry.addData("LF Revs: ", getMotorRevsfromLF());
        // telemetry.addData("LB Revs: ", getMotorRevsfromLB());


        //telemetry.addData("RF Revs/Minute:",this::getRevsfromRF);
        // telemetry.addData("RB Revs/Minute:",this::getRevsfromRB);
        // telemetry.addData("LF Revs/Minute:",this::getRevsfromLF);
        //telemetry.addData("LB Revs/Minute:",this::getRevsfromLB);
        //telemetry.addData("Adjusted Yaw", AjustedYaw);
        telemetry.addData("yaw (deg)", Angle);
        telemetry.addData("InitYaw", InitYaw);
        telemetry.addData("Pollen RPM", shooterPollen.getVelocity() * 60.0 / TICKS_POR_REV);
        telemetry.addData("Nectar RPM", shooterNectar.getVelocity() * 60.0 / TICKS_POR_REV);
        telemetry.addData("Pollen Vel / Obj (ticks/s)", "%.0f / %.0f", shooterPollen.getVelocity(), velPollen);
        telemetry.addData("Nectar Vel / Obj (ticks/s)", "%.0f / %.0f", shooterNectar.getVelocity(), velNectar);
        //telemetry.addData("RF", RFpwr);
        //telemetry.addData("RB", RBpwr);
        //telemetry.addData("LF", LFpwr);
        //telemetry.addData("LB", LBpwr);
        telemetry.addData("Encoder", Encoder);
        //telemetry.addData("Servo", Flower.getPosition());
        //telemetry.addData("ServoP", Flowertime.seconds());
        //telemetry.addData("Ramp", Ramppos);
        telemetry.addData("Intake bloqueado por preShooter", IntakeblockbyShooter);
        telemetry.update();




    }
}