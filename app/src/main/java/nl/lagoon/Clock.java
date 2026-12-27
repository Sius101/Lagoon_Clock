package nl.lagoon;

import static java.lang.Math.*;

final class Clock {
    static final double STEP=PI/30;
    static final double GRIP_ANGLE=2.77;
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

        private void transfer(int slot,double time){
            double angle=wood(slot,time),skew=yaw(slot,time);
            double radius=RADII[slot],width=WIDTH[slot];
            boolean tug=Routes.pull((int)floor(time/60),slot);
            if(tug)width=-width;
            x=radius*sin(angle)-width*cos(angle+skew);
            y=-radius*cos(angle)-width*sin(angle+skew);
            heading=angle+(tug?GRIP_ANGLE:0);
            depth=curvature=look=ripple=0;
            contact=1;
            double u=(time-60*floor(time/60)-start(slot))/3.5;
            speed=radius*STEP*6*u*(1-u)/3.5;
        }

        private void path(double t,double[] points,double begin,double end,
                          double sx,double sy,double ex,double ey,double shift){
            // Ease the departure timing back to the shared activity by second 8.
            double originalBegin=begin;
            double factorTime=min(1,(t-begin)/(8-begin));
            double factor=1-smooth(factorTime);
            t-=shift*factor;
            begin-=shift;
            int k=0;
            while(k<points.length && points[k]<t)k+=3;
            double a=k==0?begin:points[k-3];
            double b=k==points.length?end:points[k];
            double h=b-a,u=(t-a)/h;
            for(int j=1;j<=2;j++){
                double from=k==0?(j==1?sx:sy):points[k-3+j];
                double to=k==points.length?(j==1?ex:ey):points[k+j];
                double before=k<=3?(j==1?sx:sy):points[k-6+j];
                double after=k>=points.length-3?(j==1?ex:ey):points[k+3+j];
                double left=k<=3?begin:points[k-6];
                double right=k>=points.length-3?end:points[k+3];
                double m=k==0?0:(to-before)/(b-left);
                double n=k==points.length?0:(after-from)/(right-a);
                double value=from+(to-from)*smooth(u)+h*u*(1-u)*(m*(1-u)-n*u);
                double rate=(to-from)*6*u*(1-u)/h+m*(1-u)*(1-3*u)+n*u*(3*u-2);
                rate*=1+shift*6*factorTime*(1-factorTime)/(8-originalBegin);
                if(j==1){x=value;dx=rate;}else{y=value;dy=rate;}
            }
        }

        private double window(double t,double a,double b,double c,double d){
            return smooth((t-a)/(b-a))*smooth((d-t)/(d-c));
        }

        private static final int[] WATCHERS={0,2,1,0,1,0,2,1};
        void at(int i,double seconds){
            int minute=(int)floor(seconds/60);
            double t=seconds-minute*60;
            int slot=Routes.slot(minute,i);
            if(t>=start(slot)){
                if(t<start(slot)+3.5){
                    transfer(slot,seconds);
                    return;
                }
                minute++;
                t-=60;
                slot=Routes.slot(minute,i);
            }
            int prev=Routes.slot(minute-1,i);
            double begin=start(prev)-56.5,end=start(slot);
            double elapsed=t-begin,remaining=end-t;
            double angle=minute*STEP;
            double[] plan=Routes.get(minute,slot);
            double a=yaw(prev,minute*60+begin),b=yaw(slot,minute*60+end);
            a+=(yaw(prev,seconds)-a)*(1-smooth(elapsed/1.5));
            boolean tugOut=Routes.pull(minute-1,prev),tugIn=Routes.pull(minute,slot);
            double from=(tugOut?1:-1)*WIDTH[prev],to=(tugIn?1:-1)*WIDTH[slot];
            double sx=from*cos(a),sy=-RADII[prev]+from*sin(a);
            double ex=to*cos(b),ey=-RADII[slot]+to*sin(b);

            double lag=i==3?8:2.6;
            if(prev!=slot && i!=3)lag=1.6;
            // The departure knot travels with the outgoing slot.
            double shift=5*(prev-slot);
            // The activity can breathe independently of the clock joins.
            double phase=World.plan(minute).variant==1 && i!=3 && Math.floorMod(minute,12)!=8?1:0;
            double offset=phase*World.pulse(t,8,15,20,30)*(i==0?1.2:i==1?-.7:.5);
            path(max(begin,t-offset-lag),plan,begin,end,sx,sy,ex,ey,shift);
            double earlier=atan2(dy,dx);
            path(t-offset,plan,begin,end,sx,sy,ex,ey,shift);
            double forward=atan2(dy,dx);
            double bend=atan2(sin(forward-earlier),cos(forward-earlier));
            double correction=(i==3?.83:.42)*bend*smooth(elapsed/lag)*smooth(remaining/(i==3?9:5));
            // The nose clears the rotating flank before the dive takes it below the wood.
            double clearance=window(elapsed,0,.8,.8,2.5);
            x+=(tugOut?1:-1)*(prev==1?8.5:6.5)*clearance;
            double localX=x;
            x=localX*cos(angle)-y*sin(angle);
            y=localX*sin(angle)+y*cos(angle);
            double rate=1-phase*(i==0?1.2:i==1?-.7:.5)
                    *(World.slope(t,8,15)-World.slope(t,20,30));
            double release=(tugOut?1:-1)*(prev==1?8.5:6.5)
                    *(World.slope(elapsed,0,.8)-World.slope(elapsed,.8,2.5));
            speed=hypot(dx*rate+release,dy*rate);
            double free=smooth(elapsed/4)*smooth(remaining/3);
            contact=0;
            heading=angle+(forward-correction)*free;
            if(tugOut)heading+=GRIP_ANGLE*(1-smooth(elapsed/8));
            if(tugIn)heading+=GRIP_ANGLE*(1-smooth(remaining/4));
            curvature=sin(bend)*free;
            look=0;
            ripple=window(elapsed,4,5,5,7);
            rippleAge=(elapsed-4)/3;
            int scene=Math.floorMod(minute,3);
            if(i==3){
                if(scene==1)look=window(t,15,20,23,28);
                if(scene==0)look=.5*window(t,16,20,23,28);
            }
            if(scene==1 && slot==2)curvature+=.4*window(t,19,22,23,26);
            depth=Routes.depth(minute,slot,prev,t,elapsed);
            World.MinutePlan row=World.plan(minute);
            if(i==3 && row.sight>=0){
                double rise=World.pulse(t,18,20,22,26);
                depth+=(.09-depth)*rise;
            }
            if(row.fish>=0 && slot==1)curvature+=.24*World.pulse(t,9,12,16,21);
            if(row.birds>=0 && i==WATCHERS[row.birds]){
                double tilt=World.pulse(t,6,10,12,18);
                heading+=.18*tilt;
                curvature+=.28*tilt;
            }
        }
    }
}
