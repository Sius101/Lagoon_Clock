package nl.lagoon;

final class Routes {
    // Seconds within the target minute, then x and y relative to the wood.
    private static final double[] CHASE_A={
        -9,90,-147, -2,158,-88, 6,148,34, 12,161,128,
        17,85,180, 22,-63,150, 28,-141,67, 33,-164,-68, 37,-95,-142
    };
    private static final double[] CHASE_B={
        -5,102,-221, 1,201,-139, 9,264,39, 15,222,155,
        20,107,247, 25,-67,278, 31,-236,118, 37,-223,-93, 42,-123,-205
    };
    private static final double[] CURIOUS={
        -2,88,-312, 5,224,-240, 11,318,-91, 18,315,104,
        25,184,309, 32,-105,330, 39,-319,134, 45,-236,-180, 48,-110,-286
    };
    private static final double[] GLIDE={
        5,73,-393, 12,168,-325, 20,203,-232, 27,108,-187,
        35,-59,-216, 42,-136,-281, 48,-156,-341, 52,-106,-394
    };
    private static final double[] INSPECT={
        -9,87,-143, -1,160,-98, 7,144,6, 15,158,136,
        21,96,206, 27,-45,180, 33,-149,35, 37,-120,-106
    };
    private static final double[] VISITOR={
        -2,83,-314, 5,202,-259, 10,271,-121, 14,240,-53,
        18,167,-65, 21,132,-121, 24,100,-129, 30,2,-146, 35,-146,-137,
        41,-241,-198, 46,-180,-245, 49,-84,-304
    };
    private static final double[] NESSIE={
        5,75,-392, 11,150,-336, 16,176,-268, 22,148,-214,
        28,79,-197, 34,-54,-226, 41,-139,-283, 48,-158,-339, 52,-103,-394
    };
    private static final double[][] A={CHASE_A,CHASE_B,CURIOUS,GLIDE};
    private static final double[] LATERAL={
        -9,86,-135, -3,159,-75, 4,193,10, 10,149,76,
        15,113,26, 21,143,-64, 26,105,-139, 31,-10,-164,
        35,-102,-141, 38,-91,-123
    };
    private static final double[] SHORT={
        -2,83,-305, 5,208,-223, 11,299,-154, 17,308,-36,
        22,257,64, 28,146,101, 34,118,-66, 39,38,-225,
        42,-97,-284, 44,-150,-319, 46,-140,-329, 48,-90,-327
    };
    private static final double[] RETURN={
        -5,97,-204, 2,193,-119, 8,229,-25, 13,257,61,
        18,246,112, 23,209,59, 29,111,-115, 35,-19,-185, 40,-135,-178, 43,-110,-211
    };
    private static final double[] SLIDE={
        -9,84,-135, -2,156,-76, 5,163,17, 12,149,115,
        18,74,161, 24,-64,169, 30,-160,53, 35,-151,-87, 38,-75,-135
    };
    private static final double[] FORM={
        -2,78,-310, 5,219,-238, 12,296,-94, 18,288,74,
        23,209,211, 30,-43,321, 37,-280,186, 44,-245,-132, 48,-117,-282
    };
    private static final double[] SYNC={
        -5,93,-219, 1,172,-145, 8,218,-7, 12,218,116,
        18,145,204, 24,15,254, 31,-215,146, 37,-224,-91, 41,-136,-193, 44,-69,-211
    };
    private static final double[] HIDE={
        -2,76,-309, 5,170,-235, 10,146,-190, 15,51,-180,
        20,-112,-162, 25,-206,-65, 29,-222,22, 32,-245,53, 36,-303,14,
        40,-268,-107, 46,-166,-253, 49,-95,-308
    };
    private static final double[] UNDER={
        -2,87,-309, 5,202,-239, 11,206,-168, 16,142,-153,
        21,14,-210, 26,-124,-197, 33,-259,-106, 39,-270,-143,
        45,-189,-256, 49,-85,-318
    };
    private static final double[][] C={INSPECT,CHASE_B,VISITOR,NESSIE};
    private static final double[][] B={SLIDE,SYNC,SHORT,GLIDE};
    private static final double[][] F={LATERAL,CHASE_B,SHORT,NESSIE};
    private static final double[][] D={SLIDE,RETURN,HIDE,GLIDE};
    private static final double[][] E={LATERAL,CHASE_B,UNDER,GLIDE};
    private static final double[][] G={SLIDE,SYNC,FORM,GLIDE};
    private static final double[][] SECOND={CHASE_A,CHASE_B,CURIOUS,GLIDE};
    private static final double[][][] PROGRAM={A,C,B,F,D,E,C,SECOND,D,G,E,B};
    static double[] get(int scene,int i){
        return PROGRAM[scene][i];
    }
}
