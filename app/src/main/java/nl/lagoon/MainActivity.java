package nl.lagoon;

import android.app.*;
import android.content.*;
import android.os.Bundle;
import android.widget.*;
import android.view.*;

public final class MainActivity extends Activity {
    private Preview.Surface surface;
    private LinearLayout panel;

    @Override public void onCreate(Bundle state){
        super.onCreate(state);
        panel=new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setBackgroundColor(0xff102f32);
        panel.setGravity(Gravity.CENTER_HORIZONTAL);
        panel.setOnApplyWindowInsetsListener((view,insets)->{
            view.setPadding(24,insets.getSystemWindowInsetTop(),24,insets.getSystemWindowInsetBottom());
            return insets;
        });
        setContentView(panel);
        surface=new Preview.Surface(this);
        panel.addView(surface,new LinearLayout.LayoutParams(-1,0,1));
        slider("Hoogte","height",40,70,55);
        slider("Schaal","scale",75,115,100);
        button("Volledig scherm",()->{
            Intent intent=new Intent(this,Preview.class);
            if(BuildConfig.DEBUG && getIntent().getExtras()!=null)intent.putExtras(getIntent());
            startActivity(intent);
        });
        button("Live achtergrond instellen",()->startActivity(
                new Intent(WallpaperManager.ACTION_CHANGE_LIVE_WALLPAPER)
                .putExtra(WallpaperManager.EXTRA_LIVE_WALLPAPER_COMPONENT,new ComponentName(this,Lake.class))));
    }

    private void button(String text,Runnable action){
        Button button=new Button(this);
        button.setText(text);
        button.setOnClickListener(v->action.run());
        panel.addView(button);
    }

    private void slider(String title,String key,int min,int max,int initial){
        var prefs=getSharedPreferences("lake",0);
        TextView label=new TextView(this);
        label.setText(title);
        label.setTextColor(0xffefffe8);
        panel.addView(label);
        SeekBar slider=new SeekBar(this);
        slider.setMax(max-min);
        slider.setProgress(Math.round(prefs.getFloat(key,initial/100f)*100)-min);
        slider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener(){
            public void onProgressChanged(SeekBar bar,int progress,boolean user){
                if(user){
                    prefs.edit().putFloat(key,(min+progress)/100f).apply();
                    surface.invalidate();
                }
            }
            public void onStartTrackingTouch(SeekBar bar){}
            public void onStopTrackingTouch(SeekBar bar){}
        });
        panel.addView(slider);
    }

    @Override public void onResume(){
        super.onResume();
        surface.foreground(true);
        surface.invalidate();
    }

    @Override public void onPause(){
        surface.foreground(false);
        super.onPause();
    }
}
