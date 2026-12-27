import java.awt.*;
import java.awt.geom.*;
import java.awt.image.*;
import java.util.Random;
import javax.imageio.ImageIO;
import java.io.*;
import static java.lang.Math.*;

public class Art {
    static Random random=new Random(122);
    static double rand(){return random.nextDouble();}
    static double clamp(double a){return max(0,min(1,a));}
    static double smooth(double a){a=clamp(a);return a*a*(3-2*a);}
    static double hash(int x,int y){
        int n=x*1727321+y*453917;
        n=(n^(n>>>16))*0x45d9f3b;
        return ((n^(n>>>16))&65535)/32768.-1;
    }
    static double noise(double x,double y,double size){
        x/=size;
        y/=size;
        int i=(int)floor(x),j=(int)floor(y);
        double a=smooth(x-i),b=smooth(y-j);
        return (1-b)*((1-a)*hash(i,j)+a*hash(i+1,j))
                +b*((1-a)*hash(i,j+1)+a*hash(i+1,j+1));
    }
    static int mix(int a,int b,double t){
        t=clamp(t);
        int c=0;
        for(int i=0;i<24;i+=8)
            c|=(int)((1-t)*(a>>i&255)+t*(b>>i&255))<<i;
        return c;
    }
    static int light(int c,double n){
        return mix(c,n>0?0xfff5cc:0x001828,abs(n));
    }
    static double shore(double x,double y){
        return hypot(x,y)-510-20*noise(x,y,145)-9*noise(x,y,49)-4*noise(x,y,14);
    }
    static double fade(double x,double y){
        return smooth((865-hypot(x*1.12,y*.86)+65*noise(x,y,160)+22*noise(x,y,60))/270);
    }
    static BufferedImage image;
    static Graphics2D g;
    static void canvas(int w,int h){
        image=new BufferedImage(w,h,2);
        g=image.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.translate(w/2,h/2);
    }
    static void save(String name)throws Exception{
        ImageIO.write(image,"png",new File("app/src/main/assets/"+name+".png"));
    }
    static void dot(double x,double y,double w,double h,int c){
        g.setColor(new Color(c,true));
        g.fill(new Ellipse2D.Double(x-w,y-h,w*2,h*2));
    }
    static void shadow(double x,double y,double r){
        for(int i=10;i>0;i--)dot(x+r*.27,y+r*.42,r*(.65+i*.075),r*(.55+i*.075),0x10001920);
    }
    static void stone(double x,double y,double r,boolean wet){
        shadow(x,y,r);
        int c=mix(wet?0x226c69:0x726958,wet?0x7dbfa7:0xd9c4a0,rand());
        for(int i=0;i<9;i++){
            double size=r*(1-i*.055);
            dot(x-i*r*.047,y-i*r*.052,size,size*.84,0xff000000|light(c,i*.065-.29));
        }
    }
    static void bush(double x,double y,double r,boolean grass){
        shadow(x,y,r);
        int base=mix(0x144b39,0x82a83b,rand());
        for(int i=0;i<r*3;i++){
            double a=rand()*6.28,d=sqrt(rand())*r;
            double u=x+cos(a)*d,v=y+sin(a)*d;
            double l=(.45+rand()*.65)*sqrt(r);
            int color=light(base,.25*rand()-.2*(u+v-x-y)/r-.18);
            if(grass){
                g.setColor(new Color(color));
                g.draw(new Line2D.Double(u,v,u+sin(a)*l,v-l*2));
            }else{
                dot(u,v,l,l*.85,0xff000000|color);
                dot(u-l*.22,v-l*.35,l*.53,l*.28,0xff000000|light(color,.22));
            }
        }
    }
    static void terrain()throws Exception{
        canvas(1400,1900);

        for(int y=-950;y<950;y++)for(int x=-700;x<700;x++){
            double s=shore(x,y),f=fade(x,y);
            double a=noise(x,y,95),b=noise(x,y,28),grain=rand()-.5;
            int c;
            if(s<0){
                double depth=-s+48*a+12*b+18*noise(x,y,180);
                c=mix(0xeadc99,0x51cba8,depth/65);
                c=mix(c,0x0b928c,(depth-44)/110);
                c=mix(c,0x07596a,(depth-118)/210);
                c=light(c,.06*a+.04*b+.025*grain+.055*noise(x,y,6));
                if(s>-8)c=light(c,.24*(1+s/8));
            }else{
                double hill=noise(x,y,170)+.3*a+.12*b
                        +.6*exp(-pow((x+220)/220.,2)-pow((y-620)/115.,2));
                double sun=(noise(x,y,170)-noise(x+14,y+16,170))*1.8
                        -.12*cos(y*.026)*smooth((y-430)/180);
                c=mix(0x153f34,0x92a644,.46+.48*hill+sun);
                c=light(c,.07*b+.12*grain+.08*noise(x,y,5));
                c=mix(0xdac28a,c,smooth((s-13+18*a+10*b+18*sin(x*.006+y*.004))/32));
                c=light(c,.09*grain);
            }
            image.setRGB(x+700,y+950,0xff000000|mix(0x102f32,c,f));
        }
        for(int i=0;i<2200;i++){
            double x=1400*rand()-700,y=1600*rand()-800,s=shore(x,y);
            if(s<-14&&s>-160&&noise(x,y,75)>.32+.21*sin(x*.006-y*.003)){
                if(rand()<.15)bush(x,y,8+rand()*10,true);
                else stone(x,y,1+rand()*min(10,-s/4),true);
            }else if(s>6&&s<45&&noise(x,y,72)>-.2){
                stone(x,y,min(s*.48,2+rand()*12),false);
            }
        }
        for(int i=0;i<24;i++){
            double x=-450+rand()*120,y=-330+rand()*150;
            double s=shore(x,y);
            if(s>12)stone(x,y,min(s*.7,6+rand()*22),false);
        }
        for(int i=0;i<2300;i++){
            double x=1400*rand()-700,y=1600*rand()-800,s=shore(x,y);
            if(s>27&&noise(x,y,95)+.4*noise(x,y,25)>-.1+.23*sin(x*.004+y*.002))
                bush(x,y,min(s*.55,4+rand()*rand()*34),rand()<.52);
        }
        for(int y=-950;y<950;y++)for(int x=-700;x<700;x++)
            if(shore(x,y)>0)image.setRGB(x+700,y+950,0xff000000|mix(0x102f32,image.getRGB(x+700,y+950),fade(x,y)));
        save("lake");

    }
    static void lightMap(int phase)throws Exception{
        canvas(550,550);
        for(int y=-275;y<275;y++)for(int x=-275;x<275;x++){
            double u=x/14.+.46*noise(x,y,21)+.16*noise(x,y,6);
            double v=y/10.+.42*noise(y,x,24)+.12*noise(y,x,5);
            double first=10,second=10;
            for(int i=(int)floor(u)-1;i<=floor(u)+1;i++)
                for(int j=(int)floor(v)-1;j<=floor(v)+1;j++){
                    double dx=u-i-.5-.42*hash(i+phase,j);
                    double dy=v-j-.5-.42*hash(j,i+phase);
                    double d=dx*dx+dy*dy;
                    if(d<first){second=first;first=d;}
                    else second=min(second,d);
                }
            double s=shore(x*2,y*2)+12;
            double strength=clamp(.65+.44*noise(x,y,60)+.35*noise(x,y,21));
            double line=exp(-abs(second-first)*9);
            double alpha=115*line*strength*smooth(-s/12)*smooth((hypot(x,y)-37)/6)*(.25+.75*smooth((s+300)/225));
            image.setRGB(x+275,y+275,0xc9ffec|((int)alpha<<24));
        }
        save("light"+phase);
    }
    static void palm()throws Exception{
        canvas(300,300);
        shadow(0,0,50);
        for(int y=-65;y<65;y++)for(int x=-65;x<65;x++){
            double s=hypot(x,y)+6*noise(x,y,25)+3*noise(x,y,9);
            if(s<58)image.setRGB(x+150,y+150,0xff000000|light(mix(0x78a54a,0xffdb94,(s-30)/15),.13*(rand()-.5)));
        }
        for(int i=0;i<18;i++){
            double a=rand()*6.28;
            bush(32*cos(a),32*sin(a),5+rand()*6,true);
        }
        dot(0,0,10,10,0xff774222);
        for(int i=0;i<12;i++){
            double a=i*.524+rand()*.22,l=62+rand()*63;
            Graphics2D old=g;
            g=(Graphics2D)g.create();
            g.rotate(a);
            int c=mix(0x0d4632,0x8dbd37,rand());
            for(int j=1;j<50;j++){
                double t=j/50.,x=t*l,y=14*sin(t*3);
                for(int side:new int[]{-1,1}){
                    double w=side*(10+rand()*8)*sin(t*3.14);
                    Path2D p=new Path2D.Double();
                    p.moveTo(x,y);
                    p.quadTo(x+10,y+w*.65,x+18,y+w);
                    p.lineTo(x+3,y);
                    g.setColor(new Color(light(c,.18*rand()+side*.09)));
                    g.fill(p);
                }
                dot(x,y,1.3,1.3,0xffb5c962);
            }
            g.dispose();
            g=old;
        }
        for(int i=0;i<7;i++)dot(rand()*15-8,rand()*15-8,4,4,0xff985425);
        save("palm");
        ImageIO.write(image.getSubimage(50,50,200,200),"png",new File("app/src/main/res/drawable/icon.png"));
    }
    // X is the clockwise tangent, Y points back towards the island.
    static void wood(int i)throws Exception{
        canvas(192,336);
        int[] widths={12,13,16,15};
        int[] lengths={30,33,35,39};
        int[] colors={0xb88b60,0xe2be91,0xc79962,0xe4b683};
        double w=widths[i],l=lengths[i];
        for(int y=-168;y<168;y++)for(int x=-96;x<96;x++){
            double u=x/4.,v=y/4.,t=v/l;
            double bend=(i==0?6:i==1?-2:i==2?-6:4)*t*t+sin(t*5+i)*t*1.6;
            double h=u-bend;
            double edge=w*(1-.36*t*t)+t*(2.5*noise(u,v,8)+sin(v*.37+i));
            double left=h+edge,right=edge-h;
            double tip=l-abs(v)+3.6*noise(u,v,4)+2.3*noise(u,v,1.3)
                    +2.8*noise(u,v*.02,1);
            double split=(i==1?1.8:1.1)+noise(u,v,4);
            if(i==1 && t<-.54)tip=min(tip,abs(h+2)-split*(-t-.54)*3);
            if(i==3 && t<-.45){
                double branch=5-abs(h+7+(-t-.45)*19);
                left=max(left,branch);
                right=max(right,branch);
                tip=min(tip,abs(h+7)-(-t-.45)*7);
            }
            double d=min(tip,min(left,right));
            if(d<-.25)continue;
            double grain=h+.9*noise(u,v,8)+.32*sin(v*.25+i);
            double striation=noise(grain,v*.09,1.5);
            double light=.13-.48*pow(h/w+.14,2)+.32*striation+.11*noise(u,v,1)
                    +.14*noise(grain,v*.15,3);
            int c=light(colors[i],light);
            c=mix(c,0x522e18,.85*(1-smooth(d/4)));
            if(abs(grain+4)<.65)c=mix(c,0xffedc4,.58);
            if(abs(grain-5)<.46 && t>-.7)c=mix(c,0x533322,.74);
            if(abs(grain+1.5)<.65 && t>.35)c=mix(c,0x56301a,.9);
            if(i==2 && hypot(h-4,v+6)<4)c=mix(c,0x64371c,.75);
            if(d<1.6 && h<0)c=mix(c,0xffe6b6,.52);
            if(i==2 && t>.36 && h>4)c=mix(c,0x777c3c,.55*clamp(.65+noise(u,v,2)));
            image.setRGB(x+96,y+168,c|((int)(255*clamp(.5+d*2))<<24));
        }
        save("wood"+i);
    }

