package com.riseupgames.proshot2.activities;

import B.D;
import B.L;
import B.Z;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.riseupgames.proshot2.R;
import n0.C0286o;
import q0.T;
import t.AbstractC0630a;
import t.C0631b;

/* loaded from: classes.dex */
public class SelectSaveLocationActivity extends androidx.appcompat.app.c {

    /* renamed from: K, reason: collision with root package name */
    public static boolean f4263K = false;

    /* renamed from: L, reason: collision with root package name */
    public static String f4264L = "IS_CALLED_FROM_ERROR";

    /* renamed from: B, reason: collision with root package name */
    RelativeLayout f4265B;

    /* renamed from: C, reason: collision with root package name */
    View f4266C;

    /* renamed from: D, reason: collision with root package name */
    Button f4267D;

    /* renamed from: E, reason: collision with root package name */
    TextView f4268E;

    /* renamed from: F, reason: collision with root package name */
    TextView f4269F;

    /* renamed from: G, reason: collision with root package name */
    ImageView f4270G;

    /* renamed from: H, reason: collision with root package name */
    ImageView f4271H;

    /* renamed from: I, reason: collision with root package name */
    LinearLayout f4272I;

    /* renamed from: J, reason: collision with root package name */
    private int f4273J = 500;

    private void i2() {
        this.f4269F.setScaleX(0.1f);
        this.f4269F.setScaleY(0.1f);
        this.f4269F.setAlpha(0.0f);
        this.f4270G.setScaleX(0.5f);
        this.f4270G.setScaleY(0.5f);
        this.f4270G.setAlpha(0.0f);
        this.f4271H.setScaleX(0.5f);
        this.f4271H.setScaleY(0.5f);
        this.f4271H.setAlpha(0.0f);
        this.f4269F.animate().setDuration(C0286o.f5606Y).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(this.f4273J).setInterpolator(new OvershootInterpolator(2.0f));
        this.f4270G.animate().setDuration(C0286o.f5606Y * 2).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(this.f4273J + (C0286o.f5606Y / 2));
        this.f4271H.animate().setDuration(C0286o.f5606Y * 2).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setStartDelay(this.f4273J + (C0286o.f5606Y / 2));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f4270G, "rotation", 0.0f, 360.0f);
        objectAnimatorOfFloat.setDuration(20000L);
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.start();
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f4271H, "rotation", 30.0f, 390.0f);
        objectAnimatorOfFloat2.setDuration(20000L);
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k2(int i2) {
        new Handler().postDelayed(new Runnable() { // from class: o0.E1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5927a.j2();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Z l2(View view, Z z2) {
        C0631b c0631bF = z2.f(Z.m.d() | Z.m.a());
        view.setPadding(view.getPaddingLeft(), (int) Math.max(T.y(70.0f), c0631bF.f7427b + ((int) T.y(35.0f))), view.getPaddingRight(), c0631bF.f7429d + ((int) T.y(17.0f)));
        this.f4266C.setTranslationY(-r1);
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m2(View view) {
        p2(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n2(View view) {
        p2(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o2() {
        this.f4272I.animate().setDuration(C0286o.f5606Y).alpha(1.0f).translationYBy(T.y(30.0f)).setInterpolator(new OvershootInterpolator(3.0f));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void p2(androidx.appcompat.app.c r4) {
        /*
            boolean r0 = com.riseupgames.proshot2.activities.SelectSaveLocationActivity.f4263K
            if (r0 == 0) goto L5
            return
        L5:
            android.content.Intent r0 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.OPEN_DOCUMENT_TREE"
            r0.<init>(r1)
            android.net.Uri r1 = q0.AbstractC0578o.l(r4)
            java.lang.String r2 = "android.provider.extra.INITIAL_URI"
            if (r1 == 0) goto L25
            G.a r3 = G.a.g(r4, r1)     // Catch: java.lang.Exception -> L24
            if (r3 == 0) goto L24
            boolean r3 = r3.d()     // Catch: java.lang.Exception -> L24
            if (r3 == 0) goto L24
            r0.putExtra(r2, r1)
            goto L25
        L24:
            r1 = 0
        L25:
            if (r1 != 0) goto L30
            java.lang.String r1 = "content://com.android.externalstorage.documents/document/primary:DCIM"
            android.net.Uri r1 = android.net.Uri.parse(r1)
            r0.putExtra(r2, r1)
        L30:
            r1 = 1
            com.riseupgames.proshot2.activities.SelectSaveLocationActivity.f4263K = r1
            r1 = 1439(0x59f, float:2.016E-42)
            r4.startActivityForResult(r0, r1)     // Catch: android.content.ActivityNotFoundException -> L39
            goto L52
        L39:
            r0.removeExtra(r2)
            r4.startActivityForResult(r0, r1)     // Catch: android.content.ActivityNotFoundException -> L40
            goto L52
        L40:
            java.lang.String r0 = "Intent.ACTION_OPEN_DOCUMENT_TREE\n\nUnable to select a save location because this OS does not support a file picker."
            r1 = 0
            java.lang.String r2 = "Error"
            q0.T$m r0 = q0.T.m.A2(r2, r0, r1)
            androidx.fragment.app.J r4 = r4.G1()
            java.lang.String r1 = "dialog"
            r0.x2(r4, r1)
        L52:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.riseupgames.proshot2.activities.SelectSaveLocationActivity.p2(androidx.appcompat.app.c):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q2, reason: merged with bridge method [inline-methods] */
    public void j2() {
        getWindow().addFlags(1026);
        getWindow().setNavigationBarColor(Color.parseColor("#01000000"));
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        Uri data;
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1439) {
            f4263K = false;
            if (i3 != -1 || (data = intent.getData()) == null) {
                return;
            }
            grantUriPermission(getPackageName(), data, 67);
            getContentResolver().takePersistableUriPermission(data, 3);
            C0286o.f5642m.n("USER_PREFS_CUSTOM_SAVE_LOCATION_URI", data.toString());
            C0286o.f5642m.i("USER_PREFS_SAVE_TO_CUSTOM_FOLDER", true);
            Intent intent2 = new Intent(this, (Class<?>) MainActivity.class);
            intent2.addFlags(67108864);
            startActivity(intent2);
            finish();
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, q.e, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_select_save_location_page);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: o0.z1
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i2) {
                this.f6084a.k2(i2);
            }
        });
        j2();
        if (C0286o.f5642m == null) {
            C0286o.h().j(getApplicationContext());
        }
        C0286o.f5642m.i("HAS_SHOWN_SELECT_SAVE_LOCATION_FOR_THE_FIRST_TIME", true);
        this.f4265B = (RelativeLayout) findViewById(R.id.container);
        this.f4266C = findViewById(R.id.topLine);
        this.f4267D = (Button) findViewById(R.id.selectButton);
        this.f4269F = (TextView) findViewById(R.id.saveIcon);
        this.f4270G = (ImageView) findViewById(R.id.saveIconShiny);
        this.f4271H = (ImageView) findViewById(R.id.saveIconShiny2);
        this.f4268E = (TextView) findViewById(R.id.instructionsText);
        this.f4272I = (LinearLayout) findViewById(R.id.errorMessageContainer);
        L.O(this.f4265B, new D() { // from class: o0.A1
            @Override // B.D
            public final B.Z a(View view, B.Z z2) {
                return this.f5911a.l2(view, z2);
            }
        });
        L.E(this.f4265B);
        this.f4265B.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{AbstractC0630a.j(-1, 128), AbstractC0630a.j(-1, 85), AbstractC0630a.j(-1, 25), AbstractC0630a.j(-1, 13), AbstractC0630a.j(-1, 7), -16777216, -16777216}));
        this.f4266C.setBackground(new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{AbstractC0630a.j(-1, 10), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 255), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 192), AbstractC0630a.j(-1, 10)}));
        this.f4267D.setOnClickListener(new View.OnClickListener() { // from class: o0.B1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5914a.m2(view);
            }
        });
        this.f4269F.setOnClickListener(new View.OnClickListener() { // from class: o0.C1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f5920a.n2(view);
            }
        });
        boolean booleanExtra = getIntent().getBooleanExtra(f4264L, false);
        this.f4272I.setVisibility(8);
        if (booleanExtra) {
            this.f4268E.setVisibility(8);
            this.f4272I.setVisibility(0);
            this.f4272I.setAlpha(0.0f);
            this.f4272I.setTranslationY(T.y(-30.0f));
            new Handler().postDelayed(new Runnable() { // from class: o0.D1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5924a.o2();
                }
            }, this.f4273J);
        }
        i2();
    }
}
