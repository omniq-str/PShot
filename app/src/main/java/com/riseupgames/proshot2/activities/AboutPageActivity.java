package com.riseupgames.proshot2.activities;

import B.D;
import B.L;
import B.Z;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.riseupgames.proshot2.R;
import java.util.Calendar;
import n0.C0286o;
import q0.T;
import t.AbstractC0630a;
import t.C0631b;

/* loaded from: classes.dex */
public class AboutPageActivity extends androidx.appcompat.app.c {

    /* renamed from: B, reason: collision with root package name */
    View f4114B;

    /* renamed from: C, reason: collision with root package name */
    ImageView f4115C;

    /* renamed from: D, reason: collision with root package name */
    ImageView f4116D;

    /* renamed from: E, reason: collision with root package name */
    ImageView f4117E;

    /* renamed from: F, reason: collision with root package name */
    ImageView f4118F;

    /* renamed from: G, reason: collision with root package name */
    Button f4119G;

    /* renamed from: H, reason: collision with root package name */
    Button f4120H;

    /* renamed from: I, reason: collision with root package name */
    Button f4121I;

    /* renamed from: J, reason: collision with root package name */
    Button f4122J;

    /* renamed from: K, reason: collision with root package name */
    TextView f4123K;

    /* renamed from: L, reason: collision with root package name */
    TextView f4124L;

    /* renamed from: M, reason: collision with root package name */
    TextView f4125M;

    /* renamed from: N, reason: collision with root package name */
    TextView f4126N;

    /* renamed from: O, reason: collision with root package name */
    TextView f4127O;

    /* renamed from: P, reason: collision with root package name */
    TextView f4128P;

    /* renamed from: Q, reason: collision with root package name */
    TextView f4129Q;

    /* renamed from: R, reason: collision with root package name */
    TextView f4130R;

