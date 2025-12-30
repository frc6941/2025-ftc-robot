package org.firstinspires;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotorEx;

@TeleOp(name = "TeleOpControlLinearOpMode", group = "Test")
public class TeleOpControlLinearOpMode extends LinearOpMode {

    private DcMotorEx motor1; // 右前
    private DcMotorEx motor2; // 左前
    private DcMotorEx motor3; // 左后
    private DcMotorEx motor4; // 右后

    @Override
    public void runOpMode() {

        motor1 = hardwareMap.get(DcMotorEx.class, "motor1");
        motor2 = hardwareMap.get(DcMotorEx.class, "motor2");
        motor3 = hardwareMap.get(DcMotorEx.class, "motor3");
        motor4 = hardwareMap.get(DcMotorEx.class, "motor4");

        // 电机方向设置（可根据实际安装调整）
        motor1.setDirection(DcMotorEx.Direction.FORWARD);
        motor2.setDirection(DcMotorEx.Direction.REVERSE);
        motor3.setDirection(DcMotorEx.Direction.REVERSE);
        motor4.setDirection(DcMotorEx.Direction.FORWARD);

        motor1.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        motor2.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        motor3.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        motor4.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);

        telemetry.addLine("Ready to start");
        telemetry.update();
        waitForStart();

        while (opModeIsActive()) {
            double y = -gamepad1.left_stick_y;   // 前后（推前为正）
            double x = gamepad1.right_stick_x;   // 平移（右为正）
            double turn = gamepad1.left_stick_x; // 转向（右为正）

            // 计算四轮功率
            double power1 = y - x + turn; // 右前
            double power2 = y + x - turn; // 左前
            double power3 = -y + x + turn; // 左后
            double power4 = -y - x - turn; // 右后

            // 归一化功率，防止超出 [-1, 1]
            double max = Math.max(1.0, Math.max(Math.abs(power1),
                    Math.max(Math.abs(power2), Math.max(Math.abs(power3), Math.abs(power4)))));
            power1 /= max;
            power2 /= max;
            power3 /= max;
            power4 /= max;

            // 设置电机功率
            motor1.setPower(power1);
            motor2.setPower(power2);
            motor3.setPower(power3);
            motor4.setPower(power4);

            telemetry.addData("Motor1 (右前)", "%.2f", power1);
            telemetry.addData("Motor2 (左前)", "%.2f", power2);
            telemetry.addData("Motor3 (左后)", "%.2f", power3);
            telemetry.addData("Motor4 (右后)", "%.2f", power4);
            telemetry.update();
        }

        // 停止所有电机
        motor1.setPower(0);
        motor2.setPower(0);
        motor3.setPower(0);
        motor4.setPower(0);
    }
}
