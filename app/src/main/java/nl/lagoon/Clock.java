package nl.lagoon;

import static java.lang.Math.*;

final class Clock {
    static final double STEP=PI/30;
    static final double[] RADII={140,230,320,410};
    static final double[] WIDTH={12,13,16,15};
    private static final double[] SKEW={-6,5,-4,2};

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
        double x,y,heading,depth,contact,curvature,speed,look,ripple,rippleAge;
        private double dx,dy;

        private void push(int i,double time){
            double angle=wood(i,time),skew=yaw(i,time);
            double radius=RADII[i],width=WIDTH[i];
            x=radius*sin(angle)-width*cos(angle+skew);
            y=-radius*cos(angle)-width*sin(angle+skew);
            heading=angle;
            depth=curvature=look=ripple=0;
            contact=1;
            speed=radius*STEP*6*progressTime(i,time)*(1-progressTime(i,time))/3.5;
        }

        private double progressTime(int i,double time){
            return (time-60*floor(time/60)-start(i))/3.5;
        }

        // Cubic Hermite segments with time-aware tangents. The two end knots
        // are the actual moving flank, expressed in the next minute's frame.
        private void path(int i,double t,double[] points,double skew){
            int end=points.length;
            int k=0;
            while(k<end && points[k]<t)k+=3;
            double a=k==0?start(i)-56.5:points[k-3];
            double b=k==end?start(i):points[k];
            double h=b-a,u=(t-a)/h;
            double flankX=-WIDTH[i]*cos(skew);
            double flankY=-RADII[i]-WIDTH[i]*sin(skew);
            for(int j=1;j<=2;j++){
                double flank=j==1?flankX:flankY;
                double from=k==0?flank:points[k-3+j];
                double to=k==end?flank:points[k+j];
                double before=k<=3?flank:points[k-6+j];
                double after=k>=end-3?flank:points[k+3+j];
                double left=k<=3?start(i)-56.5:points[k-6];
                double right=k>=end-3?start(i):points[k+3];
                double m=k==0?0:(to-before)/(b-left);
                double n=k==end?0:(after-from)/(right-a);
                double value=from+(to-from)*smooth(u)+h*u*(1-u)*(m*(1-u)-n*u);
                double rate=(to-from)*6*u*(1-u)/h+m*(1-u)*(1-3*u)+n*u*(3*u-2);
                if(j==1){x=value;dx=rate;}else{y=value;dy=rate;}
            }
        }

        private double window(double t,double a,double b,double c,double d){
            return smooth((t-a)/(b-a))*smooth((d-t)/(d-c));
        }

