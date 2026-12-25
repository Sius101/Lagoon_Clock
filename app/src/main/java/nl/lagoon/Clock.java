package nl.lagoon;

import static java.lang.Math.*;

final class Clock {
    static final double STEP=PI/30;
    static final double[] RADII={140,230,320,410};
    static final double[] WIDTH={12,13,16,15};
    private static final double[] SKEW={-6,5,-4,2};
    private static final double FREE=56.5;

    static double smooth(double x){
        x=max(0,min(1,x));
        return x*x*(3-2*x);
    }

    static double hour(double seconds){
        return seconds*PI/21600;
    }

    static double start(int i){
        return 41+5*i;
    }

    static double progress(int i,double seconds){
        return smooth((seconds-start(i))/3.5);
    }

    static double wood(int i,double seconds){
        double minute=floor(seconds/60);
        return (minute+progress(i,seconds-60*minute))*STEP;
    }

    static double yaw(int i,double seconds){
        double p=progress(i,seconds-60*floor(seconds/60));
        return toRadians(SKEW[i]+4*sin(p*PI)+.9*sin(seconds*1.6+i));
    }

    static final class Pose {
        double x,y,heading,depth,contact,curvature;
        private double angle;

        private double arc(double t){
            if(t<2)return t*t/4;
            if(t>FREE-2)return FREE-2-pow(FREE-t,2)/4;
            return t-1;
        }

        private void position(int i,double seconds){
            double cycle=floor((seconds-start(i))/60);
            double t=seconds-start(i)-cycle*60;
            double elapsed=max(0,t-3.5);
            double phase=arc(elapsed)*2*PI/(FREE-2);
            double swim=smooth(elapsed/10)*smooth((FREE-elapsed)/10);
            double direction=(cycle+smooth(t/3.5))*STEP;
            double r=RADII[i];
            double side=WIDTH[i];
            double skew=yaw(i,seconds);
            double lane=r;
            double turn=phase;
            boolean first=((int)cycle&1)==0;
            if(i==3){
                lane=365+32*cos(phase)+15*sin(phase*2);
                turn+=.32*sin(phase)+(first?.06:-.06)*sin(phase*2);
                depth=swim*(.48+.32*cos(phase*2));
            }else{
                double wave=sin(phase*2+i+(first?0:1.6));
                lane=184+64*i+21*wave;
                turn+=(first?1:-1)*.10*sin(phase+i)*sin(phase);
                if(i==0 && !first)turn+=.35*sin(phase);
                if(i==2 && first)turn-=.30*sin(phase);
                double minute=elapsed+start(i)+3.5-60;
                int partner=first?0:1;
                // The pair joins one shared bend, then fans out to separate lanes.
                double together=smooth((minute+5)/17)*smooth((40-minute)/22);
                if(i==partner || i==partner+1){
                    double shared=(minute+16+4*partner)*2*PI/(FREE-2);
                    turn+=(shared-turn)*together;
                    lane+=(207+59*partner+67*(i-partner)+17*sin(shared*2)-lane)*together;
                }
                depth=swim*(.48+.33*sin(phase*2+i+1.5));
                if(i==2 && first)depth=swim*(.59+.24*cos(phase));
            }
            // Dive beneath the released timber before surfacing on the other side.
            double dive=smooth(elapsed/2.5)*smooth((8-elapsed)/4);
            depth+=dive*(.95-depth);
            angle=direction+turn;
            r+=(lane-r)*swim;
            double offset=side*cos(skew)*(1-swim)+swim*22;
            r+=side*sin(skew)*(1-swim);
            x=r*sin(angle)-offset*cos(angle);
            y=-r*cos(angle)-offset*sin(angle);
            contact=1-smooth(elapsed/2)*smooth((FREE-elapsed)/2);
        }

        void at(int i,double seconds){
            position(i,seconds-.04);
            double beforeX=x,beforeY=y;
            position(i,seconds+.04);
            double afterX=x,afterY=y;
            position(i,seconds);
            double tangent=atan2(afterY-beforeY,afterX-beforeX);
            double delta=atan2(sin(tangent-angle),cos(tangent-angle));
            heading=angle+delta*(1-contact);
            curvature=sin(heading-angle);
        }
    }
}