    /* renamed from: S, reason: collision with root package name */
    TextView f4131S;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A2(View view) throws PackageManager.NameNotFoundException {
        try {
            getPackageManager().getPackageInfo("com.instagram.android", 0);
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://instagram.com/_u/riseupgames")));
        } catch (Exception unused) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.instagram.com/riseupgames")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B2(View view) {
        startActivity(Intent.createChooser(T.E(getApplicationContext()), ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C2(View view) {
        startActivity(new Intent(this, (Class<?>) OnBoardingActivity.class));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D2(View view) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://www.youtube.com/watch?v=OMKtcX5ufjw")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E2, reason: merged with bridge method [inline-methods] */
    public void q2() {
        getWindow().addFlags(1024);
        getWindow().setNavigationBarColor(Color.parseColor("#01000000"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r2(int i2) {
        new Handler().postDelayed(new Runnable() { // from class: o0.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f6006a.q2();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.riseupgames.com/proshot/android/")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.riseupgames.com/privacy/")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u2(View view) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=" + getApplicationContext().getPackageName())));
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v2(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Z w2(View view, Z z2) {
        C0631b c0631bF = z2.f(Z.m.d() | Z.m.a());
        int iY = (int) T.y(17.0f);
        view.setPadding(view.getPaddingLeft(), Math.max(c0631bF.f7427b, iY), view.getPaddingRight(), c0631bF.f7429d + iY);
        this.f4114B.setTranslationY(-r2);
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x2() {
        Button[] buttonArr = {this.f4119G, this.f4120H, this.f4121I, this.f4122J};
        for (int i2 = 0; i2 < 4; i2++) {
            buttonArr[i2].setTextSize(T.C(getApplicationContext().getResources().getDimension(R.dimen.defaultFontSize), getApplicationContext()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y2(View view) {
        try {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("fb://page/250828441773437")));
        } catch (Exception unused) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.facebook.com/proshotapp")));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z2(View view) throws PackageManager.NameNotFoundException {
        try {
            getPackageManager().getPackageInfo("com.twitter.android", 0);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setClassName("com.twitter.android", "com.twitter.android.ProfileActivity");
            intent.putExtra("user_id", 1337266442L);
            startActivity(intent);
        } catch (PackageManager.NameNotFoundException unused) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://www.twitter.com/riseupgames")));
        } catch (Exception unused2) {
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, q.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        Context applicationContext;
        super.onCreate(bundle);
        setContentView(R.layout.activity_about_page);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: o0.a
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i2) {
                this.f5994a.r2(i2);
            }
        });
        q2();
        this.f4114B = findViewById(R.id.topLine);
        this.f4115C = (ImageView) findViewById(R.id.fbIcon);
        this.f4116D = (ImageView) findViewById(R.id.twitterIcon);
        this.f4117E = (ImageView) findViewById(R.id.igIcon);
        this.f4118F = (ImageView) findViewById(R.id.emailIcon);
        this.f4119G = (Button) findViewById(R.id.tutorialButton);
        this.f4120H = (Button) findViewById(R.id.videoTutorialButton);
        this.f4121I = (Button) findViewById(R.id.userManualButton);
        this.f4122J = (Button) findViewById(R.id.privacyPolicyButton);
        this.f4123K = (TextView) findViewById(R.id.versionNumber);
        this.f4124L = (TextView) findViewById(R.id.numShotsTaken);
        this.f4125M = (TextView) findViewById(R.id.rateAppButton);
        this.f4126N = (TextView) findViewById(R.id.designAndProgrammingTitle);
        this.f4127O = (TextView) findViewById(R.id.localizationTitle);
        this.f4128P = (TextView) findViewById(R.id.specialThanksTitle);
        this.f4129Q = (TextView) findViewById(R.id.siteLinkText);
        this.f4130R = (TextView) findViewById(R.id.closeButton);
        this.f4131S = (TextView) findViewById(R.id.copyrightText);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.container);
        L.O(frameLayout, new D() { // from class: o0.i
            @Override // B.D
            public final B.Z a(View view, B.Z z2) {
                return this.f6019a.w2(view, z2);
            }
        });
        L.E(frameLayout);
        this.f4130R.setText(" X " + getResources().getString(R.string.close).toUpperCase() + " ");
        frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{T.r0(0.55f), T.r0(0.33f), T.r0(0.125f), T.r0(0.075f), T.r0(0.0275f), -16777216, -16777216}));
        this.f4114B.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{AbstractC0630a.j(C0286o.f5650q, 10), T.r0(0.7f), T.r0(0.8f), T.r0(1.0f), T.r0(0.8f), T.r0(0.7f), AbstractC0630a.j(C0286o.f5650q, 10)}));
        int i2 = C0286o.f5560B;
        int iArgb = Color.argb(127, Color.red(i2), Color.green(i2), Color.blue(i2));
        GradientDrawable gradientDrawable = (GradientDrawable) findViewById(R.id.logoBGCircle).getBackground();
        gradientDrawable.setStroke((int) C0286o.f5578K, iArgb);
        gradientDrawable.setColor(-16777216);
        GradientDrawable gradientDrawable2 = (GradientDrawable) findViewById(R.id.logoBG1).getBackground();
        gradientDrawable2.setStroke((int) C0286o.f5578K, iArgb);
        gradientDrawable2.setColor(-16777216);
        GradientDrawable gradientDrawable3 = (GradientDrawable) findViewById(R.id.logoBG2).getBackground();
        gradientDrawable3.setStroke((int) C0286o.f5578K, iArgb);
        gradientDrawable3.setColor(-16777216);
        int i3 = C0286o.f5650q;
        C0286o.g(-1);
        Button button = this.f4119G;
        Context applicationContext2 = getApplicationContext();
        T.f fVar = T.f.UNSET;
        T.L1(button, applicationContext2, fVar, false);
        T.L1(this.f4120H, getApplicationContext(), fVar, false);
        T.L1(this.f4121I, getApplicationContext(), fVar, false);
        T.L1(this.f4122J, getApplicationContext(), fVar, false);
        T.L1(this.f4118F, getApplicationContext(), T.f.SET, false);
        T.L1(this.f4130R, getApplicationContext(), fVar, false);
        T.L1(this.f4125M, getApplicationContext(), fVar, false);
        new Handler().post(new Runnable() { // from class: o0.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f6024a.x2();
            }
        });
        int color = Color.parseColor("#BDBDBE");
        this.f4126N.setTextColor(color);
        this.f4127O.setTextColor(color);
        this.f4128P.setTextColor(color);
        this.f4129Q.setLinkTextColor(color);
        TextView textView = this.f4126N;
        Typeface typeface = Typeface.MONOSPACE;
        textView.setTypeface(typeface);
        this.f4127O.setTypeface(typeface);
        this.f4128P.setTypeface(typeface);
        this.f4129Q.setTypeface(typeface);
        this.f4119G.setTypeface(typeface);
        this.f4120H.setTypeface(typeface);
        this.f4121I.setTypeface(typeface);
        this.f4122J.setTypeface(typeface);
        this.f4130R.setTypeface(typeface);
        this.f4125M.setTypeface(typeface);
        this.f4124L.setTypeface(typeface);
        int iE = C0286o.f5642m.e("USER_VALUE_NUM_SHOTS_TAKEN");
        this.f4124L.setText(" 📸 " + iE + " ");
        this.f4125M.setText(" ♥ " + getString(R.string.rate_proshot).toUpperCase() + " ");
        if (T.a0(getApplicationContext()).y < 1790) {
            this.f4125M.setVisibility(8);
            this.f4124L.setVisibility(8);
        }
        this.f4123K.setText("v" + T.b0(getApplicationContext()));
        this.f4131S.setText("Copyright © " + Calendar.getInstance().get(1) + " Rise Up Games");
        this.f4115C.setOnClickListener(new View.OnClickListener() { // from class: o0.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6028a.y2(view);
            }
        });
        this.f4116D.setOnClickListener(new View.OnClickListener() { // from class: o0.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException {
                this.f6031a.z2(view);
            }
        });
        this.f4117E.setOnClickListener(new View.OnClickListener() { // from class: o0.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException {
                this.f6035a.A2(view);
            }
        });
        this.f4118F.setOnClickListener(new View.OnClickListener() { // from class: o0.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6038a.B2(view);
            }
        });
        this.f4119G.setOnClickListener(new View.OnClickListener() { // from class: o0.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5997a.C2(view);
            }
        });
        this.f4120H.setOnClickListener(new View.OnClickListener() { // from class: o0.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6000a.D2(view);
            }
        });
        this.f4121I.setOnClickListener(new View.OnClickListener() { // from class: o0.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6003a.s2(view);
            }
        });
        this.f4122J.setOnClickListener(new View.OnClickListener() { // from class: o0.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6009a.t2(view);
            }
        });
        this.f4125M.setOnClickListener(new View.OnClickListener() { // from class: o0.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6012a.u2(view);
            }
        });
        this.f4130R.setOnClickListener(new View.OnClickListener() { // from class: o0.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6016a.v2(view);
            }
        });
        T.L1(this.f4130R, getApplicationContext(), T.f.UNSET_THEMED, false);
        this.f4130R.setTypeface(typeface);
        if (this.f4122J.getText().length() > 10 && (applicationContext = getApplicationContext()) != null) {
            this.f4122J.setTextSize(T.C(this.f4122J.getTextSize(), applicationContext) * 0.9f);
        }
        C0286o.g(i3);
        getWindow().setNavigationBarColor(Color.parseColor("#01000000"));
    }
}
