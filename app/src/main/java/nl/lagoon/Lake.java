package nl.lagoon;

import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import java.time.LocalTime;

public final class Lake extends WallpaperService {
    @Override public Engine onCreateEngine(){ return new Water(); }

    private final class Water extends Engine implements Runnable {
        final Handler handler = new Handler(Looper.getMainLooper());
        final Scene scene = new Scene(Lake.this);
        boolean ready,visible;

        @Override public void onCreate(SurfaceHolder holder){
            super.onCreate(holder);
            setOffsetNotificationsEnabled(false);
        }

        @Override public void onSurfaceRedrawNeeded(SurfaceHolder holder){
            run();
        }

        @Override public void onSurfaceChanged(SurfaceHolder holder,int format,int w,int h){
            ready=true;
            run();
        }

        @Override public void onVisibilityChanged(boolean value){
            visible=value;
            run();
        }

        @Override public void onSurfaceDestroyed(SurfaceHolder holder){
            ready=false;
            handler.removeCallbacks(this);
        }

        @Override public void onDestroy(){
            visible=false;
            handler.removeCallbacks(this);
            super.onDestroy();
        }

        @Override public void run(){
            handler.removeCallbacks(this);
            if(!visible || !ready)return;
            long time=android.os.SystemClock.uptimeMillis();
            SurfaceHolder holder=getSurfaceHolder();
            Canvas canvas;
            try {
                canvas=holder.lockHardwareCanvas();
            } catch(IllegalStateException | UnsupportedOperationException e){
                canvas=holder.lockCanvas();
            }
            if(canvas!=null){
                try {
                    var prefs=getSharedPreferences("lake",0);
                    scene.draw(canvas,canvas.getWidth(),canvas.getHeight(),
                            prefs.getFloat("height",.55f),prefs.getFloat("scale",1),
                            LocalTime.now().toNanoOfDay()/1e9);
                } finally {
                    holder.unlockCanvasAndPost(canvas);
                }
            }
            handler.postAtTime(this,Math.max(time+33,android.os.SystemClock.uptimeMillis()+1));
        }
    }
}
