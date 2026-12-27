package nl.lagoon;

import android.util.Log;
import android.view.Choreographer;

final class Cadence implements Choreographer.FrameCallback {
    private static final long PERIOD=1_000_000_000L/30;
    private final Choreographer choreographer=Choreographer.getInstance();
    private final Runnable render;
    private final String label;
    private boolean running;
    private long next,previous,count;

    Cadence(String label,Runnable render){
        this.label=label;
        this.render=render;
    }

    void setRunning(boolean enabled){
        if(running==enabled)return;
        running=enabled;
        if(BuildConfig.DEBUG)Log.d("Lagoon",label+" visible="+enabled+" frames="+count);
        if(enabled){
            next=previous=0;
            choreographer.postFrameCallback(this);
        }else choreographer.removeFrameCallback(this);
    }

    @Override public void doFrame(long frame){
        if(!running)return;
        if(frame+8_000_000L>=next){
            next=next==0 || frame-next>PERIOD?frame+PERIOD:next+PERIOD;
            render.run();
        }
        if(running)choreographer.postFrameCallback(this);
    }

    void drawn(double time){
        if(!BuildConfig.DEBUG || !running)return;
        long now=android.os.SystemClock.elapsedRealtimeNanos();
        Log.d("Lagoon",label+" frame="+(++count)+" delta="+(previous==0?0:(now-previous)/1000)
                +" time="+time);
        previous=now;
    }
}
