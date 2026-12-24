package nl.lagoon;

import org.junit.Test;
import static org.junit.Assert.*;
import static java.lang.Math.*;

public class ClockTest {
    @Test public void time(){
        for(int h=0;h<24;h+=3){
            double s=h*3600+h%12*300;
            assertEquals(s/43200*2*PI,Clock.hour(s),1e-10);
            assertEquals(h%12*PI/6,Clock.buoy(1,s)%(2*PI),1e-10);
        }
        assertEquals(PI/21600*.25,Clock.hour(.25),1e-10);
    }

    @Test public void transfers(){
        Clock.Pose p=new Clock.Pose();
        for(int m:new int[]{0,59,719,1439}){
            for(int tick=0;tick<=6000;tick++){
                double s=tick/100.;
                double time=m*60+s;
                for(int i=0;i<4;i++){
                    double a=Clock.buoy(i,time);
                    double progress=a/Clock.STEP-m;
                    if(s<=40+5*i)assertEquals(0,progress,1e-9);
                    if(s>=45+5*i)assertEquals(1,progress,1e-9);
                    if(progress>1e-8 && progress<1-1e-8){
                        p.at(i,time);
                        double r=Clock.RADII[i];
                        assertEquals(21,hypot(p.x-r*sin(a),p.y+r*cos(a)),1e-8);
                        assertEquals(1,cos(p.heading-a),1e-8);
                    }
                }
            }
        }
    }

    @Test public void clearanceAndContinuity(){
        Clock.Pose p=new Clock.Pose();
        for(int i=0;i<4;i++){
            p.at(i,0);
            for(int tick=1;tick<=36000;tick++){
                double x=p.x,y=p.y,heading=p.heading;
                p.at(i,tick*.01);
                assertTrue(hypot(p.x,p.y)>125 && hypot(p.x,p.y)<440);
                assertTrue(hypot(p.x-x,p.y-y)<1);
                assertTrue(cos(heading-p.heading)>.999);
                double length=i==3?210:110;
                for(int j=0;j<=10;j++){
                    double u=j/10.;
                    double a=length*u,b=(i==3?48:20)*u*u;
                    double radius=hypot(p.x-a*cos(p.heading)-b*sin(p.heading),
                            p.y-a*sin(p.heading)+b*cos(p.heading));
                    assertTrue("body "+i+" t="+tick+" r="+radius,radius>90&&radius<470);
                }
            }
        }
    }
}