        void at(int i,double seconds){
            double minute=floor((seconds-start(i))/60);
            double t=seconds-60*minute-start(i);
            if(t<=3.5){
                push(i,seconds);
                return;
            }
            minute++;
            t=seconds-minute*60;
            int scene=(int)(minute-12*floor(minute/12));
            double angle=minute*STEP;
            double elapsed=t-start(i)+56.5;
            double remaining=start(i)-t;
            double[] plan=Routes.get(scene,i);
            double skew=yaw(i,seconds);
            double lag=i==3?8:i==2?2.1:2.8;
            path(i,max(start(i)-56.5,t-lag),plan,skew);
            double earlier=atan2(dy,dx);
            path(i,t,plan,skew);
            double forward=atan2(dy,dx);
            double bend=atan2(sin(forward-earlier),cos(forward-earlier));
            double correction=(i==3?.83:.43)*bend*smooth(elapsed/lag)*smooth(remaining/5);
            double localX=x;
            x=localX*cos(angle)-y*sin(angle);
            y=localX*sin(angle)+y*cos(angle);
            speed=hypot(dx,dy);
            contact=1-smooth(elapsed/2)*smooth(remaining/2);
            heading=angle+(forward-correction)*(1-contact);
            curvature=sin(bend);
            look=0;
            double dive=window(elapsed,0,2,4,8);
            depth=(.26+.1*sin(t*.23+i))*smooth(elapsed/6)*smooth(remaining/6);
            depth+=dive*(.95-depth);
            ripple=window(elapsed,4,5,5,7);
            rippleAge=(elapsed-4)/3;
            if(i==3)depth+=.45*window(t,39,43,54,56);
            if(i==1)depth*=1-.76*window(t,-10.5,-10,-6,-2);
            if((scene==1 || scene==6) && i==0)depth+=.46*window(t,-3,0,6,9)+.53*window(t,15,19,24,28);
            if((scene==1 || scene==6) && i==2)depth+=.58*window(t,33,37,42,49);
            if((scene==1 || scene==6) && i==3)look=window(t,14,20,22,26);
            if(i==3 && t>22)depth+=.55*window(t,22,28,37,42);
            if(i==3 && elapsed<10)depth+=.42*window(elapsed,4,5,8,10);
            if(i==3 && t>39)depth+=.3*window(t,39,43,47,50);
            if(scene==4 || scene==8){
                if(i==2)depth+=.55*window(t,27,30,34,38);
                if(i==1)depth+=.66*window(t,30,32,39,45);
            }
            if(scene==5 || scene==10){
                if(i==2)depth+=.57*window(t,14,19,23,29)+.61*window(t,31,34,39,42);
                if(i==0)depth+=.55*window(t,15,19,24,28);
            }
            if((scene==3 || scene==5 || scene==10) && i==0)depth+=.58*window(t,-3,0,6,9);
            if(scene==3 && i==0)depth+=.57*window(t,15,19,24,28);
            if(scene==3 && i==3){
                double rise=window(t,7,13,16,23);
                depth*=1-rise;
                look=rise;
            }
            if((scene==4 || scene==8) && i==3)depth*=1-.86*window(t,28,30,41,43);
            if(scene==2 || scene==3 || scene==11){
                if(i==2)depth*=1-.92*window(t,36,38,49,51);
                if(i==3)depth+=.6*window(t,37,41,49,52);
                if(i==1)depth+=.54*window(t,38,41,45.1,46);
            }
            if(scene==4 || scene==8){
                if(i==0)depth*=1-.88*window(t,28,32,39,41);
                if(i==1)depth+=.48*window(t,40,42,44,46);
            }

            if(scene==3 || scene==5 || scene==10){
                if(i==0)depth+=.61*window(t,5,8,14,17)+.64*window(t,26,28,39,41);
                if(i==3 && scene!=3)depth*=1-.92*window(t,23,26,38,42);
            }
            if(scene==3 && i==3)depth*=1-.92*window(t,23,26,31,34);
            if(scene==3 && i==0)depth*=1-.88*window(t,31,34,37,38);

            if(i==3){
                depth+=.29*window(t,6,9,13,16);
                if(scene==4 || scene==5 || scene==8 || scene==10)
                    depth+=.84*window(t,23,26,42,45);
            }
            if(i==2 && (scene==1 || scene==6))depth+=.5*window(t,26,29,34,37);
            if(i==2 && (scene==4 || scene==8))depth+=.45*window(t,15,19,21,24);
            if(i==2 && (scene==2 || scene==3 || scene==11))depth+=.36*window(t,36,39,42.6,44.6);
            if(i==1 && (scene==4 || scene==8))depth*=1-.8*window(t,31,34,39,41);
            if(scene==3 && i==3)depth+=.47*window(t,23,26,34,37);
            if(scene==3 && i==0)depth*=1-.95*window(t,25,27,33,36);
            if((scene==5 || scene==10) && i==0)depth*=1-.94*window(t,25,27,36,39);
            if((scene==3 || scene==5 || scene==10) && i==0)depth+=.39*window(t,33,34.8,35.6,37);
            depth=min(1,depth);
            if((scene==1 || scene==6) && i==2)depth*=1-.62*window(t,10,14,20,24);
            if(scene==0 && i==0)depth*=1-.65*window(t,9,12,20,26);
            if(scene==5 || scene==10){
                if(i==2 && t>=23 && t<=27){
                    ripple=window(t,23,24,24,27);
                    rippleAge=(t-23)/4;
                }
            }
            if(scene==3 && i==3 && t>=11 && t<=16){
                ripple=window(t,11,12,12,16);
                rippleAge=(t-11)/5;
            }
        }
    }
}
