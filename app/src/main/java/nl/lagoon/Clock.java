package nl.lagoon;

import static java.lang.Math.*;

final class Clock {
    static final double STEP = PI / 30;
    static final double[] RADII = {140,230,320,410};
    static final double[] LANES = {185,260,307,390};

    static double smooth(double x) {
        x = max(0,min(1,x));
        return x*x*(3-2*x);
    }

    static double hour(double seconds) {
        return seconds * PI / 21600;
    }

    static double start(int i) {
        return 41 + 5*i;
    }

    static double progress(int i,double seconds) {
        return smooth((seconds-start(i))/3.5);
    }

    static double buoy(int i,double seconds) {
        double minute = floor(seconds/60);
        return (minute+progress(i,seconds-60*minute))*STEP;
    }

    static final class Pose {
        double x,y,heading,depth,contact;

        private double angle(double elapsed) {
            double e = 2;
            if(elapsed<e)return elapsed*elapsed/(2*e);
            if(elapsed>56.5-e)return 54.5-pow(56.5-elapsed,2)/(2*e);
            return elapsed-e/2;
        }

        private void position(int i,double seconds) {
            double cycle = floor((seconds-start(i))/60);
            double t = seconds-start(i)-cycle*60;
            double radius = RADII[i];
            double motion = smooth(t/3.5);
            double elapsed = max(0,t-3.5);
            double phase = angle(elapsed)*2*PI/54.5;
            double variation = sin(cycle*PI/3+i);
            double wave = sin(phase);
            double arc = phase + .22*wave*variation;
            double turn = (cycle+motion)*STEP + arc;
            double lane = LANES[i] + (i==3?12:26)*sin(2*phase+i+variation);
            double swim = smooth(elapsed/12)*smooth((56.5-elapsed)/12);
            radius += (lane-radius)*swim;
            double offset = 21 + swim*14;
            x = radius*sin(turn)-offset*cos(turn);
            y = -radius*cos(turn)-offset*sin(turn);
            heading = turn;
            depth = swim*(.45+.35*sin(phase*2+i));
            contact = 1-smooth(elapsed/1.5)*smooth((60-t)/1.5);
        }

        void at(int i,double seconds) {
            position(i,seconds-.01);
            double beforeX=x,beforeY=y;
            position(i,seconds+.01);
            double dx=x-beforeX,dy=y-beforeY;
            position(i,seconds);
            double tangent=atan2(dy,dx);
            double delta=atan2(sin(tangent-heading),cos(tangent-heading));
            heading+=delta*(1-contact);
        }
    }
}
