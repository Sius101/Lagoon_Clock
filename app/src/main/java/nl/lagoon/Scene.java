package nl.lagoon;

import android.content.Context;
import android.graphics.*;
import java.io.IOException;
import static java.lang.Math.*;

final class Scene {
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG);
    private final Path shape = new Path();
    private final Clock.Pose pose = new Clock.Pose();
    private final Bitmap lake,palm,lightA,lightB;
    private final Bitmap shadow;
    private final RectF water = new RectF(-550,-550,550,550);
    private final RectF oval = new RectF();

    Scene(Context context) {
        lake = asset(context,"lake");
        palm = asset(context,"palm");
        lightA = asset(context,"light1");
        lightB = asset(context,"light2");
        shadow = Bitmap.createBitmap(300,300,Bitmap.Config.ARGB_8888);
        paint.setColorFilter(new PorterDuffColorFilter(0xff001e2a,PorterDuff.Mode.SRC_IN));
        new Canvas(shadow).drawBitmap(palm,0,0,paint);
        paint.setColorFilter(null);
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
        for(int i=3;i>=0;i--) animal(canvas,i,seconds);
        for(int i=0;i<2;i++){
            double wave = seconds*(i==0?.86:.64);
            paint.setAlpha((int)(125+77*sin(wave)));
            canvas.save();
            canvas.translate((float)(3*sin(wave)),(float)(3*cos(wave)));
            canvas.drawBitmap(i==0?lightA:lightB,null,water,paint);
            canvas.restore();
        }
        glints(canvas,seconds);
        canvas.save();
        canvas.rotate((float)toDegrees(Clock.hour(seconds)));
        paint.setColor(0x82001926);
        shape.reset();
        shape.moveTo(-8,0);
        shape.quadTo(-4,-128,-7,-248);
        shape.lineTo(7,-248);
        shape.quadTo(4,-120,8,0);
        canvas.drawPath(shape,paint);
        canvas.translate(0,-242);
        canvas.scale(.59f,.59f);
        paint.setAlpha(134);
        canvas.drawBitmap(shadow,-150,-150,paint);
        canvas.restore();
        paint.setAlpha(255);
        canvas.drawBitmap(palm,-150,-150,paint);
        for(int i=0;i<4;i++){
            canvas.save();
            canvas.rotate((float)toDegrees(Clock.buoy(i,seconds)));
            canvas.translate(0,(float)-Clock.RADII[i]);
            float pulse=(float)(.5+.5*sin(seconds*2.7+i));
            ring(canvas,19+7*pulse,64);
            dot(canvas,2,5,14,12,0x74001a27);
            dot(canvas,0,0,12,12,0xff933526);
            dot(canvas,0,-1,11,11,0xffff6433);
            dot(canvas,0,-2,7,7,0xffffefcf);
            dot(canvas,0,-2,4,4,0xffdc4827);
            dot(canvas,-3,-5,2,2,0xffffffff);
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
        c.drawArc(oval,23,106,false,paint);
        c.drawArc(oval,184,110,false,paint);
        paint.setStyle(Paint.Style.FILL);
    }

    private void dot(Canvas c,float x,float y,float a,float b,int color){
        paint.setColor(color);
        c.drawOval(x-a,y-b,x+a,y+b,paint);
    }

    private void animal(Canvas c,int i,double seconds){
        pose.at(i,seconds);
        c.save();
        c.translate((float)pose.x,(float)pose.y);
        c.rotate((float)toDegrees(pose.heading));
        boolean ness = i==3;
        float size = ness?1: .87f+i*.065f;
        c.scale(size,size);
        float beat=(float)sin(seconds*(ness?1.8:3.9)+i);
        float tail=(ness?18:9)*beat;
        float curve=ness?48:25;
        float bend=(ness?25:16)+(float)pose.depth*9;
        int body=ness?0x124941:0x1e394c;
        int shine=ness?0x72b798:0x9fd7dc;
        c.saveLayerAlpha(-240,-65,36,65,(int)(241-101*pose.depth));
        shape.reset();
        if(ness){
            shape.moveTo(0,0);
            shape.cubicTo(-1,-12,-22,-12,-29,-6);
            shape.cubicTo(-55,0,-73,-20,-99,-21);
            shape.cubicTo(-163,-24,-176,32,-211,tail+curve);
            shape.cubicTo(-183,52,-145,27,-106,20);
            shape.cubicTo(-65,16,-56,9,-28,7);
            shape.cubicTo(-13,10,-3,8,0,0);
        }else{
            shape.moveTo(0,0);
            shape.quadTo(0,-4,-12,-4);
            shape.cubicTo(-31,-26,-68,-13,-101,tail+16);
            shape.quadTo(-125,tail+5,-121,tail+29);
            shape.quadTo(-107,tail+24,-103,tail+21);
            shape.quadTo(-95,tail+29,-84,tail+33);
            shape.quadTo(-85,tail+16,-98,tail+13);
            shape.cubicTo(-72,9,-29,26,-12,4);
            shape.quadTo(0,4,0,0);
        }
        paint.setColor(0x65001a2e);
        c.save();
        c.translate(5,9);
        c.drawPath(shape,paint);
        c.restore();
        paint.setColor(0xff000000|body);
        c.drawPath(shape,paint);
        for(int side=-1;side<=1;side+=2){
            float x=ness?-85:-37;
            float y=side*(ness?16:10);
            shape.reset();
            shape.moveTo(x,y);
            shape.quadTo(x-17,y+side*(20+beat*3),x-37,y+side*22);
            shape.lineTo(x-17,y-3*side);
            paint.setColor(0xff000000|body);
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
                    (ness?13:9)-layer,0x27000000|shine);
        }
        dot(c,ness?-12:-20,-3,6,3,0xff000000|shine);
        dot(c,ness?-12:-19,-7,2,2,0xff071b28);
        if(!ness){
            shape.reset();
            shape.moveTo(-37,-3);
            shape.quadTo(-48,-14,-65,0);
            shape.lineTo(-45,2);
            paint.setColor(0xff122c3e);
            c.drawPath(shape,paint);
        }
        c.restore();
        if(pose.depth<.55){
            float age=(float)(seconds%1);
            ring(c,16+age*9,(int)((67+pose.contact*68)*(1-pose.depth)*sin(PI*age)));
            c.translate(-bend,0);
            ring(c,24,(int)(42*(1-pose.depth)));
        }
        c.restore();
    }
}
