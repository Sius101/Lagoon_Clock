package nl.lagoon;

import android.content.Context;
import android.graphics.*;
import java.io.IOException;
import static java.lang.Math.*;

final class Scene {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Path shape = new Path();
    private static final int GRID=30;
    private final float[] mesh=new float[2*(GRID+1)*(GRID+1)];
    private final Clock.Pose[] poses={new Clock.Pose(),new Clock.Pose(),new Clock.Pose(),new Clock.Pose()};
    private final int[] order=new int[4];

    private void light(Canvas canvas,Bitmap bitmap,double seconds,int layer){
        int index=0;
        for(int j=0;j<=GRID;j++){
            float y=1100f*j/GRID-550;
            for(int i=0;i<=GRID;i++){
                float x=1100f*i/GRID-550;
                double t=seconds*(layer==0?.86:-.71);
                mesh[index++]=x+(float)(2.7*sin(y*.036+x*.012+t)+1.2*cos(x*.052-t*.6));
                mesh[index++]=y+(float)(2.2*sin(x*.032-y*.018-t*.93)+1.3*cos(y*.05+t*.7));
            }
        }
        paint.setAlpha(layer==0?169:107);
        canvas.drawBitmapMesh(bitmap,GRID,GRID,mesh,0,null,0,paint);
    }

    private void animals(Canvas c,double seconds){
        for(int i=0;i<4;i++){
            poses[i].at(i,seconds);
            int k=i;
            while(k>0 && poses[order[k-1]].depth<poses[i].depth){
                order[k]=order[k-1];
                k--;
            }
            order[k]=i;
        }
        for(int i:order)animal(c,i,seconds);
    }

    private final Bitmap lake,palm,lightA,lightB;
    private final Bitmap shadow;
    private final Bitmap[] wood=new Bitmap[4];

    private final RectF oval = new RectF();

    Scene(Context context) {
        lake = asset(context,"lake");
        palm = asset(context,"palm");
        lightA = asset(context,"light1");
        lightB = asset(context,"light2");
        shadow=asset(context,"shade");
        for(int i=0;i<4;i++)wood[i]=asset(context,"wood"+i);
    }

    private Bitmap asset(Context context,String name) {
        try(var stream = context.getAssets().open(name+".png")){
            return BitmapFactory.decodeStream(stream);
        } catch(IOException e) {
            throw new IllegalStateException(e);
        }
    }

    void draw(Canvas canvas,int width,int height,float position,float scale,double seconds) {
        canvas.drawColor(0xff102f32);
        canvas.save();
        canvas.translate(width*.5f,height*position);
        float unit = min(width,height*.75f)*scale/1250;
        canvas.scale(unit,unit);
        paint.setAlpha(255);
        canvas.drawBitmap(lake,-700,-950,paint);
        animals(canvas,seconds);
        light(canvas,lightA,seconds,0);
        light(canvas,lightB,seconds,1);
        glints(canvas,seconds);
        canvas.save();
        canvas.rotate((float)toDegrees(Clock.hour(seconds)));
        shape.reset();
        shape.moveTo(0,0);
        shape.quadTo(13,-140,0,-240);
        paint.setStyle(Paint.Style.STROKE);
        for(int k=0;k<6;k++){
            paint.setStrokeWidth(22-k*2.7f);
            paint.setColor(0x19001926);
            canvas.drawPath(shape,paint);
        }
        paint.setStyle(Paint.Style.FILL);
        canvas.translate(0,-240);
        canvas.scale(.5f,.5f);
        paint.setAlpha(133);
        canvas.drawBitmap(shadow,-200,-200,paint);
        canvas.restore();
        paint.setAlpha(255);
        canvas.drawBitmap(palm,-150,-150,paint);
        for(int i=0;i<4;i++){
            canvas.save();
            canvas.rotate((float)toDegrees(Clock.wood(i,seconds)));
            canvas.translate(0,(float)-Clock.RADII[i]);
            canvas.rotate((float)toDegrees(Clock.yaw(i,seconds)));
            float w=(float)Clock.WIDTH[i];
            float length=30+i*3;
            shape.reset();
            shape.moveTo(-w-1,-length*.65f);
            shape.quadTo(-w-5,0,-w-1,length*.65f);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(1.3f);
            paint.setColor(0x82e0ffec);
            canvas.drawPath(shape,paint);
            paint.setStyle(Paint.Style.FILL);
            dot(canvas,2,4,w+3,31+i*3,0x51001926);
            dot(canvas,1,2,w+2,29+i*3,0x67001926);
            canvas.scale(.25f,.25f);
            paint.setAlpha(255);
            canvas.drawBitmap(wood[i],-96,-168,paint);
            canvas.restore();
        }
        canvas.restore();
    }

    private void glints(Canvas canvas,double seconds){
        for(int i=1;i<=86;i++){
            double a=i*2.399963;
            double radius=145+304*(i*37%89)/89.;
            double pulse=sin(seconds*(.65+(i%7)*.18)+i*4.2);
            if(pulse<.68)continue;
            float x=(float)(radius*cos(a)+2*sin(seconds+i));
            float y=(float)(radius*sin(a)+2*cos(seconds*.8+i));
            int opacity=(int)(125*pow((pulse-.68)/.32,2));
            dot(canvas,x,y,3.8f,1.2f,opacity<<24|0xffffee);
            dot(canvas,x,y,1.1f,2.1f,opacity<<24|0xffffff);
        }
    }

