package com.riseupgames.proshot2.activities;

import B.D;
import B.L;
import B.Z;
import android.R;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.AbstractActivityC0157u;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC0152o;
import n0.C0286o;
import q0.T;
import r.AbstractC0588a;
import t.AbstractC0630a;
import t.C0631b;

/* loaded from: classes.dex */
public class PermissionsActivity extends androidx.appcompat.app.c {

    /* renamed from: B, reason: collision with root package name */
    RelativeLayout f4250B;

    /* renamed from: C, reason: collision with root package name */
    View f4251C;

    /* renamed from: D, reason: collision with root package name */
    LinearLayout f4252D;

    /* renamed from: E, reason: collision with root package name */
    LinearLayout f4253E;

    /* renamed from: F, reason: collision with root package name */
    TextView f4254F;

    /* renamed from: G, reason: collision with root package name */
    Button f4255G;

    /* renamed from: H, reason: collision with root package name */
    Button f4256H;

    /* renamed from: I, reason: collision with root package name */
    Button f4257I;

    /* renamed from: J, reason: collision with root package name */
    TextView f4258J;

    /* renamed from: K, reason: collision with root package name */
    Button f4259K;

    /* renamed from: L, reason: collision with root package name */
    FrameLayout f4260L;

    /* renamed from: M, reason: collision with root package name */
    LinearLayout f4261M;

    /* renamed from: N, reason: collision with root package name */
    boolean f4262N = false;

    public static class a extends DialogInterfaceOnCancelListenerC0152o {
        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z2(DialogInterface dialogInterface, int i2) {
            AbstractActivityC0157u abstractActivityC0157uK = K();
            if (abstractActivityC0157uK != null) {
                abstractActivityC0157uK.requestPermissions(C0286o.i(), 1);
            }
        }

