package com.riseupgames.proshot2.activities;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.riseupgames.proshot2.R;
import n0.C0286o;
import q0.T;

/* loaded from: classes.dex */
public class HelpPageActivity extends androidx.appcompat.app.c {

    /* renamed from: B, reason: collision with root package name */
    LinearLayout f4172B;

    /* renamed from: C, reason: collision with root package name */
    LinearLayout f4173C;

    /* renamed from: D, reason: collision with root package name */
    Button f4174D;

    /* renamed from: E, reason: collision with root package name */
    Button f4175E;

    /* renamed from: F, reason: collision with root package name */
    Button f4176F;

    /* renamed from: G, reason: collision with root package name */
    TextView f4177G;

    /* renamed from: H, reason: collision with root package name */
    boolean f4178H = false;

    class a implements Animation.AnimationListener {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            HelpPageActivity.this.finish();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            HelpPageActivity.this.runOnUiThread(new Runnable() { // from class: com.riseupgames.proshot2.activities.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4288a.b();
                }
            });
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    private void h2() {
        this.f4174D.setEnabled(false);
        this.f4175E.setEnabled(false);
        this.f4176F.setEnabled(false);
        this.f4173C.clearAnimation();
        this.f4174D.clearAnimation();
        this.f4175E.clearAnimation();
        this.f4176F.clearAnimation();
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, T.y(60.0f));
        translateAnimation.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation.setDuration(400L);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, 0.0f, T.y(60.0f));
        translateAnimation2.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation2.setDuration(400L);
        TranslateAnimation translateAnimation3 = new TranslateAnimation(0.0f, 0.0f, 0.0f, T.y(60.0f));
        translateAnimation3.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation3.setDuration(400L);
        TranslateAnimation translateAnimation4 = new TranslateAnimation(0.0f, 0.0f, 0.0f, T.y(60.0f));
        translateAnimation4.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation4.setDuration(400L);
        TranslateAnimation translateAnimation5 = new TranslateAnimation(0.0f, 0.0f, 0.0f, T.y(60.0f));
        translateAnimation5.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation5.setDuration(400L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(100L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation2.setDuration(100L);
        AlphaAnimation alphaAnimation3 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation3.setDuration(100L);
        new AlphaAnimation(1.0f, 0.0f).setDuration(100L);
        AlphaAnimation alphaAnimation4 = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation4.setDuration(100L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setDuration(400L);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        animationSet.setFillAfter(true);
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.setDuration(400L);
        animationSet2.addAnimation(translateAnimation2);
        animationSet2.setStartOffset(100L);
        animationSet2.addAnimation(alphaAnimation2);
        animationSet2.setFillAfter(true);
        AnimationSet animationSet3 = new AnimationSet(true);
        animationSet3.setDuration(400L);
        animationSet3.addAnimation(translateAnimation3);
        animationSet3.setStartOffset(200L);
        animationSet3.addAnimation(alphaAnimation3);
        animationSet3.setFillAfter(true);
        AnimationSet animationSet4 = new AnimationSet(true);
        animationSet4.setDuration(400L);
        animationSet4.addAnimation(translateAnimation5);
        animationSet4.setStartOffset(300L);
        animationSet4.addAnimation(alphaAnimation4);
        animationSet4.setFillAfter(true);
        animationSet4.setAnimationListener(new a());
        this.f4173C.startAnimation(animationSet4);
        this.f4174D.startAnimation(animationSet3);
        this.f4175E.startAnimation(animationSet2);
        this.f4176F.startAnimation(animationSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i2(View view) {
        startActivity(new Intent(this, (Class<?>) OnBoardingActivity.class));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j2(View view) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/watch?v=OMKtcX5ufjw")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k2(View view) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.riseupgames.com/proshot/android/")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l2(View view) {
        if (this.f4178H) {
            return;
        }
        this.f4178H = true;
        h2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m2() {
        this.f4172B.setVisibility(0);
        this.f4177G.setVisibility(0);
        n2();
    }

    private void n2() {
        this.f4173C.setTranslationY(T.y(60.0f));
        this.f4173C.animate().alpha(1.0f).translationY(0.0f).setDuration(400L);
        this.f4174D.setTranslationY(T.y(60.0f));
        this.f4174D.animate().alpha(1.0f).translationY(0.0f).setDuration(400L).setStartDelay(100L);
        this.f4175E.setTranslationY(T.y(60.0f));
        this.f4175E.animate().alpha(1.0f).translationY(0.0f).setDuration(400L).setStartDelay(200L);
        this.f4176F.setTranslationY(T.y(60.0f));
        this.f4176F.animate().alpha(1.0f).translationY(0.0f).setDuration(400L).setStartDelay(300L);
        this.f4177G.animate().alpha(1.0f).setStartDelay(500L).setDuration(400L).setInterpolator(new DecelerateInterpolator(2.0f));
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, q.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_help_page);
        this.f4172B = (LinearLayout) findViewById(R.id.buttonsContainer);
        this.f4173C = (LinearLayout) findViewById(R.id.iconContainer);
        this.f4174D = (Button) findViewById(R.id.tutorialButton);
        this.f4175E = (Button) findViewById(R.id.videoTutorialButton);
        this.f4176F = (Button) findViewById(R.id.userGuideButton);
        this.f4177G = (TextView) findViewById(R.id.doneButton);
        int i2 = C0286o.f5650q;
        C0286o.g(-1);
        Button button = this.f4174D;
        Context applicationContext = getApplicationContext();
        T.f fVar = T.f.UNSET;
        T.L1(button, applicationContext, fVar, false);
        T.L1(this.f4175E, getApplicationContext(), fVar, false);
        T.L1(this.f4176F, getApplicationContext(), fVar, false);
        C0286o.g(i2);
        Button button2 = this.f4174D;
        Typeface typeface = Typeface.MONOSPACE;
        button2.setTypeface(typeface);
        this.f4175E.setTypeface(typeface);
        this.f4176F.setTypeface(typeface);
        this.f4177G.setTypeface(typeface);
        this.f4174D.setOnClickListener(new View.OnClickListener() { // from class: o0.b0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5998a.i2(view);
            }
        });
        this.f4175E.setOnClickListener(new View.OnClickListener() { // from class: o0.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6001a.j2(view);
            }
        });
        this.f4176F.setOnClickListener(new View.OnClickListener() { // from class: o0.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6004a.k2(view);
            }
        });
        this.f4177G.setOnClickListener(new View.OnClickListener() { // from class: o0.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6007a.l2(view);
            }
        });
        this.f4177G.setAlpha(0.0f);
        this.f4173C.setAlpha(0.0f);
        this.f4174D.setAlpha(0.0f);
        this.f4175E.setAlpha(0.0f);
        this.f4176F.setAlpha(0.0f);
        this.f4172B.setVisibility(4);
        this.f4177G.setVisibility(4);
        new Handler().postDelayed(new Runnable() { // from class: o0.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6010a.m2();
            }
        }, 1000L);
        getWindow().setNavigationBarColor(Color.parseColor("#01000000"));
    }
}
