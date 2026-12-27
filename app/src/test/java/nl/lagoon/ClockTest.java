package nl.lagoon;

import org.junit.Test;
import static org.junit.Assert.*;
import static java.lang.Math.*;

public class ClockTest {
    @Test public void time(){
        for(int h=0;h<24;h+=3){
            double s=h*3600+h%12*300;
            assertEquals(s/43200*2*PI,Clock.hour(s),1e-10);
            assertEquals(h%12*PI/6,Clock.wood(1,s)%(2*PI),1e-10);
        }
        assertEquals(PI/21600*.25,Clock.hour(.25),1e-10);
        for(double time:new double[]{86399.99,0,36971.32,123.5,43200,29119.83}){
            assertEquals(time%43200*PI/21600,Clock.hour(time)%(2*PI),1e-10);
            for(int i=0;i<4;i++){
                double expected=floor(time/60)+Clock.progress(i,time%60);
                assertEquals(expected*Clock.STEP,Clock.wood(i,time),1e-10);
            }
        }
    }

    @Test public void transfers(){
        Clock.Pose p=new Clock.Pose();
        for(int m:new int[]{0,1,2,3,4,5,6,7,8,9,10,11,59,719,1439}){
            for(int tick=0;tick<=6000;tick++){
                double s=tick/100.;
                double time=m*60+s;
                for(int i=0;i<4;i++){
                    double a=Clock.wood(i,time);
                    double progress=a/Clock.STEP-m;
                    if(s<=40+5*i)assertEquals(0,progress,1e-9);
                    if(s>=45+5*i)assertEquals(1,progress,1e-9);
                    assertTrue(progress>=-1e-8 && progress<=1+1e-8);
                    if(progress>1e-8 && progress<1-1e-8){
                        p.at(Routes.owner(m,i),time);
                        double r=Clock.RADII[i];
                        double yaw=Clock.yaw(i,time);
                        double dx=p.x-r*sin(a),dy=p.y+r*cos(a);
                        boolean pull=Routes.pull(m,i);
                        assertEquals((pull?1:-1)*Clock.WIDTH[i],dx*cos(a+yaw)+dy*sin(a+yaw),1e-8);
                        assertEquals(0,-dx*sin(a+yaw)+dy*cos(a+yaw),1e-8);
                        assertEquals(1,cos(p.heading-a-(pull?Clock.GRIP_ANGLE:0)),1e-8);
                    }
                }
            }
        }
    }

    @Test public void clearanceAndContinuity(){
        Clock.Pose p=new Clock.Pose();
        for(int i=0;i<4;i++){
            for(int minute=-1;minute<120;minute++){
                double base=minute*60;
                p.at(i,base);
                for(int tick=1;tick<=600;tick++){
                    double oldX=p.x,oldY=p.y,heading=p.heading,depth=p.depth;
                    p.at(i,base+tick*.1);
                    assertTrue(hypot(p.x-oldX,p.y-oldY)<8);
                    assertTrue(cos(heading-p.heading)>.96);
                    assertTrue("depth "+i+" t="+(base+tick*.1)+" d="+abs(depth-p.depth),abs(depth-p.depth)<.16);
                    assertTrue(p.depth>=0 && p.depth<=1);
                    double length=i==3?211:124*(.87+.065*i);
                    for(int j=0;j<=10;j++){
                        double u=j/10.;
                        double a=length*u,b=(i==3?53:20)*u*u;
                        double radius=hypot(p.x-a*cos(p.heading)-b*sin(p.heading),
                                p.y-a*sin(p.heading)+b*cos(p.heading));
                        assertTrue("body "+i+" t="+(base+tick*.1)+" r="+radius,radius>70&&radius<470);
                    }
                }
            }
        }
    }

    @Test public void joins(){
        Clock.Pose p=new Clock.Pose();
        for(int i=0;i<4;i++){
            for(int m:new int[]{-1,0,1,11,12,59,719,1439,1440}){
                double entry=Clock.start(Routes.slot(m,i));
                for(double event:new double[]{0,entry,entry+3.5}){
                    double t=m*60+event;
                    p.at(i,t-.01);
                    double x=p.x,y=p.y,heading=p.heading,depth=p.depth;
                    p.at(i,t);
                    double vx=p.x-x,vy=p.y-y;
                    x=p.x;
                    y=p.y;
                    p.at(i,t+.01);
                    assertTrue(hypot(p.x-x-vx,p.y-y-vy)<.04);
                    assertTrue(cos(heading-p.heading)>.998);
                    assertTrue(abs(depth-p.depth)<.02);
                }
            }
        }
    }