        @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC0152o
        public Dialog s2(Bundle bundle) {
            return new AlertDialog.Builder(K(), R.style.Theme.DeviceDefault.Dialog.Alert).setMessage(com.riseupgames.proshot2.R.string.request_permission).setPositiveButton(q0(com.riseupgames.proshot2.R.string.retry), new DialogInterface.OnClickListener() { // from class: o0.y1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    this.f6081a.z2(dialogInterface, i2);
                }
            }).create();
        }
    }

    private void A2() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, T.y(60.0f), 0.0f);
        translateAnimation.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation.setDuration(400L);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0.0f, 0.0f, T.y(60.0f), 0.0f);
        translateAnimation2.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation2.setDuration(400L);
        TranslateAnimation translateAnimation3 = new TranslateAnimation(0.0f, 0.0f, T.y(60.0f), 0.0f);
        translateAnimation3.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation3.setDuration(400L);
        TranslateAnimation translateAnimation4 = new TranslateAnimation(0.0f, 0.0f, T.y(60.0f), 0.0f);
        translateAnimation4.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation4.setDuration(400L);
        TranslateAnimation translateAnimation5 = new TranslateAnimation(0.0f, 0.0f, T.y(60.0f), 0.0f);
        translateAnimation5.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation5.setDuration(400L);
        TranslateAnimation translateAnimation6 = new TranslateAnimation(0.0f, 0.0f, T.y(60.0f), 0.0f);
        translateAnimation6.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation6.setDuration(400L);
        TranslateAnimation translateAnimation7 = new TranslateAnimation(0.0f, 0.0f, T.y(60.0f), 0.0f);
        translateAnimation7.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation7.setDuration(400L);
        TranslateAnimation translateAnimation8 = new TranslateAnimation(0.0f, 0.0f, T.y(60.0f), 0.0f);
        translateAnimation8.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation8.setDuration(400L);
        AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation.setDuration(100L);
        AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation2.setDuration(100L);
        AlphaAnimation alphaAnimation3 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation3.setDuration(100L);
        AlphaAnimation alphaAnimation4 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation4.setDuration(100L);
        AlphaAnimation alphaAnimation5 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation5.setDuration(100L);
        AlphaAnimation alphaAnimation6 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation6.setDuration(100L);
        AlphaAnimation alphaAnimation7 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation7.setDuration(100L);
        AlphaAnimation alphaAnimation8 = new AlphaAnimation(0.0f, 1.0f);
        alphaAnimation8.setDuration(100L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setDuration(400L);
        animationSet.addAnimation(translateAnimation);
        animationSet.addAnimation(alphaAnimation);
        AnimationSet animationSet2 = new AnimationSet(true);
        animationSet2.setDuration(400L);
        animationSet2.addAnimation(translateAnimation2);
        animationSet2.setStartOffset(100L);
        animationSet2.addAnimation(alphaAnimation2);
        AnimationSet animationSet3 = new AnimationSet(true);
        animationSet3.setDuration(400L);
        animationSet3.addAnimation(translateAnimation3);
        animationSet3.setStartOffset(200L);
        animationSet3.addAnimation(alphaAnimation3);
        AnimationSet animationSet4 = new AnimationSet(true);
        animationSet4.setDuration(400L);
        animationSet4.addAnimation(translateAnimation4);
        animationSet4.setStartOffset(300L);
        animationSet4.addAnimation(alphaAnimation4);
        AnimationSet animationSet5 = new AnimationSet(true);
        animationSet5.setDuration(400L);
        animationSet5.addAnimation(translateAnimation5);
        animationSet5.setStartOffset(300L);
        animationSet5.addAnimation(alphaAnimation5);
        AnimationSet animationSet6 = new AnimationSet(true);
        animationSet6.setDuration(400L);
        animationSet6.addAnimation(translateAnimation6);
        animationSet6.setStartOffset(300L);
        animationSet6.addAnimation(alphaAnimation6);
        AnimationSet animationSet7 = new AnimationSet(true);
        animationSet7.setDuration(400L);
        animationSet7.addAnimation(translateAnimation7);
        animationSet7.setStartOffset(300L);
        animationSet7.addAnimation(alphaAnimation7);
        AnimationSet animationSet8 = new AnimationSet(true);
        animationSet8.setDuration(400L);
        animationSet8.addAnimation(translateAnimation8);
        animationSet8.setStartOffset(300L);
        animationSet8.addAnimation(alphaAnimation8);
        this.f4253E.startAnimation(animationSet);
        this.f4254F.startAnimation(animationSet2);
        this.f4255G.startAnimation(animationSet3);
        this.f4256H.startAnimation(animationSet4);
        this.f4257I.startAnimation(animationSet5);
        this.f4258J.startAnimation(animationSet6);
        this.f4259K.startAnimation(animationSet7);
    }

    private void B2() {
        if (checkSelfPermission(C0286o.f5619d[0]) == 0) {
            T.L1(this.f4255G, getApplicationContext(), T.f.SET, false);
            this.f4255G.setText("✓ " + getString(com.riseupgames.proshot2.R.string.camera));
        } else {
            T.L1(this.f4255G, getApplicationContext(), T.f.UNSET, false);
            this.f4255G.setText(getString(com.riseupgames.proshot2.R.string.camera));
        }
        if (checkSelfPermission(C0286o.f5622e[0]) == 0) {
            T.L1(this.f4257I, getApplicationContext(), T.f.SET, false);
            this.f4257I.setText("✓ " + getString(com.riseupgames.proshot2.R.string.microphone));
        } else {
            T.L1(this.f4257I, getApplicationContext(), T.f.UNSET, false);
            this.f4257I.setText(getString(com.riseupgames.proshot2.R.string.microphone));
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            String[] strArr = C0286o.f5631h;
            if (checkSelfPermission(strArr[0]) == 0 && checkSelfPermission(strArr[1]) == 0) {
                T.L1(this.f4256H, getApplicationContext(), T.f.SET, false);
                this.f4256H.setText("✓ " + getString(com.riseupgames.proshot2.R.string.photos));
            } else {
                T.L1(this.f4256H, getApplicationContext(), T.f.UNSET, false);
                this.f4256H.setText(getString(com.riseupgames.proshot2.R.string.photos));
            }
        } else if (i2 >= 30) {
            if (checkSelfPermission(C0286o.f5628g[0]) == 0) {
                T.L1(this.f4256H, getApplicationContext(), T.f.SET, false);
                this.f4256H.setText("✓ " + getString(com.riseupgames.proshot2.R.string.photos));
            } else {
                T.L1(this.f4256H, getApplicationContext(), T.f.UNSET, false);
                this.f4256H.setText(getString(com.riseupgames.proshot2.R.string.photos));
            }
        } else if (checkSelfPermission(C0286o.f5634i[0]) == 0) {
            T.L1(this.f4256H, getApplicationContext(), T.f.SET, false);
            this.f4256H.setText("✓ " + getString(com.riseupgames.proshot2.R.string.photos));
        } else {
            T.L1(this.f4256H, getApplicationContext(), T.f.UNSET, false);
            this.f4256H.setText(getString(com.riseupgames.proshot2.R.string.photos));
        }
        if (checkSelfPermission(C0286o.f5636j[0]) == 0) {
            T.L1(this.f4259K, getApplicationContext(), T.f.SET, false);
            this.f4259K.setText("✓ " + getString(com.riseupgames.proshot2.R.string.location));
        } else {
            T.L1(this.f4259K, getApplicationContext(), T.f.UNSET, false);
            this.f4259K.setText(getString(com.riseupgames.proshot2.R.string.location));
        }
        Button button = this.f4255G;
        Typeface typeface = Typeface.MONOSPACE;
        button.setTypeface(typeface);
        this.f4256H.setTypeface(typeface);
        this.f4257I.setTypeface(typeface);
        this.f4259K.setTypeface(typeface);
        ((Button) this.f4260L.getChildAt(0)).setTypeface(typeface);
        ((Button) this.f4260L.getChildAt(0)).setText(getString(com.riseupgames.proshot2.R.string.next));
    }

    public static boolean m2(String[] strArr, Context context) {
        for (String str : strArr) {
            if (AbstractC0588a.a(context, str) != 0 && ((str != "android.permission.READ_MEDIA_IMAGES" && str != "android.permission.READ_MEDIA_VIDEO") || AbstractC0588a.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o2(int i2) {
        new Handler().postDelayed(new Runnable() { // from class: o0.x1
            @Override // java.lang.Runnable
            public final void run() {
                this.f6078a.n2();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Z p2(View view, Z z2) {
        C0631b c0631bF = z2.f(Z.m.d() | Z.m.a());
        view.setPadding(view.getPaddingLeft(), (int) Math.max(T.y(70.0f), c0631bF.f7427b + ((int) T.y(35.0f))), view.getPaddingRight(), c0631bF.f7429d + ((int) T.y(17.0f)));
        this.f4251C.setTranslationY(-r1);
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q2(View view) {
        String[] strArr = C0286o.f5619d;
        if (checkSelfPermission(strArr[0]) == -1) {
            if (z2(strArr)) {
                new a().x2(G1(), "dialog");
            } else {
                requestPermissions(strArr, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r2(View view) {
        String[] strArr = C0286o.f5622e;
        if (checkSelfPermission(strArr[0]) == -1) {
            if (z2(strArr)) {
                new a().x2(G1(), "dialog");
            } else {
                requestPermissions(strArr, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s2(View view) {
        String[] strArr = C0286o.f5634i;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            strArr = C0286o.f5631h;
        } else if (i2 >= 30) {
            strArr = C0286o.f5628g;
        }
        if (checkSelfPermission(strArr[0]) == -1 || (strArr.length > 1 && checkSelfPermission(strArr[1]) == -1)) {
            if (z2(strArr)) {
                new a().x2(G1(), "dialog");
            } else {
                requestPermissions(strArr, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t2(View view) {
        String[] strArr = C0286o.f5636j;
        if (checkSelfPermission(strArr[0]) == -1) {
            requestPermissions(strArr, 22);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u2(int i2) {
        if (isTaskRoot()) {
            C0286o.g(i2);
            if (C0286o.f5642m.b("SHOWN_USER_ONBOARDING")) {
                Intent intent = new Intent(getApplicationContext(), (Class<?>) MainActivity.class);
                intent.addFlags(67108864);
                startActivity(intent);
            } else {
                Intent intent2 = new Intent(getApplicationContext(), (Class<?>) OnBoardingActivity.class);
                intent2.addFlags(67108864);
                startActivity(intent2);
            }
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v2(final int i2, View view) {
        boolean z2 = false;
        for (int i3 = 0; i3 < C0286o.i().length; i3++) {
            if (checkSelfPermission(C0286o.i()[i3]) == 0) {
                z2 = true;
            }
        }
        if (!z2 || this.f4262N) {
            return;
        }
        this.f4262N = true;
        this.f4250B.animate().alpha(0.0f).scaleX(1.1f).scaleY(1.1f).setDuration(C0286o.f5602W).setDuration(C0286o.f5606Y).setInterpolator(new DecelerateInterpolator(2.0f)).withEndAction(new Runnable() { // from class: o0.w1
            @Override // java.lang.Runnable
            public final void run() {
                this.f6074a.u2(i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w2() {
        this.f4252D.setVisibility(0);
        A2();
        B2();
    }

    public static void x2(AbstractActivityC0157u abstractActivityC0157u) {
        abstractActivityC0157u.requestPermissions(C0286o.f5636j, 22);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y2, reason: merged with bridge method [inline-methods] */
    public void n2() {
        getWindow().addFlags(1026);
        getWindow().setNavigationBarColor(-16777216);
    }

    private boolean z2(String[] strArr) {
        for (String str : strArr) {
            if (shouldShowRequestPermissionRationale(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, q.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C0286o.f5578K = T.z(1.0f, getApplicationContext());
        C0286o.h().j(this);
        final int i2 = C0286o.f5650q;
        C0286o.g(-1);
        if (m2(C0286o.i(), this)) {
            C0286o.f5642m.i("HAS_SHOWN_THANK_YOU_MESSAGE", true);
            C0286o.g(i2);
            Intent intent = new Intent(this, (Class<?>) MainActivity.class);
            if (!C0286o.f5642m.b("SHOWN_USER_ONBOARDING")) {
                intent = new Intent(this, (Class<?>) OnBoardingActivity.class);
            }
            intent.addFlags(67108864);
            startActivity(intent);
            finish();
            return;
        }
        if (!C0286o.f5642m.b("SHOWN_USER_ONBOARDING") && !C0286o.f5642m.b("HAS_SHOWN_THANK_YOU_MESSAGE")) {
            C0286o.g(i2);
            Intent intent2 = new Intent(this, (Class<?>) SpecialMessageActivity.class);
            intent2.addFlags(67108864);
            startActivity(intent2);
            finish();
            return;
        }
        setContentView(com.riseupgames.proshot2.R.layout.activity_permissions_page);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: o0.o1
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i3) {
                this.f6047a.o2(i3);
            }
        });
        n2();
        this.f4250B = (RelativeLayout) findViewById(com.riseupgames.proshot2.R.id.container);
        this.f4251C = findViewById(com.riseupgames.proshot2.R.id.topLine);
        this.f4252D = (LinearLayout) findViewById(com.riseupgames.proshot2.R.id.buttonsContainer);
        this.f4253E = (LinearLayout) findViewById(com.riseupgames.proshot2.R.id.iconContainer);
        this.f4254F = (TextView) findViewById(com.riseupgames.proshot2.R.id.requiredPermissionsText);
        this.f4255G = (Button) findViewById(com.riseupgames.proshot2.R.id.cameraButton);
        this.f4256H = (Button) findViewById(com.riseupgames.proshot2.R.id.photosButton);
        this.f4257I = (Button) findViewById(com.riseupgames.proshot2.R.id.microphoneButton);
        this.f4258J = (TextView) findViewById(com.riseupgames.proshot2.R.id.optionalPermissionsText);
        this.f4259K = (Button) findViewById(com.riseupgames.proshot2.R.id.locationButton);
        this.f4260L = (FrameLayout) findViewById(com.riseupgames.proshot2.R.id.nextButton);
        this.f4261M = (LinearLayout) findViewById(com.riseupgames.proshot2.R.id.thankYouAndNextContainer);
        L.O(this.f4250B, new D() { // from class: o0.p1
            @Override // B.D
            public final B.Z a(View view, B.Z z2) {
                return this.f6051a.p2(view, z2);
            }
        });
        L.E(this.f4250B);
        this.f4261M.setAlpha(0.0f);
        this.f4260L.setEnabled(false);
        this.f4250B.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{AbstractC0630a.j(-1, 128), AbstractC0630a.j(-1, 85), AbstractC0630a.j(-1, 25), AbstractC0630a.j(-1, 13), AbstractC0630a.j(-1, 7), -16777216, -16777216}));
        this.f4251C.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{AbstractC0630a.j(-1, 10), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 255), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 10)}));
        this.f4255G.setOnClickListener(new View.OnClickListener() { // from class: o0.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6054a.q2(view);
            }
        });
        this.f4257I.setOnClickListener(new View.OnClickListener() { // from class: o0.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6057a.r2(view);
            }
        });
        this.f4256H.setOnClickListener(new View.OnClickListener() { // from class: o0.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6061a.s2(view);
            }
        });
        this.f4259K.setOnClickListener(new View.OnClickListener() { // from class: o0.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6064a.t2(view);
            }
        });
        this.f4260L.setOnClickListener(new View.OnClickListener() { // from class: o0.u1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6067a.v2(i2, view);
            }
        });
        getWindow().setNavigationBarColor(Color.parseColor("#01000000"));
        this.f4252D.setVisibility(4);
        new Handler().postDelayed(new Runnable() { // from class: o0.v1
            @Override // java.lang.Runnable
            public final void run() {
                this.f6071a.w2();
            }
        }, 1000L);
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        if (i2 != 1) {
            if (i2 != 22) {
                super.onRequestPermissionsResult(i2, strArr, iArr);
            } else if (iArr.length == C0286o.f5636j.length) {
                C0286o.f5642m.i("USER_PREFS_USE_LOCATION", iArr[0] == 0);
            }
        }
        B2();
        boolean z2 = true;
        for (int i3 = 0; i3 < C0286o.i().length; i3++) {
            if (checkSelfPermission(C0286o.i()[i3]) == -1) {
                z2 = false;
            }
        }
        if (z2) {
            this.f4261M.animate().alpha(1.0f).setDuration(C0286o.f5602W);
            this.f4260L.setEnabled(true);
        }
    }
}