    private void ring(Canvas c,float r,int alpha){
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(1.5f);
        paint.setColor(alpha<<24 | 0xdbfff8);
        oval.set(-r,-r,r,r);
        c.drawArc(oval,293,61,false,paint);
        c.drawArc(oval,15,66,false,paint);
        paint.setStyle(Paint.Style.FILL);
    }

    private void dot(Canvas c,float x,float y,float a,float b,int color){
        paint.setColor(color);
        c.drawOval(x-a,y-b,x+a,y+b,paint);
    }

    private void animal(Canvas c,int i,double seconds){
        Clock.Pose pose=poses[i];
        c.save();
        c.translate((float)pose.x,(float)pose.y);
        c.rotate((float)toDegrees(pose.heading));
        boolean ness = i==3;
        float size = ness?1: .87f+i*.065f;
        c.scale(size,size);
        float effort=(float)Clock.smooth(pose.speed/37);
        float beat=(float)sin(seconds*(ness?1.5:3.7)+i)*(.45f+.55f*effort);
        float tail=(ness?15:9)*beat;
        float neck=(float)(sin(seconds*1.35)*5+pose.curvature*12+pose.look*29);
        float curve=ness?53:25;
        float reach=(float)pose.look*27;
        float flick=(float)(pose.curvature*17);
        tail+=flick;

        int body=ness?0x163f3d:i==1?0x2b5265:0x173a4f;
        int shine=ness?0x79b299:0x9fd7dc;
        float depth=(float)pose.depth;
        int opacity=(int)(246-120*depth);
        body|=opacity<<24;
        shine|=(int)(137-66*depth)<<24;
        shape.reset();
        if(ness){
            shape.moveTo(0,reach);
            shape.cubicTo(-1,reach-12,-22,reach-12,-29,reach*.7f-6);
            shape.cubicTo(-52,neck-13,-67,neck-2,-101,-21);
            shape.cubicTo(-163,-24,-176,32,-211,tail+curve);
            shape.cubicTo(-177,tail+curve-2,-142,24,-106,20);
            shape.cubicTo(-70,neck+13,-49,neck+1,-28,reach*.7f+7);
            shape.cubicTo(-13,reach+10,-3,reach+8,0,reach);
        }else{
            shape.moveTo(0,0);
            shape.quadTo(0,-4,-12,-4);
            shape.cubicTo(-31,-26,-68,-13,-101,tail+16);
            shape.quadTo(-117,tail-4,-124,tail+1);
            shape.quadTo(-114,tail+17,-105,tail+19);
            shape.quadTo(-105,tail+30,-94,tail+38);
            shape.quadTo(-89,tail+21,-98,tail+13);
            shape.cubicTo(-72,9,-29,26,-12,4);
            shape.quadTo(0,4,0,0);
        }
        paint.setColor((int)(51-33*depth)<<24|0x001a2e);
        c.save();
        c.translate(5,9);
        c.drawPath(shape,paint);
        c.restore();
        paint.setColor(body);
        c.drawPath(shape,paint);
        paint.setColor((int)(42*depth)<<24|0x189b9d);
        c.drawPath(shape,paint);
        for(int side=-1;side<=1;side+=2){
            float x=ness?-85:-37;
            float y=side*(ness?16:10);
            shape.reset();
            shape.moveTo(x,y);
            shape.quadTo(x-17,y+side*(20+beat*3),x-37,y+side*22);
            shape.lineTo(x-17,y-3*side);
            paint.setColor(body);
            c.drawPath(shape,paint);
            if(ness){
                c.save();
                c.translate(-43,0);
                c.drawPath(shape,paint);
                c.restore();
            }
        }
        for(int layer=0;layer<6;layer++){
            dot(c,ness?-104:-36,-4-layer*.5f,ness?36-layer*3:21-layer*2,
                    (ness?13:9)-layer,(int)(37-19*depth)<<24| (shine&0xffffff));
        }
        dot(c,ness?-12:-20,reach-3,6,3,shine);
        dot(c,ness?-12:-19,reach-7,2,2,(int)(213-136*depth)<<24|0x071b28);
        if(!ness){
            shape.reset();
            shape.moveTo(-37,-3);
            shape.quadTo(-48,-14,-65,0);
            shape.lineTo(-45,2);
            paint.setColor(opacity<<24|0x122c3e);
            c.drawPath(shape,paint);
        }
        if(ness){
            shape.reset();
            shape.moveTo(-24,reach*.8f);
            shape.quadTo(-53,neck-8,-83,-4);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(3);
            paint.setColor(shine);
            c.drawPath(shape,paint);
            paint.setStyle(Paint.Style.FILL);
        }
        double age=seconds%60-Clock.start(Routes.slot((int)floor(seconds/60),i));
        float intensity=(float)(1-Clock.smooth(depth/.62));
        if(pose.ripple>0){
            float expansion=(float)pose.rippleAge;
            ring(c,18+expansion*18,(int)(85*pose.ripple));
        }
        if(age>=0 && age<4.2){
            float fade=(float)sin(PI*age/4.2);
            ring(c,14+(float)age*5,(int)(130*fade));
        }
        if(intensity>0 && (age<0 || age>4.2)){
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(1.6f);
            paint.setColor((int)(intensity*effort*92)<<24|0xd4fff5);
            for(int side=-1;side<=1;side+=2){
                shape.reset();
                shape.moveTo(-12,side*7);
                shape.quadTo(-25,side*22,-58-effort*22,side*24);
                c.drawPath(shape,paint);
            }
            paint.setStyle(Paint.Style.FILL);
        }
        c.restore();
    }
}