    @Test public void sharedWater(){
        Clock.Pose[] poses={new Clock.Pose(),new Clock.Pose(),new Clock.Pose(),new Clock.Pose()};
        double[] lengths={105,113,121,211};
        double[][] x=new double[4][11],y=new double[4][11],width=new double[4][11];
        for(int tick=0;tick<72000;tick++){
            double t=tick*.1;
            for(int i=0;i<4;i++){
                Clock.Pose p=poses[i];
                p.at(i,t);
                for(int j=0;j<=10;j++){
                    double u=j*.1,side=(i==3?53:22)*u*u;
                    x[i][j]=p.x-u*lengths[i]*cos(p.heading)-side*sin(p.heading);
                    y[i][j]=p.y-u*lengths[i]*sin(p.heading)+side*cos(p.heading);
                    width[i][j]=i==3?6+17*sin(PI*u):4+11*sin(PI*u);
                }
                for(int k=0;k<i;k++){
                    if(abs(p.depth-poses[k].depth)>=.32)continue;
                    for(int j=0;j<=10;j++)for(int l=0;l<=10;l++){
                        double dx=x[i][j]-x[k][l],dy=y[i][j]-y[k][l];
                        double d=width[i][j]+width[k][l];
                        if(dx*dx+dy*dy<d*d)fail("overlap "+i+" "+k+" at "+t);
                    }
                }
            }
        }
    }

    @Test public void directSeek(){
        Clock.Pose a=new Clock.Pose(),b=new Clock.Pose();
        for(int i=0;i<4;i++)for(double t:new double[]{-5.3,0,36012.2,86261.45,86399.99}){
            a.at(i,t);
            b.at(i,43421.19);
            b.at(i,t);
            assertEquals(a.x,b.x,0);
            assertEquals(a.y,b.y,0);
            assertEquals(a.heading,b.heading,0);
            assertEquals(a.depth,b.depth,0);
            assertEquals(a.ripple,b.ripple,0);
        }
    }

    @Test public void rotatingAssignments(){
        int changes=0;
        int[] used=new int[4];
        java.util.Set<Integer> rows=new java.util.HashSet<>();
        for(int m=0;m<120;m++){
            int row=0;
            boolean changed=false;
            for(int i=0;i<4;i++){
                int slot=Routes.slot(m,i);
                assertEquals(i,Routes.owner(m,slot));
                assertEquals(slot,Routes.slot(m-120,i));
                assertEquals(slot,Routes.slot(m+120,i));
                int previous=Routes.slot(m-1,i);
                assertTrue(abs(previous-slot)<=1);
                changed|=previous!=slot;
                used[i]|=1<<slot;
                row=4*row+slot;
                double travel=56.5+Clock.start(slot)-Clock.start(previous);
                assertTrue(travel>=51.5 && travel<=61.5);
            }
            rows.add(row);
            if(changed)changes++;
        }
        assertTrue(rows.size()>=3);
        assertTrue(changes>=6);
        for(int i=0;i<3;i++)assertTrue(Integer.bitCount(used[i])>=2);
    }

    @Test public void pullAndDeparture(){
        Clock.Pose p=new Clock.Pose();
        int pulls=0;
        for(int m=0;m<120;m++)for(int k=0;k<4;k++){
            int i=Routes.owner(m,k);
            double entry=m*60+Clock.start(k);
            if(Routes.pull(m,k)){
                pulls++;
                assertTrue(i<3);
            }
            double previous=0;
            for(int j=0;j<=350;j++){
                double t=entry+j*.01;
                double f=Clock.progress(k,t-m*60);
                assertTrue(f>=previous);
                previous=f;
                p.at(i,t);
                assertEquals(j==350?0:1,p.contact,1e-8);
                double side=Routes.pull(m,k)?1:-1;
                double a=Clock.wood(k,t),yaw=a+Clock.yaw(k,t);
                assertEquals(Clock.RADII[k]*sin(a)+side*Clock.WIDTH[k]*cos(yaw),p.x,1e-8);
                assertEquals(-Clock.RADII[k]*cos(a)+side*Clock.WIDTH[k]*sin(yaw),p.y,1e-8);
            }
            assertEquals(1,previous,0);
        }
        assertTrue(pulls>=24 && pulls<=40);
    }

