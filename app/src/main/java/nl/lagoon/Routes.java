package nl.lagoon;

final class Routes {
    // Seconds within the target minute and snout coordinates in its wood frame.
    private static final int[] I={0,1,2,3}, S={1,0,2,3}, T={0,2,1,3};
    private static final int[][] OWNERS={I,S,S,I,I,T,T,I,I,S,S,I};
    static int owner(int minute,int slot){
        return OWNERS[Math.floorMod(minute,12)][slot];
    }
    static int slot(int minute,int animal){
        int[] row=OWNERS[Math.floorMod(minute,12)];
        for(int j=0;j<4;j++)if(row[j]==animal)return j;
        throw new IllegalArgumentException();
    }

    private static final double[] CUT={
        -5,98,-210, 2,193,-145, 8,237,-80, 14,268,-4,
        20,240,64, 25,180,25, 30,125,-80, 35,23,-195, 40,-140,-212, 43,-110,-238
    };
    private static final double[] SHELF={
        -2,87,-309, 5,202,-239, 11,206,-168, 16,142,-153,
        21,14,-210, 26,-124,-197, 33,-259,-106, 39,-270,-143,
        45,-189,-256, 49,-85,-318
    };
    private static final double[] WATCH={
        5,75,-392, 11,151,-331, 16,189,-249, 21,185,-219,
        26,160,-202, 32,58,-190, 39,-105,-232,
        46,-169,-317, 52,-105,-390
    };
    private static final double[] WANDER={
        5,80,-393, 12,194,-313, 19,265,-176, 25,265,-126,
        31,186,-124, 37,80,-167, 43,-110,-187, 49,-179,-328, 53,-120,-384
    };
    private static final double[] VISITOR={
        -2,83,-314, 5,202,-259, 10,271,-121, 14,240,-53,
        18,167,-65, 21,139,-120, 24,96,-153, 30,10,-212, 35,-135,-225,
        41,-247,-218, 46,-180,-280, 49,-84,-304
    };
    private static final double[] HELLO={
        5,75,-392, 11,150,-336, 16,176,-268, 22,142,-201,
        28,119,-212, 34,76,-256, 39,-23,-298, 46,-152,-315, 51,-143,-368, 54,-82,-393
    };
    private static final double[] TURN={
        -5,95,-204, 2,197,-112, 8,249,9, 14,288,85, 19,240,131,
        25,134,95, 31,90,-108, 36,-20,-211, 40,-131,-211, 43,-99,-239
    };
    private static final double[] SWEEP={
        -5,95,-204, 2,193,-146, 8,264,-1, 13,260,134,
        18,133,250, 23,-51,264, 29,-235,143, 35,-249,-66,
        40,-162,-199, 43,-95,-231
    };
    private static final double[] GLIDE={
        -9,79,-123, -3,159,-75, 4,191,-36, 10,177,1,
        16,140,-33, 20,121,-77, 26,103,-138, 31,-19,-171,
        35,-107,-139, 38,-91,-122
    };
    private static final double[] FEINT={
        -9,79,-123, -3,159,-75, 4,202,-39, 9,174,-20,
        15,152,-45, 21,153,-87, 26,99,-143, 31,-19,-171,
        35,-107,-139, 38,-91,-122
    };
    private static final double[] CROSS={
        -5,95,-204, 2,193,-146, 8,264,-1, 13,266,126,
        18,236,191, 23,158,222, 29,42,196, 34,-129,44,
        38,-197,-118, 41,-151,-195, 43,-95,-231
    };
    private static final double[] GRIP={
        -9,79,-123, -3,159,-75, 4,198,-35, 10,166,-9,
        15,150,-53, 21,138,-90, 26,114,-155, 31,104,-177,
        36,79,-166, 39,38,-150
    };
    private static final double[][][] PROGRAM={
        {GRIP,CUT,SHELF,WATCH}, {FEINT,TURN,VISITOR,HELLO}, {GLIDE,SWEEP,SHELF,WANDER}
    };
    static boolean pull(int minute,int slot){
        return slot==0 && Math.floorMod(minute,3)==0 && World.plan(minute).p!=0;
    }
    private static final double[] SOUTH_A={
        -9,125,-115, -2,220,-5, 5,225,140, 12,150,205, 19,5,205,
        26,-145,145, 32,-175,5, 37,-105,-105
    };
    private static final double[] SOUTH_B={
        -4,145,-185, 3,255,-45, 9,260,125, 15,160,285, 22,5,285,
        29,-140,200, 35,-175,35, 41,-95,-150
    };
    private static final double[] DIAGONAL={
        -2,87,-309, 5,202,-239, 11,269,-93, 17,222,92,
        22,155,168, 28,10,206, 33,-165,120, 39,-269,-127,
        45,-189,-256, 49,-85,-318
    };
    private static final double[] SLOW={
        -5,98,-210, 2,193,-145, 8,237,-80, 14,268,-4,
        19,244,51, 24,202,45, 28,158,-12, 35,23,-195, 40,-140,-212, 43,-110,-238
    };
    private static final double[] BAY={
        -9,79,-123, -3,159,-75, 4,193,-36, 10,165,-5,
        16,140,-33, 22,121,-77, 26,103,-138, 31,-19,-171,
        35,-107,-139, 38,-91,-122
    };
    private static final double[] PASSAGE={
        -9,79,-123, -3,159,-75, 4,209,-21, 10,237,85, 15,182,152,
        20,113,139, 25,95,21, 29,108,-117, 33,-45,-175, 37,-109,-141, 39,-76,-125
    };
    static double[] get(int minute,int slot){
        if(World.plan(minute).p==0 && slot<2)return slot==0?SOUTH_A:SOUTH_B;
        World.MinutePlan row=World.plan(minute);
        if(row.p%12==3 && slot==2)return DIAGONAL;
        if(row.p%24==4 && slot==0)return PASSAGE;
        if(row.p%12==9 && slot==2)return DIAGONAL;
        if(row.sight>=0 && slot==3)return row.p==45?WATCH:row.p==80?WANDER:HELLO;
        if(row.p%12==8 && slot==0)return PASSAGE;
        if(row.p%12==6 && slot==1)return SLOW;
        if(row.p%12==8 && slot==1)return CROSS;
        if(row.p%12==11 && slot==0)return BAY;
        if(row.p%12==9 && slot==1)return TURN;
        return PROGRAM[Math.floorMod(minute,PROGRAM.length)][slot];
    }
    private static final double[][][] DIVES={
        {
            {-12,.78, 4,.82, 10,.84, 15,.18, 24,.16, 29,.21, 33,.09, 37,.08, 39,.06, 41,0},
            {-12,.55, 6,.46, 12,.32, 18,.18, 28,.16, 32,.52, 35,.5, 40,.52, 43,.5, 46,0},
            {-6,.55, 6,.58, 13,.36, 16,.13, 21,.45, 26,.51, 32,.22, 38,.24, 44,.2, 48,.13, 51,0},
            {0,.75, 12,.68, 16,.54, 19,.13, 25,.13, 29,.94, 40,.98, 53,.94, 56,0}
        },{
            {-12,.8, 8,.87, 16,.86, 21,.92, 29,.92, 33,.95, 39,.86, 40,.12, 41,0},
            {-12,.46, 12,.43, 16,.35, 23,.16, 32,.16, 33,.1, 35,.54, 39,.52, 43,.47, 46,0},
            {-6,.64, 5,.65, 12,.45, 17,.24, 22,.48, 35,.48, 37,.06, 39,.07, 41,.09, 46,.16, 51,0},
            {0,.62, 12,.6, 18,.5, 22,.16, 26,.06, 31,.06, 35,.97, 53,.98, 56,0}
        },{
            {-12,.79, 10,.86, 16,.84, 20,.28, 23,.21, 28,.23, 31,.47, 37,.44, 38,.46, 39,.09, 40,.07, 41,0},
            {-12,.43, 6,.42, 12,.32, 18,.24, 29,.2, 34,.86, 38,.92, 40,.5, 43,.5, 46,0},
            {-6,.62, 12,.54, 18,.37, 22,.44, 26,.46, 33,.23, 42,.23, 48,.14, 51,0},
            {0,.72, 10,.7, 16,.46, 19,.17, 26,.14, 31,.94, 39,.96, 53,.97, 56,0}
        }
    };
    private static final double[] DEPARTURE={.96,.44,.97,.92};
    static double depth(int minute,int slot,int prev,double t,double elapsed){
        if(World.plan(minute).p%24==4 && slot==0)return .55*World.pulse(t,-15.5,-14.4,1,6)+.76*World.pulse(t,2,6,21,25)+.91*World.pulse(t,21,25,38,41);
        if(World.plan(minute).p%12==9 && slot==2)return .94*World.pulse(t,-5.5,-4.4,5,10)+.67*World.pulse(t,6,11,26,32)+.17*World.pulse(t,27,32,48,51);
        if(World.plan(minute).p%12==8 && slot==0)return .55*World.pulse(t,-15.5,-14.4,1,6)+.69*World.pulse(t,2,6,18,23)+.48*World.pulse(t,20,24,38,41);
        if(World.plan(minute).p%12==3 && slot==2)return .94*World.pulse(t,-5.5,-4.4,5,10)+.67*World.pulse(t,6,11,23,29)+.17*World.pulse(t,24,29,48,51);
        if(World.plan(minute).p==0 && slot<2){
            double f=World.pulse(t,14,17,22,25);
            double d=slot==0?.16:.55-.32*f;
            return d*World.span(t,0,4)*(1-World.span(t,Clock.start(slot)-3,Clock.start(slot)))
                    +.62*World.pulse(t,Clock.start(slot)-56.5,Clock.start(slot)-55.4,-3,3);
        }
        double[] keys=DIVES[Math.floorMod(minute,3)][slot];
        int j=2;
        while(j<keys.length-2 && t>keys[j])j+=2;
        double f=Clock.smooth((t-keys[j-2])/(keys[j]-keys[j-2]));
        double d=keys[j-1]+f*(keys[j+1]-keys[j-1]);
        double fOut=prev==2 && slot==1 ? Clock.smooth((elapsed-7)/2) : Clock.smooth((elapsed-9)/4);
        double initial=prev==0 && slot==0 ? .55 : DEPARTURE[prev];
        return (initial*(1-fOut)+d*fOut)*Clock.smooth(elapsed/(prev==3?1.35:1.1));
    }
}