    static void shade()throws Exception{
        canvas(400,400);
        g.scale(2,2);
        g.setColor(new Color(0x001d22));
        for(int i=0;i<11;i++){
            Graphics2D leaf=(Graphics2D)g.create();
            leaf.rotate(i*.571+rand()*.16);
            double length=51+rand()*33;
            for(int j=0;j<28;j++){
                double t=j/28.,x=t*length,y=sin(t*3)*11;
                for(int sign:new int[]{-1,1}){
                    Path2D p=new Path2D.Double();
                    p.moveTo(x,y);
                    p.lineTo(x+12,y+sign*12*sin(t*PI));
                    p.lineTo(x+4,y);
                    leaf.fill(p);
                }
            }
            leaf.dispose();
        }
        float[] weights=new float[17];
        java.util.Arrays.fill(weights,1f/17);
        for(int k=0;k<2;k++){
            image=new ConvolveOp(new Kernel(17,1,weights)).filter(image,null);
            image=new ConvolveOp(new Kernel(1,17,weights)).filter(image,null);
        }
        save("shade");
    }
    public static void main(String[] args)throws Exception{
        for(int i=0;i<4;i++)wood(i);
        random.setSeed(122);
        terrain();
        shade();
        palm();
        lightMap(1);
        lightMap(2);
    }
}