    @Test public void actualFlanksAndSlowTurns(){
        Clock.Pose p=new Clock.Pose();
        // Alpha > 100 on pixel row 168 of the four original wood PNGs.
        int[] left={48,44,32,36},right={144,148,160,156};
        for(int m=0;m<120;m++){
            for(int k=0;k<4;k++){
                double t=m*60+Clock.start(k)+1.75;
                p.at(Routes.owner(m,k),t);
                double a=Clock.wood(k,t),yaw=a+Clock.yaw(k,t);
                double dx=p.x-Clock.RADII[k]*sin(a),dy=p.y+Clock.RADII[k]*cos(a);
                double pixel=96+4*(dx*cos(yaw)+dy*sin(yaw));
                assertEquals(Routes.pull(m,k)?right[k]:left[k],pixel,.5);
            }
            p.at(3,m*60+16);
            for(int tick=161;tick<=280;tick++){
                double old=p.heading;
                p.at(3,m*60+tick*.1);
                assertTrue(cos(old-p.heading)>.996);
                if(m%3==1 && tick>=200 && tick<=230)assertTrue(p.look>.9);
            }
        }
    }

    @Test public void eventSeek(){
        World.Frame f=new World.Frame();
        int[] counts=new int[3];
        for(int m=0;m<120;m++){
            World.MinutePlan row=World.plan(m);
            assertSame(row,World.plan(m-120));
            int active=0;
            if(row.fish>=0){counts[0]++;active++;}
            if(row.birds>=0){counts[1]++;active++;}
            if(row.sight>=0){counts[2]++;active++;}
            assertTrue(active<=1);
            for(double s:new double[]{0,5,10,16,19,21,24,28,40,44.5,59.5}){
                double t=m*60+s;
                f.at(t);
                double x=f.fishAlpha,y=f.flight,z=f.rise,photo=f.photo;
                f.at(86399.99);
                f.at(t);
                assertEquals(x,f.fishAlpha,0);
                assertEquals(y,f.flight,0);
                assertEquals(z,f.rise,0);
                assertEquals(photo,f.photo,0);
                if(s==16 && row.fish>=0)assertEquals(1,f.split,0);
                if(s==10 && row.birds>=0)assertEquals(1,f.flight,0);
                if(s==19 && row.sight>=0)assertEquals(1,f.rise,0);
                if(s==24 && row.sight>=0)assertEquals(1,f.photo,0);
                if(s>=28)assertEquals(0,x+y+z+photo,0);
            }
        }
        assertArrayEquals(new int[]{10,8,4},counts);
    }

    @Test public void angleBudget(){
        int total=0;
        for(int i=0;i<4;i++){
            int local=0,shortPaths=0,full=0;
            double netSum=0,travelSum=0;
            Clock.Pose p=new Clock.Pose();
            for(int m=0;m<120;m++){
                double start=m*60+Clock.start(Routes.slot(m-1,i))-56.5;
                double end=m*60+Clock.start(Routes.slot(m,i));
                p.at(i,start);
                double net=0,travel=0;
                for(int tick=1;tick<=round((end-start)*10);tick++){
                    double previous=atan2(p.y,p.x);
                    p.at(i,start+tick*.1);
                    double delta=atan2(p.y,p.x)-previous;
                    double angle=toDegrees(atan2(sin(delta),cos(delta)));
                    net+=angle;
                    travel+=abs(angle);
                }
                netSum+=abs(net);
                travelSum+=travel;
                if(abs(net)<270)local++;
                if(travel<270)shortPaths++;
                if(abs(net)>=330)full++;
                System.out.printf("%d %d %.1f %.1f%n",i,m,net,travel);
            }
            System.out.printf("animal %d local %d short %d net %.1f travel %.1f%n",i,local,shortPaths,netSum,travelSum);
            total+=local;
            assertTrue("local "+i,local>=20);
            if(i<3){
                assertTrue("short "+i,shortPaths>=60);
                assertTrue("full "+i,full<=30);
            }
        }
        assertTrue(total>=240);
    }
}
