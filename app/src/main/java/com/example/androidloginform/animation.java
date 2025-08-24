package com.example.androidloginform;

import android.view.View;

public class animation {

    public  static void slideUpFadeIn(View view, long delay){
        view.setTranslationY(300f);
        view.setAlpha(0f);
        view.animate()
                .translationY(0)
                .alpha(1f)
                .setDuration(800)
                .setStartDelay(delay)
                .start();

    }
    public static void btnClick(View view){
        view.animate().scaleY(0.95f).scaleX(0.95f).setDuration(150).withEndAction(() -> view.animate().scaleY(1f).scaleX(1f).setDuration(150).start())
                .start();
    }
}
