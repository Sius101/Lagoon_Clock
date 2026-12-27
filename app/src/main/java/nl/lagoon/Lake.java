package nl.lagoon;

import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;
import android.graphics.Canvas;
import java.time.LocalTime;

public final class Lake extends WallpaperService {
    @Override public Engine onCreateEngine(){ return new Water(); }

    private final class Water extends Engine {
        final Cadence cadence=new Cadence("wallpaper",this::draw);
        final Scene scene = new Scene(Lake.this);
        boolean ready,visible;

        @Override public void onCreate(SurfaceHolder holder){
            super.onCreate(holder);
            setOffsetNotificationsEnabled(false);
        }

        @Override public void onSurfaceRedrawNeeded(SurfaceHolder holder){
            update();
        }

        @Override public void onSurfaceChanged(SurfaceHolder holder,int format,int w,int h){
            ready=true;
            update();
        }

        @Override public void onVisibilityChanged(boolean value){
            visible=value;
            update();
        }

        @Override public void onSurfaceDestroyed(SurfaceHolder holder){
            ready=false;
            cadence.setRunning(false);
        }

        @Override public void onDestroy(){
            visible=false;
            cadence.setRunning(false);
            super.onDestroy();
        }

        private void update(){
            cadence.setRunning(ready && visible);
        }

        private void draw(){
            SurfaceHolder holder=getSurfaceHolder();
            if(!holder.getSurface().isValid())return;
            Canvas canvas=null;
            try {
                try {
                    canvas=holder.lockHardwareCanvas();
                } catch(IllegalArgumentException | IllegalStateException | UnsupportedOperationException e){
                    canvas=holder.lockCanvas();
                }
                if(canvas==null)return;
                var prefs=getSharedPreferences("lake",0);
                double time=LocalTime.now().toNanoOfDay()/1e9;
                scene.draw(canvas,canvas.getWidth(),canvas.getHeight(),
                        prefs.getFloat("height",.55f),prefs.getFloat("scale",1),time);
                holder.unlockCanvasAndPost(canvas);
                cadence.drawn(time);
            } catch(IllegalArgumentException | IllegalStateException surfaceGone){
                if(BuildConfig.DEBUG)android.util.Log.d("Lagoon","Surface changed",surfaceGone);
            }
        }
    }
}
