package nl.lagoon;

import static java.lang.Math.*;

// The clock selects a target row per animal. Objects always use the current row.
final class World {
    static final int PERIOD=120;
    static final int[] FISH={5,15,28,38,51,64,74,87,97,110};
    static final int[] BIRDS={7,22,36,53,68,83,99,114};
    static final int[] SIGHT={19,45,80,106};
    static int index(int[] list,int p){
        for(int i=0;i<list.length;i++)if(list[i]==p)return i;
        return -1;
    }

    static final class MinutePlan {
        final int p,fish,birds,sight;
        final int variant;
        MinutePlan(int p){
            this.p=p;
            fish=index(FISH,p);
            birds=index(BIRDS,p);
            sight=index(SIGHT,p);
            variant=(p/12+p%2+p/60)%2;
        }
    }
    private static final MinutePlan[] PLANS=new MinutePlan[PERIOD];
    static {
        for(int p=0;p<PERIOD;p++)PLANS[p]=new MinutePlan(p);
    }
    static MinutePlan plan(int m){return PLANS[Math.floorMod(m,PERIOD)];}

    static double span(double t,double a,double b){
        return Clock.smooth((t-a)/(b-a));
    }
    static double slope(double t,double a,double b){
        double u=max(0,min(1,(t-a)/(b-a)));
        return 6*u*(1-u)/(b-a);
    }
    static double pulse(double t,double a,double b,double c,double d){
        return span(t,a,b)*(1-span(t,c,d));
    }
    static double px(double r,double angle){return r*sin(toRadians(angle));}
    static double py(double r,double angle){return -r*cos(toRadians(angle));}

    static final class Frame {
        final Clock.Pose[] poses={new Clock.Pose(),new Clock.Pose(),new Clock.Pose(),new Clock.Pose()};
        MinutePlan row;
        double t,fishX,fishY,fishHeading,fishAlpha,split,flight,flyAngle,flyOffset,rise,photo;
        private static final int[] FLY={45,180,-45,90,135,0,45,-90};
        private static final int[] OFFSET={170,170,-170,-170,-170,170,170,-170};
        private static final int[] ZONES={136,90,95,136,90,95,136,90,95,136};
        private static final int[] DIR={1,1,-1,-1,1,-1,-1,1,1,-1};
        void at(double seconds){
            int m=(int)floor(seconds/60);
            row=plan(m);
            t=seconds-m*60;
            for(int i=0;i<4;i++)poses[i].at(i,seconds);
            fishAlpha=flight=rise=photo=0;
            if(row.fish>=0){
                int n=row.fish;
                double u=max(0,min(1,(t-3)/25));
                double angle=m*6+ZONES[n]+DIR[n]*(70*u-36);
                double radius=330-100*sin(PI*u)+20*u;
                fishX=px(radius,angle);
                fishY=py(radius,angle);
                fishHeading=toRadians(angle)+(DIR[n]<0?PI:0)+.45*cos(PI*u)*DIR[n];
                fishAlpha=pulse(t,3,6,25,28);
                split=pulse(t,12.5,15.5,18,23);
            }
            if(row.birds>=0){
                flight=pulse(t,1,3,17,19);
                flyAngle=toRadians(FLY[row.birds]);
                flyOffset=OFFSET[row.birds];
            }
            if(row.sight>=0){
                rise=pulse(t,14,18,22,25);
                photo=pulse(t,21,22,26,28);
            }
        }
    }
}
