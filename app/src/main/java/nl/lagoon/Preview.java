package nl.lagoon;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.graphics.Canvas;
import java.time.LocalTime;

public final class Preview extends Activity {
    private Surface surface;

    @Override public void onCreate(Bundle state){
        super.onCreate(state);
        surface=new Surface(this);
        setContentView(surface);
        if(android.os.Build.VERSION.SDK_INT>=30){
            getWindow().setDecorFitsSystemWindows(false);
            getWindow().getInsetsController().hide(android.view.WindowInsets.Type.systemBars());
        }else{
            getWindow().getDecorView().setSystemUiVisibility(5894);
        }
    }

    @Override public void onResume(){
        super.onResume();
        surface.active=true;
        surface.invalidate();
    }

    @Override public void onPause(){
        surface.active=false;
        super.onPause();
    }

    static final class Surface extends View {
        final Scene scene;
        final Activity activity;
        final long start=SystemClock.elapsedRealtime();
        boolean active;
        Surface(Activity activity){
            super(activity);
            this.activity=activity;
            scene=new Scene(activity);
        }

        @Override protected void onDraw(Canvas canvas){
            var prefs=activity.getSharedPreferences("lake",0);
            double seconds=LocalTime.now().toNanoOfDay()/1e9;
            if(BuildConfig.DEBUG && activity.getIntent().hasExtra("time")){
                seconds=activity.getIntent().getFloatExtra("time",0)
                        +(SystemClock.elapsedRealtime()-start)*.001*activity.getIntent().getFloatExtra("rate",0);
            }
            scene.draw(canvas,getWidth(),getHeight(),prefs.getFloat("height",.55f),
                    prefs.getFloat("scale",1),seconds);
            if(active && getWindowVisibility()==VISIBLE)postInvalidateDelayed(23);
        }
        @Override protected void onWindowVisibilityChanged(int visibility){
            if(visibility==VISIBLE)invalidate();
        }
    }
}
