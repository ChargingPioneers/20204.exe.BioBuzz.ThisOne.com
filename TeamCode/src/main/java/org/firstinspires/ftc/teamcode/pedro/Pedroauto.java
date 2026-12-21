package org.firstinspires.ftc.teamcode.pedro;

import static com.pedropathing.api.Paths.*;
import static com.pedropathing.ivy.commands.Commands.*;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

@Autonomous
public class Pedroauto {

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(30.71, 27.0616, 90);
    private final Pose point1 = poseFactory.of(73.5507, 15.6014, 165.0236);
    private final Pose point2 = poseFactory.of(124.341, 34.8502, -159.244);
    private final Pose point3 = poseFactory.of(103.1737, 57.3199, -46.7097);
    private final Pose point4 = poseFactory.of(119.6442, 85.5437, -120.2664);

    public Path path1() {
        return Paths.line(start, point1).reverseTangent();
    }

    public Path path2() {
        return Paths.line(point1, point2).reverseTangent();
    }

    public Path path3() {
        return Paths.line(point2, point3).reverseTangent();
    }

    public Path path4() {
        return Paths.line(point3, point4).reverseTangent();
    }
}
