package com.riseupgames.proshot2.activities;

import B.D;
import B.L;
import B.Z;
import a0.AbstractC0102d;
import a0.InterfaceC0100b;
import android.app.ActionBar;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.PointF;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.TotalCaptureResult;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.renderscript.RenderScript;
import android.util.DisplayMetrics;
import android.util.Size;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.activity.o;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.J;
import androidx.fragment.app.Q;
import androidx.viewpager.widget.ViewPager;
import b0.AbstractC0170b;
import b0.AbstractC0172d;
import b0.InterfaceC0171c;
import com.riseupgames.proshot2.ProShotViewPager;
import com.riseupgames.proshot2.R;
import com.riseupgames.proshot2.ViewHistogram;
import com.riseupgames.proshot2.activities.MainActivity;
import java.util.Date;
import java.util.concurrent.Executors;
import n0.C0280i;
import n0.C0286o;
import n0.S;
import p0.C0389b0;
import p0.C0533x1;
import p0.M5;
import p0.x5;
import q0.AbstractC0578o;
import q0.C0569f;
import q0.F;
import q0.T;
import t.C0631b;

/* loaded from: classes.dex */
public class MainActivity extends androidx.appcompat.app.c implements x5.J, C0533x1.f, SensorEventListener, ProShotViewPager.b, C0280i.a, C0389b0.r, S.b {

    /* renamed from: B, reason: collision with root package name */
    x5 f4180B;

    /* renamed from: C, reason: collision with root package name */
    Handler f4181C;

    /* renamed from: E, reason: collision with root package name */
    F f4183E;

    /* renamed from: F, reason: collision with root package name */
    private ProShotViewPager f4184F;

    /* renamed from: G, reason: collision with root package name */
    private g f4185G;

    /* renamed from: H, reason: collision with root package name */
    private int f4186H;

    /* renamed from: J, reason: collision with root package name */
    private SensorManager f4188J;

    /* renamed from: K, reason: collision with root package name */
    private Sensor f4189K;

    /* renamed from: N, reason: collision with root package name */
    private float f4192N;

    /* renamed from: O, reason: collision with root package name */
    private float f4193O;

    /* renamed from: P, reason: collision with root package name */
    private float f4194P;

    /* renamed from: Q, reason: collision with root package name */
    private ScaleGestureDetector f4195Q;

    /* renamed from: a0, reason: collision with root package name */
    private BroadcastReceiver f4205a0;

    /* renamed from: c0, reason: collision with root package name */
    LocationManager f4207c0;

    /* renamed from: d0, reason: collision with root package name */
    LocationListener f4208d0;

    /* renamed from: g0, reason: collision with root package name */
    OrientationEventListener f4211g0;

    /* renamed from: l0, reason: collision with root package name */
    FrameLayout f4216l0;

    /* renamed from: s0, reason: collision with root package name */
    int f4223s0;

    /* renamed from: t0, reason: collision with root package name */
    float f4224t0;

    /* renamed from: D, reason: collision with root package name */
    boolean f4182D = true;

    /* renamed from: I, reason: collision with root package name */
    private int f4187I = 0;

    /* renamed from: L, reason: collision with root package name */
    private boolean f4190L = false;

    /* renamed from: M, reason: collision with root package name */
    private int f4191M = 200000;

    /* renamed from: R, reason: collision with root package name */
    private boolean f4196R = false;

    /* renamed from: S, reason: collision with root package name */
    private boolean f4197S = false;

    /* renamed from: T, reason: collision with root package name */
    private float f4198T = 0.0f;

    /* renamed from: U, reason: collision with root package name */
    private float f4199U = 0.0f;

    /* renamed from: V, reason: collision with root package name */
    private float f4200V = 0.0f;

    /* renamed from: W, reason: collision with root package name */
    private float f4201W = 0.0f;

    /* renamed from: X, reason: collision with root package name */
    private float f4202X = 0.0f;

    /* renamed from: Y, reason: collision with root package name */
    private float f4203Y = 0.0f;

    /* renamed from: Z, reason: collision with root package name */
    private boolean f4204Z = false;

    /* renamed from: b0, reason: collision with root package name */
    private int f4206b0 = 1;

    /* renamed from: e0, reason: collision with root package name */
    int f4209e0 = -1;

    /* renamed from: f0, reason: collision with root package name */
    boolean f4210f0 = false;

    /* renamed from: h0, reason: collision with root package name */
    boolean f4212h0 = false;

    /* renamed from: i0, reason: collision with root package name */
    int f4213i0 = 0;

    /* renamed from: j0, reason: collision with root package name */
    boolean f4214j0 = false;

    /* renamed from: k0, reason: collision with root package name */
    int f4215k0 = 0;

    /* renamed from: m0, reason: collision with root package name */
    int f4217m0 = 1;

    /* renamed from: n0, reason: collision with root package name */
    Handler f4218n0 = new Handler();

    /* renamed from: o0, reason: collision with root package name */
    private float f4219o0 = 2.8f;

    /* renamed from: p0, reason: collision with root package name */
    boolean f4220p0 = false;

    /* renamed from: q0, reason: collision with root package name */
    boolean f4221q0 = false;

    /* renamed from: r0, reason: collision with root package name */
    boolean f4222r0 = false;

    /* renamed from: u0, reason: collision with root package name */
    boolean f4225u0 = false;

    /* renamed from: v0, reason: collision with root package name */
    boolean f4226v0 = false;

    /* renamed from: w0, reason: collision with root package name */
    boolean f4227w0 = true;

    /* renamed from: x0, reason: collision with root package name */
    float f4228x0 = 0.0f;

    /* renamed from: y0, reason: collision with root package name */
    private boolean f4229y0 = false;

    /* renamed from: z0, reason: collision with root package name */
    boolean f4230z0 = false;

    class a extends OrientationEventListener {
        a(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i2) {
            MainActivity mainActivity = MainActivity.this;
            mainActivity.f4212h0 = true;
            mainActivity.f4213i0 = i2;
            if (i2 > 225 && i2 < 315) {
                if (mainActivity.f4206b0 == 8) {
                    MainActivity.this.C3(2, 1, true);
                    C0389b0 c0389b0G3 = MainActivity.this.G3();
                    if (c0389b0G3 != null) {
                        c0389b0G3.d6(0, 0);
                        return;
                    }
                    return;
                }
                return;
            }
            if (i2 <= 45 || i2 >= 135 || mainActivity.f4206b0 != 0) {
                return;
            }
            MainActivity.this.C3(2, 1, true);
            C0389b0 c0389b0G32 = MainActivity.this.G3();
            if (c0389b0G32 != null) {
                c0389b0G32.d6(0, 0);
            }
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            MainActivity.this.O4();
        }
    }

    class c implements ViewPager.i {
        c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void i(AbstractC0102d abstractC0102d) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void j(InterfaceC0171c interfaceC0171c, AbstractC0102d abstractC0102d) {
            if (abstractC0102d.f()) {
                interfaceC0171c.a(MainActivity.this, (AbstractC0170b) abstractC0102d.c()).a(new InterfaceC0100b() { // from class: com.riseupgames.proshot2.activities.f
                    @Override // a0.InterfaceC0100b
                    public final void a(AbstractC0102d abstractC0102d2) {
                        MainActivity.c.i(abstractC0102d2);
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void k(C0389b0 c0389b0) {
            if (c0389b0 != null) {
                try {
                    c0389b0.g6();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void l(C0389b0 c0389b0) throws CameraAccessException {
            if (c0389b0 != null) {
                c0389b0.X5();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void m(C0389b0 c0389b0) {
            if (c0389b0 != null) {
                try {
                    c0389b0.U5();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void a(int i2, float f2, int i3) {
            MainActivity mainActivity;
            x5 x5Var;
            MainActivity.this.X4(i2, true);
            if (i2 < C0280i.j() - 1) {
                if (i2 == C0280i.j() - 2) {
                    MainActivity.this.f4216l0.setVisibility(0);
                    MainActivity.this.T4(f2);
                } else {
                    MainActivity.this.f4216l0.setVisibility(8);
                }
                MainActivity.this.f4185G.C(f2, i2);
                if (MainActivity.this.f4187I != C0280i.j() - 2 || f2 <= 0.0f || f2 >= 0.5d || (x5Var = (mainActivity = MainActivity.this).f4180B) == null || !mainActivity.f4226v0 || x5Var.v7) {
                    return;
                }
                mainActivity.C3(mainActivity.getResources().getConfiguration().orientation, 1, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void b(int i2) {
            MainActivity.this.f4186H = i2;
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public void c(int i2) throws Resources.NotFoundException {
            int i3;
            final C0389b0 c0389b0G3;
            boolean z2 = C0286o.f5574I == 1 && T.Z0().getWidth() >= 7680 && T.Z0().getHeight() >= 4320;
            if (i2 == C0280i.j() - 1) {
                MainActivity.this.d();
                MainActivity.this.I("");
                if (MainActivity.this.f4187I == C0280i.j() - 2) {
                    try {
                        i3 = MainActivity.this.getApplicationContext().getPackageManager().getPackageInfo(MainActivity.this.getApplicationContext().getPackageName(), 0).versionCode;
                    } catch (Exception unused) {
                        i3 = 999999;
                    }
                    int iE = C0286o.f5642m.e("NUM_TIMES_APP_RUN");
                    long time = new Date().getTime() - C0286o.f5608Z.getTime();
                    if (iE > 2 && time > 30000 && i3 > C0286o.f5642m.e("BUILD_CODE_AT_LAST_REVIEW_PROMPT")) {
                        C0286o.f5642m.l("BUILD_CODE_AT_LAST_REVIEW_PROMPT", i3);
                        final InterfaceC0171c interfaceC0171cA = AbstractC0172d.a(MainActivity.this.getApplicationContext());
                        interfaceC0171cA.b().a(new InterfaceC0100b() { // from class: com.riseupgames.proshot2.activities.b
                            @Override // a0.InterfaceC0100b
                            public final void a(AbstractC0102d abstractC0102d) {
                                this.f4289a.j(interfaceC0171cA, abstractC0102d);
                            }
                        });
                    }
                }
                if (z2 && (c0389b0G3 = MainActivity.this.G3()) != null) {
                    Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.riseupgames.proshot2.activities.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            MainActivity.c.k(c0389b0G3);
                        }
                    });
                }
            } else if (i2 == C0280i.j() - 2 && z2) {
                final C0389b0 c0389b0G32 = MainActivity.this.G3();
                if (c0389b0G32 != null) {
                    Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.riseupgames.proshot2.activities.d
                        @Override // java.lang.Runnable
                        public final void run() throws CameraAccessException {
                            MainActivity.c.l(c0389b0G32);
                        }
                    });
                }
            } else {
                int iJ = C0280i.j();
                MainActivity mainActivity = MainActivity.this;
                if (i2 == (iJ - mainActivity.f4217m0) - 1) {
                    final C0389b0 c0389b0G33 = mainActivity.G3();
                    if (c0389b0G33 != null) {
                        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.riseupgames.proshot2.activities.e
                            @Override // java.lang.Runnable
                            public final void run() {
                                MainActivity.c.m(c0389b0G33);
                            }
                        });
                    }
                } else {
                    int iJ2 = C0280i.j();
                    MainActivity mainActivity2 = MainActivity.this;
                    if (i2 < (iJ2 - mainActivity2.f4217m0) - 1) {
                        mainActivity2.f4180B = null;
                    }
                }
            }
            MainActivity.this.X4(i2, false);
            MainActivity.this.k4();
            MainActivity.this.f4187I = i2;
            MainActivity.this.Y4();
            MainActivity.this.W4();
        }
    }

    class d implements ScaleGestureDetector.OnScaleGestureListener {
        d() {
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
            MainActivity.this.f4198T = scaleGestureDetector.getCurrentSpan();
            MainActivity.this.f4199U = scaleGestureDetector.getCurrentSpanX();
            MainActivity.this.f4200V = scaleGestureDetector.getCurrentSpanY();
            return true;
        }

        @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
            MainActivity mainActivity = MainActivity.this;
            if (mainActivity.f4180B != null && mainActivity.f4196R) {
                MainActivity.this.f4197S = true;
            }
            MainActivity.this.f4201W = scaleGestureDetector.getCurrentSpan();
            MainActivity.this.f4202X = scaleGestureDetector.getCurrentSpanX();
            MainActivity.this.f4203Y = scaleGestureDetector.getCurrentSpanY();
        }
    }

    class e extends o {
        e(boolean z2) {
            super(z2);
        }

        @Override // androidx.activity.o
        public void d() throws Resources.NotFoundException {
            boolean z2 = true;
            if (!MainActivity.this.n()) {
                MainActivity.this.f4184F.J(C0280i.j() - 1, true);
                return;
            }
            x5 x5Var = MainActivity.this.f4180B;
            boolean zH7 = x5Var != null ? x5Var.h7() : false;
            if (C0286o.f5595S0) {
                MainActivity.this.f4180B.q7();
            } else {
                z2 = zH7;
            }
            if (z2) {
                return;
            }
            MainActivity.this.finish();
        }
    }

    class f implements LocationListener {
        f() {
        }

        @Override // android.location.LocationListener
        public void onLocationChanged(Location location) {
        }

        @Override // android.location.LocationListener
        public void onProviderDisabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onProviderEnabled(String str) {
        }

        @Override // android.location.LocationListener
        public void onStatusChanged(String str, int i2, Bundle bundle) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class g extends Q {

        /* renamed from: j, reason: collision with root package name */
        private Fragment f4237j;

        public g(J j2) {
            super(j2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x() {
            MainActivity.this.N4(new A.a() { // from class: com.riseupgames.proshot2.activities.i
                @Override // A.a
                public final void a(Object obj) {
                    ((C0533x1) obj).h4();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(float f2, int i2, C0533x1 c0533x1) {
            c0533x1.E4(f2, i2, MainActivity.this.f4187I, MainActivity.this.f4184F.f4071o0);
        }

        public void A() {
            MainActivity.this.runOnUiThread(new Runnable() { // from class: com.riseupgames.proshot2.activities.g
                @Override // java.lang.Runnable
                public final void run() {
                    this.f4294a.x();
                }
            });
        }

        public void B(final int i2) {
            MainActivity.this.N4(new A.a() { // from class: com.riseupgames.proshot2.activities.h
                @Override // A.a
                public final void a(Object obj) {
                    ((C0533x1) obj).D4(i2, true);
                }
            });
        }

        public void C(final float f2, final int i2) {
            MainActivity.this.N4(new A.a() { // from class: com.riseupgames.proshot2.activities.j
                @Override // A.a
                public final void a(Object obj) {
                    this.f4296a.z(f2, i2, (C0533x1) obj);
                }
            });
        }

        @Override // androidx.viewpager.widget.a
        public int d() {
            return C0280i.j();
        }

        @Override // androidx.fragment.app.Q, androidx.viewpager.widget.a
        public void l(ViewGroup viewGroup, int i2, Object obj) {
            if (v() != obj) {
                this.f4237j = (Fragment) obj;
            }
            super.l(viewGroup, i2, obj);
        }

        @Override // androidx.fragment.app.Q
        public Fragment p(int i2) {
            M5 c0533x1;
            if (i2 == C0280i.j() - 1) {
                MainActivity.this.f4180B = new x5();
                c0533x1 = MainActivity.this.f4180B;
            } else {
                c0533x1 = new C0533x1();
            }
            c0533x1.l2(i2);
            return c0533x1;
        }

        public Fragment v() {
            return this.f4237j;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A4() {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.m7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B4() {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.m7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C3(final int i2, final int i3, final boolean z2) {
        if (C0286o.f5642m.b("ROTATION_LOCK")) {
            this.f4206b0 = C0286o.f5642m.e("ROTATION_LOCK_ORIENTATON");
        } else {
            this.f4206b0 = 1;
        }
        if (i2 == 2) {
            if (this.f4212h0) {
                if (C0286o.f5642m.e("ROTATION_LOCK_ORIENTATON") >= 0) {
                    int i4 = this.f4213i0;
                    if (i4 > 225 && i4 < 315) {
                        this.f4206b0 = 0;
                    } else if (i4 > 45 && i4 < 135) {
                        this.f4206b0 = 8;
                    }
                } else if (this.f4213i0 > 180) {
                    this.f4206b0 = 0;
                } else {
                    this.f4206b0 = 8;
                }
            } else if (!this.f4210f0) {
                this.f4206b0 = 0;
                if (i3 < 100) {
                    this.f4181C.post(new Runnable() { // from class: o0.C0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f5916a.M3(i2, i3, z2);
                        }
                    });
                    return;
                }
            } else if (this.f4192N > 0.0f) {
                this.f4206b0 = 0;
            } else {
                this.f4206b0 = 8;
            }
        } else if (i2 == 0) {
            this.f4206b0 = 1;
        }
        Point pointQ0 = T.Q0(this);
        int i5 = pointQ0.x;
        int i6 = pointQ0.y;
        x5 x5Var = this.f4180B;
        if (x5Var != null && x5Var.U6()) {
            this.f4180B.Kd(i5, i6, this.f4206b0);
            int i7 = this.f4206b0;
            if (i7 == 0) {
                this.f4180B.Hd();
            } else if (i7 == 8) {
                this.f4180B.vb();
            } else {
                this.f4180B.Id();
            }
            this.f4180B.wd(z2);
            this.f4181C.post(new Runnable() { // from class: o0.N0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5965a.L3();
                }
            });
            C0389b0 c0389b0G3 = G3();
            if (c0389b0G3 != null) {
                c0389b0G3.W5();
                j1(c0389b0G3.M4(), false);
            }
            this.f4180B.pd();
        }
        g gVar = this.f4185G;
        if (gVar != null && i3 < 2) {
            gVar.B(this.f4206b0);
        }
        T4(1.0f);
        S4();
    }

    private void D3(final float[] fArr) {
        runOnUiThread(new Runnable() { // from class: o0.g0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6013a.O3(fArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D4() throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.Yd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E4() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.m();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void F3(android.view.MotionEvent r9, android.graphics.Point r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.riseupgames.proshot2.activities.MainActivity.F3(android.view.MotionEvent, android.graphics.Point, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F4() {
        i(C0286o.f5642m.e("ROTATION_LOCK_ORIENTATON"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C0389b0 G3() {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            return (C0389b0) x5Var.P().m0("ViewfinderFragmentTag");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G4() {
        Configuration configuration = new Configuration();
        int i2 = this.f4206b0;
        if (i2 == 0 || i2 == 8) {
            configuration.orientation = 2;
        } else {
            configuration.orientation = 1;
        }
        C3(configuration.orientation, 1, false);
    }

    private void H1() throws Resources.NotFoundException {
        g gVar = new g(G1());
        this.f4185G = gVar;
        this.f4184F.setAdapter(gVar);
        this.f4215k0 = this.f4185G.d();
        C0280i.l().r(this);
    }

    private void H3() {
        String action = getIntent().getAction();
        if (action == null || !(action.equals("android.media.action.IMAGE_CAPTURE_SECURE") || action.equals("android.media.action.STILL_IMAGE_CAMERA_SECURE"))) {
            C0286o.f5588P = false;
        } else {
            C0286o.f5588P = true;
            this.f4229y0 = true;
        }
        if (action == null || !action.equals("android.media.action.STILL_IMAGE_CAMERA")) {
            return;
        }
        this.f4229y0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H4(T.i iVar) {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.ee(iVar);
    }

    private boolean I3() {
        try {
            G.a aVarG = G.a.g(this, AbstractC0578o.l(this));
            if (aVarG != null) {
                return aVarG.d();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I4(TotalCaptureResult totalCaptureResult, CameraCharacteristics cameraCharacteristics, long j2) throws Resources.NotFoundException {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.ue(totalCaptureResult, cameraCharacteristics, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J3() {
        T4(1.0f);
        this.f4181C.postDelayed(new Runnable() { // from class: o0.Q0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5975a.N3();
            }
        }, 250L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J4(long j2) {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.Fe(j2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K3() {
        T4(1.0f);
        this.f4181C.post(new Runnable() { // from class: o0.v0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6070a.J3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K4() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L3() {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.Y9();
            this.f4180B.pd();
            T4(1.0f);
            this.f4181C.post(new Runnable() { // from class: o0.l0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6032a.K3();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L4(boolean z2) {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.j(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M3(int i2, int i3, boolean z2) {
        C3(i2, i3 + 1, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M4, reason: merged with bridge method [inline-methods] */
    public void o4() {
        if (this.f4185G != null) {
            C0280i.l().z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N3() {
        T4(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N4(A.a aVar) {
        if (this.f4184F == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f4184F.getChildCount(); i2++) {
            Object tag = this.f4184F.getChildAt(i2).getTag();
            if (tag instanceof C0533x1) {
                aVar.a((C0533x1) tag);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O3(float[] fArr) {
        x5 x5Var = this.f4180B;
        if (x5Var == null || x5Var.T6()) {
            return;
        }
        this.f4228x0 = fArr[0];
        float[] fArr2 = new float[9];
        SensorManager.getRotationMatrixFromVector(fArr2, fArr);
        float[] fArr3 = new float[9];
        SensorManager.remapCoordinateSystem(fArr2, 1, 3, fArr3);
        float[] fArr4 = new float[3];
        SensorManager.getOrientation(fArr3, fArr4);
        this.f4193O = fArr4[1] * (-57.0f);
        this.f4192N = fArr4[2] * (-57.0f);
        this.f4194P = fArr4[0] * (-57.0f);
        this.f4210f0 = true;
        if (C0286o.f5642m.e("USER_PREFS_LEVEL") > 0) {
            this.f4180B.V6(this.f4193O, this.f4192N, this.f4194P);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O4() {
        if (C0286o.f5642m == null || I3()) {
            return;
        }
        P4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P3(float f2) {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.h(f2);
        }
    }

    private void P4() {
        Intent intent = new Intent(this, (Class<?>) SelectSaveLocationActivity.class);
        intent.addFlags(67108864);
        String strG = C0286o.f5642m.g("USER_PREFS_CUSTOM_SAVE_LOCATION_URI");
        if ((C0286o.f5642m.b("USER_PREFS_SAVE_TO_CUSTOM_FOLDER") || strG != null || !strG.isEmpty()) && C0286o.f5642m.b("HAS_SHOWN_SELECT_SAVE_LOCATION_FOR_THE_FIRST_TIME")) {
            intent.putExtra(SelectSaveLocationActivity.f4264L, true);
        }
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R3() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        if (x5Var.Z7() == null) {
            this.f4181C.postDelayed(new Runnable() { // from class: o0.X0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5989a.Q3();
                }
            }, 100L);
        } else {
            this.f4180B.l7();
        }
    }

    private void R4() {
        try {
            if (v()) {
                if (this.f4209e0 < 0) {
                    Settings.System.putInt(getContentResolver(), "screen_brightness_mode", 1);
                } else {
                    Settings.System.putInt(getContentResolver(), "screen_brightness_mode", 0);
                    Settings.System.putInt(getContentResolver(), "screen_brightness", this.f4209e0);
                }
            }
        } catch (SecurityException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S3() throws CameraAccessException {
        C0389b0 c0389b0G3;
        boolean z2 = C0286o.f5574I == 1 && T.Z0().getWidth() >= 7680 && T.Z0().getHeight() >= 4320;
        if (this.f4187I == C0280i.j() - 2 && z2 && (c0389b0G3 = G3()) != null) {
            c0389b0G3.X5();
        }
    }

    private void S4() {
        getWindow().setNavigationBarColor(Color.parseColor("#01000000"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T3() throws Resources.NotFoundException {
        this.f4226v0 = true;
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.o7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T4(float f2) {
        this.f4216l0.setTranslationX(((this.f4184F.getWidth() + r0) * (1.0f - f2)) - this.f4216l0.getLayoutParams().width);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U3() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.n7();
    }

    private void U4(int i2) {
        try {
            this.f4190L = true;
            SensorManager sensorManager = this.f4188J;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
            SensorManager sensorManager2 = (SensorManager) getSystemService("sensor");
            this.f4188J = sensorManager2;
            Sensor defaultSensor = sensorManager2.getDefaultSensor(11);
            this.f4189K = defaultSensor;
            if (defaultSensor == null) {
                this.f4189K = this.f4188J.getDefaultSensor(15);
            }
            Sensor sensor = this.f4189K;
            if (sensor == null) {
                this.f4190L = false;
            }
            this.f4188J.registerListener(this, sensor, i2);
        } catch (Exception unused) {
            this.f4190L = false;
            Toast.makeText(this, getString(R.string.camera_error) + "\n0xA005", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V3() {
        ProShotViewPager proShotViewPager;
        if (this.f4180B == null || (proShotViewPager = this.f4184F) == null || proShotViewPager.getCurrentItem() < (C0280i.j() - this.f4217m0) - 1) {
            return;
        }
        this.f4180B.n7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V4, reason: merged with bridge method [inline-methods] */
    public void k4() {
        getWindow().addFlags(C0286o.f5588P ? 526082 : 1794);
        S4();
        ProShotViewPager proShotViewPager = this.f4184F;
        if (proShotViewPager != null) {
            proShotViewPager.setSystemUiVisibility(4865);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W3(boolean z2) {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.t7(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W4() throws Resources.NotFoundException {
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) getSystemService("activity")).getMemoryInfo(memoryInfo);
        long j2 = memoryInfo.totalMem / 1048576000;
        if (j2 <= 4 && j2 <= 2) {
            this.f4217m0 = 1;
        } else {
            this.f4217m0 = 2;
        }
        if (this.f4187I >= C0280i.j() - 3) {
            this.f4217m0 = 1;
        }
        this.f4184F.setOffscreenPageLimit(this.f4217m0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X3(boolean z2) {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.A7(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X4(int i2, boolean z2) {
        ProShotViewPager proShotViewPager = this.f4184F;
        if (proShotViewPager == null) {
            return;
        }
        if (this.f4221q0) {
            proShotViewPager.setAllowedSwipeDirection(ProShotViewPager.c.none);
            return;
        }
        if (C0286o.f5588P && !C0286o.f5587O0) {
            proShotViewPager.setAllowedSwipeDirection(ProShotViewPager.c.right);
            return;
        }
        x5 x5Var = this.f4180B;
        if (x5Var != null && (x5Var.a() || this.f4180B.A8() || this.f4180B.E8() || this.f4180B.B8())) {
            this.f4184F.setAllowedSwipeDirection(ProShotViewPager.c.right);
            return;
        }
        int iJ = (C0280i.j() - 2) - C0280i.l().o();
        if (C0286o.f5588P) {
            iJ = C0280i.j() - C0280i.m();
        }
        int iMin = Math.min(C0280i.j() - 1, Math.max(0, iJ));
        if (!z2 ? i2 < iMin + 1 : i2 < iMin) {
            if (C0280i.l().h()) {
                this.f4184F.setAllowedSwipeDirection(ProShotViewPager.c.right);
                return;
            }
        }
        this.f4184F.setAllowedSwipeDirection(ProShotViewPager.c.all);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y3() throws Resources.NotFoundException {
        x5 x5Var = this.f4180B;
        if (x5Var == null || !C0286o.f5595S0) {
            return;
        }
        x5Var.C7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y4() {
        if (this.f4184F == null) {
            return;
        }
        Window window = getWindow();
        int i2 = !n() ? 0 : 3;
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.rotationAnimation = i2;
        window.setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z3() {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.m7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b4() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.t8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c4() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.id();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d4() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.a5(false);
        }
        this.f4230z0 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e4(String str) {
        Bitmap bitmapN = C0280i.l().n();
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.re(bitmapN, str, this.f4214j0);
            this.f4214j0 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f4() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.md(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g4() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.uc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h4() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.wc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i4() {
        i(C0286o.f5642m.e("ROTATION_LOCK_ORIENTATON"));
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.xc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Z j4(View view, Z z2) {
        C0631b c0631bF = z2.f(Z.m.d() | Z.m.a());
        int i2 = this.f4206b0;
        if (i2 == 0) {
            view.setPadding(c0631bF.f7426a, 0, 0, 0);
        } else if (i2 == 8) {
            view.setPadding(0, 0, c0631bF.f7428c, 0);
        } else {
            view.setPadding(0, c0631bF.f7427b, 0, 0);
        }
        return z2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l4(int i2) {
        this.f4181C.postDelayed(new Runnable() { // from class: o0.k0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6029a.k4();
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m4(boolean z2) {
        if (z2) {
            getWindow().clearFlags(8192);
        } else {
            getWindow().setFlags(8192, 8192);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n4() {
        if (this.f4180B == null || !n()) {
            return;
        }
        this.f4180B.Oc(true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p4() {
        this.f4184F.setAlpha(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q4() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.Hc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r4() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.Oc(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s4() {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.m7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t4() {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.m7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v4() {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.m7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x4() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.Rd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y4(int i2) {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.Sd(i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z4(int i2) {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return;
        }
        x5Var.Td(i2);
    }

    @Override // p0.x5.J
    public boolean A() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.E4();
        }
        return false;
    }

    @Override // p0.x5.J
    public int A0() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.N4();
        }
        return 0;
    }

    @Override // p0.C0389b0.r
    public void B(boolean z2) {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.J7(z2);
        }
    }

    @Override // n0.S.b
    public boolean B0() {
        try {
            if (!C0286o.f5642m.b("USER_PREFS_USE_LOCATION")) {
                this.f4225u0 = false;
                LocationManager locationManager = this.f4207c0;
                if (locationManager != null) {
                    locationManager.removeUpdates(this.f4208d0);
                    this.f4207c0 = null;
                }
            } else {
                if (!PermissionsActivity.m2(C0286o.f5636j, this)) {
                    if (this.f4225u0) {
                        this.f4225u0 = false;
                        C0286o.f5642m.i("USER_PREFS_USE_LOCATION", false);
                    } else {
                        this.f4225u0 = true;
                        PermissionsActivity.x2(this);
                    }
                    return false;
                }
                this.f4207c0 = (LocationManager) getSystemService("location");
                f fVar = new f();
                this.f4208d0 = fVar;
                this.f4207c0.requestLocationUpdates("gps", 30000L, 10.0f, fVar);
            }
        } catch (SecurityException e2) {
            e2.printStackTrace();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return true;
    }

    @Override // p0.x5.J
    public void D() {
        this.f4182D = false;
        this.f4181C.post(new Runnable() { // from class: o0.E0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5926a.G4();
            }
        });
    }

    @Override // p0.x5.J
    public void E0(final boolean z2, final boolean z3) {
        if (!C0286o.f5595S0) {
            String[] strArr = C0286o.f5622e;
            if (checkSelfPermission(strArr[0]) != 0) {
                requestPermissions(strArr, 1);
            }
        }
        if (!z3) {
            runOnUiThread(new Runnable() { // from class: o0.h0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6017a.B4();
                }
            });
        }
        final C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: o0.i0
                @Override // java.lang.Runnable
                public final void run() throws CameraAccessException {
                    c0389b0G3.F6(z2, z3);
                }
            });
        }
    }

    public float E3(Configuration configuration) {
        float f2;
        float f3 = 1.0f;
        if (C0286o.f5642m.e("DEVELOPER_CONTROL_UI_SCALING") == 0) {
            return 1.0f;
        }
        if (configuration != null) {
            DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
            if (!this.f4222r0) {
                float f4 = ((440.0f / displayMetrics.densityDpi) + 1.0f) / 2.0f;
                if (f4 > 1.075f) {
                    f4 = 1.075f;
                }
                if (C0286o.f5642m.e("DEVELOPER_CONTROL_UI_SCALING") != 2) {
                    f2 = C0286o.f5642m.e("DEVELOPER_CONTROL_UI_SCALING") == 3 ? 1.05f : 0.925f;
                    this.f4222r0 = true;
                    this.f4223s0 = (int) (displayMetrics.densityDpi * f4);
                    this.f4224t0 = (configuration.fontScale + 1.0f) / 2.0f;
                    f3 = f4;
                }
                f4 *= f2;
                this.f4222r0 = true;
                this.f4223s0 = (int) (displayMetrics.densityDpi * f4);
                this.f4224t0 = (configuration.fontScale + 1.0f) / 2.0f;
                f3 = f4;
            }
            configuration.densityDpi = this.f4223s0;
            configuration.fontScale = this.f4224t0;
            getResources().updateConfiguration(configuration, displayMetrics);
        }
        return f3;
    }

    @Override // p0.x5.J
    public void F(PointF pointF) {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            try {
                c0389b0G3.r6(pointF);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // p0.x5.J
    public int F0() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.L4();
        }
        return 0;
    }

    @Override // p0.x5.J
    public void G() {
        setRequestedOrientation(14);
    }

    @Override // n0.S.b
    public void G0() {
        runOnUiThread(new Runnable() { // from class: o0.c1
            @Override // java.lang.Runnable
            public final void run() {
                this.f6002a.c4();
            }
        });
    }

    @Override // n0.S.b
    public boolean H() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return false;
        }
        return x5Var.a();
    }

    @Override // p0.C0389b0.r
    public void H0() {
        runOnUiThread(new Runnable() { // from class: o0.t0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6063a.q4();
            }
        });
    }

    @Override // n0.C0280i.a
    public void I(final String str) {
        runOnUiThread(new Runnable() { // from class: o0.s0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6059a.e4(str);
            }
        });
    }

    @Override // p0.C0389b0.r
    public void I0() {
        runOnUiThread(new Runnable() { // from class: o0.G0
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                this.f5933a.Y3();
            }
        });
    }

    @Override // p0.C0389b0.r
    public void J0() {
        this.f4181C.postDelayed(new Runnable() { // from class: o0.O0
            @Override // java.lang.Runnable
            public final void run() throws CameraAccessException {
                this.f5967a.S3();
            }
        }, 750L);
        runOnUiThread(new Runnable() { // from class: o0.P0
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                this.f5974a.T3();
            }
        });
    }

    @Override // p0.C0389b0.r
    public void K() {
        runOnUiThread(new Runnable() { // from class: o0.A0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5910a.b4();
            }
        });
    }

    @Override // p0.x5.J
    public Integer K0() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.w4();
        }
        return null;
    }

    @Override // p0.x5.J
    public void L() {
        runOnUiThread(new Runnable() { // from class: o0.w0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6073a.Z3();
            }
        });
        final C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: o0.x0
                @Override // java.lang.Runnable
                public final void run() throws CameraAccessException {
                    c0389b0G3.t4();
                }
            });
        }
    }

    @Override // p0.C0389b0.r
    public void M() {
        this.f4214j0 = true;
    }

    @Override // n0.C0280i.a
    public void M0() throws Resources.NotFoundException {
        if (N()) {
            return;
        }
        g gVar = this.f4185G;
        if (gVar != null) {
            gVar.A();
        }
        if (C0280i.l().o() == 0) {
            y0(new boolean[0]);
        } else if (this.f4184F != null) {
            int iMin = Math.min(C0280i.j() - 1, Math.max(1, (C0280i.j() - 2) - C0280i.l().o()));
            int currentItem = this.f4184F.getCurrentItem();
            if (this.f4220p0) {
                this.f4220p0 = false;
            }
            if (this.f4184F.getCurrentItem() == iMin && !n()) {
                this.f4184F.setCurrentItem(currentItem + 1);
            }
        }
        ProShotViewPager proShotViewPager = this.f4184F;
        if (proShotViewPager != null) {
            X4(proShotViewPager.getCurrentItem(), false);
        }
    }

    @Override // p0.x5.J
    public boolean N() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.G4();
        }
        return false;
    }

    @Override // p0.C0389b0.r
    public void N0() {
        setRequestedOrientation(14);
        runOnUiThread(new Runnable() { // from class: o0.u0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6066a.h4();
            }
        });
    }

    @Override // p0.x5.J
    public void O() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.g4();
        }
    }

    @Override // p0.x5.J
    public void O0() {
        runOnUiThread(new Runnable() { // from class: o0.y0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6080a.t4();
            }
        });
        final C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: o0.z0
                @Override // java.lang.Runnable
                public final void run() throws CameraAccessException {
                    c0389b0G3.A6(false);
                }
            });
        }
    }

    @Override // p0.x5.J
    public void P() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.p4();
        }
    }

    @Override // p0.x5.J
    public long Q() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.P4();
        }
        return 0L;
    }

    @Override // p0.x5.J
    public void Q0(T.j jVar) throws CameraAccessException {
        runOnUiThread(new Runnable() { // from class: o0.M0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5963a.s4();
            }
        });
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.H6(jVar);
        }
    }

    public void Q4() throws Resources.NotFoundException {
        M0();
    }

    @Override // p0.x5.J
    public void R0(PointF pointF) {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.j6(pointF);
        }
    }

    @Override // p0.x5.J
    public void T() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.N5();
        }
    }

    @Override // p0.C0389b0.r
    /* renamed from: T0, reason: merged with bridge method [inline-methods] */
    public void Q3() {
        runOnUiThread(new Runnable() { // from class: o0.R0
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                this.f5976a.R3();
            }
        });
    }

    @Override // p0.x5.J
    public boolean U() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.Q4();
        }
        return false;
    }

    @Override // p0.C0389b0.r
    public void U0() {
    }

    @Override // p0.x5.J
    public void V() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.K6();
        }
    }

    @Override // p0.C0389b0.r
    public void W() {
        runOnUiThread(new Runnable() { // from class: o0.J0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5944a.i4();
            }
        });
    }

    @Override // p0.x5.J
    public void W0() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.u4();
        }
    }

    @Override // p0.x5.J
    public void X(final boolean z2) {
        runOnUiThread(new Runnable() { // from class: o0.H0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5936a.v4();
            }
        });
        final C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: o0.I0
                @Override // java.lang.Runnable
                public final void run() throws CameraAccessException {
                    c0389b0G3.w(z2);
                }
            });
        }
    }

    @Override // p0.x5.J
    public void X0() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.f4();
        }
    }

    @Override // p0.C0389b0.r
    public void Y(final boolean z2) {
        runOnUiThread(new Runnable() { // from class: o0.p0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6049a.X3(z2);
            }
        });
    }

    @Override // p0.x5.J
    public boolean Y0() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.z6();
        }
        return false;
    }

    @Override // p0.C0389b0.r
    public void Z0(final TotalCaptureResult totalCaptureResult, final CameraCharacteristics cameraCharacteristics, final long j2) {
        if (n()) {
            runOnUiThread(new Runnable() { // from class: o0.n0
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.f6039a.I4(totalCaptureResult, cameraCharacteristics, j2);
                }
            });
        }
    }

    @Override // p0.x5.J
    public boolean a() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.F4();
        }
        return false;
    }

    @Override // p0.C0389b0.r
    public void a0(final int i2) {
        runOnUiThread(new Runnable() { // from class: o0.D0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5922a.y4(i2);
            }
        });
    }

    @Override // p0.x5.J
    public void a1() throws Resources.NotFoundException {
        ProShotViewPager proShotViewPager;
        if (C0286o.f5588P || (proShotViewPager = this.f4184F) == null || proShotViewPager.getCurrentItem() == C0280i.j() - 2 || C0280i.l().o() <= 0) {
            return;
        }
        this.f4184F.J(C0280i.j() - 2, true);
    }

    @Override // p0.C0533x1.f, p0.C0389b0.r, n0.S.b
    public int b() {
        return this.f4206b0;
    }

    @Override // n0.S.b
    public void b0() {
        runOnUiThread(new Runnable() { // from class: o0.d1
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
                this.f6005a.D4();
            }
        });
    }

    @Override // p0.C0389b0.r
    public void b1(final boolean z2) {
        runOnUiThread(new Runnable() { // from class: o0.K0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5947a.W3(z2);
            }
        });
    }

    @Override // p0.x5.J, p0.C0389b0.r
    public void c(int i2) {
        if (this.f4183E == null) {
            try {
                this.f4183E = new F(this);
            } catch (Exception e2) {
                this.f4183E = null;
                e2.printStackTrace();
            }
        }
        try {
            F f2 = this.f4183E;
            if (f2 != null) {
                f2.a(i2);
            }
        } catch (Exception unused) {
        }
    }

    @Override // p0.x5.J
    public void c1() throws CameraAccessException {
        runOnUiThread(new Runnable() { // from class: o0.B0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5913a.A4();
            }
        });
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.C6();
        }
    }

    @Override // p0.x5.J, n0.S.b
    public void d() {
        C0389b0 c0389b0G3;
        if (this.f4187I != C0280i.j() - 1 || (c0389b0G3 = G3()) == null) {
            return;
        }
        c0389b0G3.A5(null, 0.0f, false);
    }

    @Override // p0.x5.J
    public int d0() {
        return this.f4186H;
    }

    @Override // p0.C0533x1.f
    public void d1() {
        this.f4220p0 = true;
        C0280i.l().z();
    }

    @Override // p0.C0389b0.r
    public void e(final long j2) {
        runOnUiThread(new Runnable() { // from class: o0.F0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5929a.J4(j2);
            }
        });
    }

    @Override // p0.C0389b0.r
    public void e0() {
        runOnUiThread(new Runnable() { // from class: o0.Z0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5993a.g4();
            }
        });
    }

    @Override // p0.C0389b0.r
    public void e1(final int i2) {
        runOnUiThread(new Runnable() { // from class: o0.o0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6045a.z4(i2);
            }
        });
    }

    @Override // p0.C0389b0.r
    public void f() {
        setRequestedOrientation(14);
        runOnUiThread(new Runnable() { // from class: o0.S0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5978a.K4();
            }
        });
    }

    @Override // p0.x5.J
    public void f1() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.R5();
        }
    }

    @Override // p0.x5.J, n0.S.b
    public boolean g() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.j4();
        }
        return false;
    }

    @Override // p0.C0389b0.r
    public void g0() {
        this.f4226v0 = false;
        runOnUiThread(new Runnable() { // from class: o0.Y0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5991a.V3();
            }
        });
    }

    @Override // p0.x5.J
    public boolean g1() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.Y5();
        }
        return false;
    }

    @Override // p0.C0389b0.r
    public void h(final float f2) {
        runOnUiThread(new Runnable() { // from class: o0.L0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5958a.P3(f2);
            }
        });
    }

    @Override // p0.x5.J
    public void h1() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            try {
                c0389b0G3.f6();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // p0.x5.J, n0.S.b
    public void i(int i2) {
        if (C0286o.f5595S0) {
            setRequestedOrientation(1);
            return;
        }
        if (i2 == 0) {
            setRequestedOrientation(0);
            return;
        }
        if (i2 == 1) {
            setRequestedOrientation(1);
            C3(1, 1, true);
        } else if (i2 != 8) {
            setRequestedOrientation(4);
        } else {
            setRequestedOrientation(8);
            C3(2, 1, true);
        }
    }

    @Override // p0.C0389b0.r
    public ViewHistogram i0() {
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            return x5Var.U7();
        }
        return null;
    }

    @Override // p0.x5.J
    public boolean i1() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.Z4();
        }
        return false;
    }

    @Override // p0.C0389b0.r
    public void j(final boolean z2) {
        if (!C0286o.f5595S0) {
            setRequestedOrientation(4);
        }
        runOnUiThread(new Runnable() { // from class: o0.V0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5984a.L4(z2);
            }
        });
    }

    @Override // p0.C0389b0.r
    public void j1(Size size, boolean z2) {
        if (size != null) {
            x5 x5Var = this.f4180B;
            if (x5Var != null) {
                x5Var.Be(size, z2, false);
            }
            C0389b0 c0389b0G3 = G3();
            if (c0389b0G3 == null || !C0286o.f5588P) {
                return;
            }
            int i2 = this.f4206b0;
            if (i2 == 0 || i2 == 8) {
                c0389b0G3.d6(size.getWidth(), size.getHeight());
            } else {
                c0389b0G3.d6(size.getHeight(), size.getWidth());
            }
        }
    }

    @Override // p0.C0389b0.r
    public Location k() {
        try {
            LocationManager locationManager = this.f4207c0;
            if (locationManager == null) {
                return null;
            }
            Location lastKnownLocation = locationManager.getLastKnownLocation("gps");
            if (lastKnownLocation == null) {
                lastKnownLocation = this.f4207c0.getLastKnownLocation("network");
            }
            return lastKnownLocation == null ? this.f4207c0.getLastKnownLocation("fused") : lastKnownLocation;
        } catch (SecurityException e2) {
            e2.printStackTrace();
            Toast.makeText(this, getString(R.string.camera_error) + "\n0xA003", 1).show();
            return null;
        }
    }

    @Override // n0.S.b
    public void k0() {
        runOnUiThread(new Runnable() { // from class: o0.b1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5999a.r4();
            }
        });
    }

    @Override // p0.C0389b0.r
    public void l() throws Resources.NotFoundException {
        runOnUiThread(new Runnable() { // from class: o0.m0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6036a.F4();
            }
        });
        Q4();
        C0280i.l().A();
    }

    @Override // p0.x5.J
    public void l0(boolean z2) {
        if (z2) {
            this.f4191M = 33000;
            U4(33000);
        } else {
            this.f4191M = 200000;
            U4(200000);
        }
    }

    @Override // p0.C0389b0.r
    public void m() {
        setRequestedOrientation(14);
        runOnUiThread(new Runnable() { // from class: o0.q0
            @Override // java.lang.Runnable
            public final void run() {
                this.f6053a.E4();
            }
        });
    }

    @Override // p0.x5.J, p0.C0389b0.r
    public boolean n() {
        return this.f4184F.getCurrentItem() == C0280i.j() - 1;
    }

    @Override // p0.x5.J
    public void n0() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.e6();
        }
    }

    @Override // p0.x5.J
    public void o() {
        if (this.f4230z0) {
            return;
        }
        this.f4230z0 = true;
        if (G3() != null) {
            Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: o0.W0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f5987a.d4();
                }
            });
        }
    }

    @Override // p0.x5.J
    public int o0(T.o oVar, int i2) {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.m4(oVar, i2);
        }
        return 0;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        if (i2 == C0286o.f5638k && v()) {
            C0286o.f5642m.i("USER_PREFS_MAX_BRIGHTNESS", true);
        }
        if (i2 == 1439) {
            SelectSaveLocationActivity.f4263K = false;
            if (i3 == -1) {
                Uri data = intent.getData();
                String string = data.toString();
                if (string.equals("")) {
                    return;
                }
                grantUriPermission(getPackageName(), data, 67);
                getContentResolver().takePersistableUriPermission(data, 3);
                C0286o.f5642m.n("USER_PREFS_CUSTOM_SAVE_LOCATION_URI", string);
                G.a aVarG = G.a.g(this, Uri.parse(C0286o.f5642m.g("USER_PREFS_CUSTOM_SAVE_LOCATION_URI")));
                if (aVarG.a()) {
                    try {
                        G.a aVarB = aVarG.b("image/jpg", "testing");
                        if (aVarB == null || !aVarB.d()) {
                            this.f4180B.Od();
                        } else {
                            aVarB.c();
                            C0286o.f5642m.i("USER_PREFS_SAVE_TO_CUSTOM_FOLDER", true);
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                        this.f4180B.Od();
                    }
                } else {
                    this.f4180B.Od();
                }
            }
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // androidx.appcompat.app.c, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ViewGroup viewGroup = (ViewGroup) this.f4184F.getParent();
        if (viewGroup != null) {
            L.E(viewGroup);
        }
        C3(configuration.orientation, 1, true);
        E3(getResources().getConfiguration());
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, q.e, android.app.Activity
    protected void onCreate(Bundle bundle) throws Resources.NotFoundException {
        float fZ = T.z(1.0f, getApplicationContext());
        C0286o.f5578K = fZ;
        C0286o.f5580L = fZ * 8.0f;
        C0286o.f5582M = C0286o.f5578K * 1.5f;
        C0286o.h().j(this);
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        C0286o.f5578K *= E3(getResources().getConfiguration());
        this.f4181C = new Handler(Looper.getMainLooper());
        C0286o.f5644n = RenderScript.create(this);
        C0286o.f5642m.l("NUM_TIMES_APP_RUN", C0286o.f5642m.e("NUM_TIMES_APP_RUN") + 1);
        B.S.d(getWindow().getDecorView());
        this.f4184F = (ProShotViewPager) findViewById(R.id.pager);
        W4();
        ViewGroup viewGroup = (ViewGroup) this.f4184F.getParent();
        if (viewGroup != null) {
            L.O(viewGroup, new D() { // from class: o0.e1
                @Override // B.D
                public final B.Z a(View view, B.Z z2) {
                    return this.f6008a.j4(view, z2);
                }
            });
            L.E(viewGroup);
        }
        H3();
        U4(33000);
        T.R1();
        if (!C0286o.f5642m.b("HAS_RUN_CONFIGURATOR") || !C0286o.f5642m.b("HAS_RUN_CONFIGURATORv2_1")) {
            setRequestedOrientation(1);
        }
        a aVar = new a(getApplicationContext());
        this.f4211g0 = aVar;
        if (aVar.canDetectOrientation()) {
            this.f4211g0.enable();
        }
        this.f4205a0 = new b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.MEDIA_REMOVED");
        intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
        intentFilter.addAction("android.intent.action.MEDIA_EJECT");
        intentFilter.addDataScheme("file");
        registerReceiver(this.f4205a0, intentFilter, 4);
        ViewGroup viewGroup2 = (ViewGroup) this.f4184F.getParent();
        if (viewGroup2 != null) {
            viewGroup2.setFitsSystemWindows(false);
        }
        this.f4184F.b(new c());
        this.f4195Q = new ScaleGestureDetector(this, new d());
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: o0.f1
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public final void onSystemUiVisibilityChange(int i2) {
                this.f6011a.l4(i2);
            }
        });
        S4();
        getWindow().getDecorView().getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: o0.g1
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z2) {
                this.f6015a.m4(z2);
            }
        });
        z().h(this, new e(true));
        this.f4216l0 = new FrameLayout(this);
        ((FrameLayout) this.f4184F.getParent()).addView(this.f4216l0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f4216l0.getLayoutParams();
        layoutParams.width = (int) T.y(50.0f);
        layoutParams.height = -1;
        layoutParams.gravity = 3;
        this.f4216l0.setBackgroundColor(-16777216);
        T4(1.0f);
        H1();
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.AbstractActivityC0157u, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f4210f0 = false;
        this.f4212h0 = false;
        this.f4211g0.disable();
        C0286o.f5642m.m("TIME_USER_LEFT_APP", new Date().getTime());
        try {
            unregisterReceiver(this.f4205a0);
        } catch (Exception unused) {
        }
        this.f4181C.removeCallbacksAndMessages(null);
    }

    @Override // androidx.appcompat.app.c, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i2, KeyEvent keyEvent) throws Resources.NotFoundException, CameraAccessException {
        x5 x5Var;
        if (C0286o.f5595S0) {
            return super.onKeyDown(i2, keyEvent);
        }
        if (i2 == 24 || i2 == 25 || i2 == 27) {
            int iE = C0286o.f5642m.e("VOLUME_PLUS_BUTTON_MODE");
            int iE2 = C0286o.f5642m.e("VOLUME_MINUS_BUTTON_MODE");
            if ((i2 != 24 || iE != 0) && (i2 != 25 || iE2 != 0)) {
                if (this.f4184F == null || !n() || (x5Var = this.f4180B) == null) {
                    return false;
                }
                if (i2 == 27 || ((i2 == 24 && iE == 1) || (i2 == 25 && iE2 == 1))) {
                    x5Var.p8();
                    return true;
                }
                if (i2 == 24) {
                    if (iE == 2) {
                        x5Var.l8();
                    } else if (iE == 3) {
                        x5Var.a8(true);
                    } else if (iE == 4) {
                        x5Var.Zd();
                    } else if (iE == 5) {
                        x5Var.w8();
                    }
                    return true;
                }
                if (i2 != 25) {
                    return false;
                }
                if (iE2 == 2) {
                    x5Var.l8();
                } else if (iE2 == 3) {
                    x5Var.a8(true);
                } else if (iE2 == 4) {
                    x5Var.Zd();
                } else if (iE2 == 5) {
                    x5Var.E7();
                }
                return true;
            }
        } else if (i2 != 80) {
            if (i2 == 241) {
                runOnUiThread(new Runnable() { // from class: o0.i1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6023a.n4();
                    }
                });
            }
        } else if (!this.f4227w0) {
            this.f4227w0 = true;
            C0389b0 c0389b0G3 = G3();
            if (c0389b0G3 != null && this.f4180B != null && n() && this.f4180B.H7()) {
                c0389b0G3.O5(true);
            }
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i2, KeyEvent keyEvent) {
        if (i2 == 80) {
            C0389b0 c0389b0G3 = G3();
            if (c0389b0G3 != null) {
                c0389b0G3.N6();
            }
            this.f4227w0 = false;
        }
        return super.onKeyUp(i2, keyEvent);
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, android.app.Activity
    protected void onPause() {
        this.f4226v0 = false;
        C0569f c0569f = T.f6907a;
        if (c0569f != null && !c0569f.f7046V) {
            C0286o.f5639k0 = 1.0f;
        }
        C0286o.f5617c0 = true;
        C0286o.f5642m.m("TIME_USER_LEFT_APP", new Date().getTime());
        C0286o.n1 = null;
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.S5();
        }
        try {
            SensorManager sensorManager = this.f4188J;
            if (sensorManager != null) {
                sensorManager.unregisterListener(this);
            }
        } catch (Exception unused) {
            Toast.makeText(this, "Hardware compatibility issue (accelerometer)", 1).show();
        }
        this.f4188J = null;
        this.f4210f0 = false;
        this.f4212h0 = false;
        LocationManager locationManager = this.f4207c0;
        if (locationManager != null) {
            locationManager.removeUpdates(this.f4208d0);
        }
        this.f4207c0 = null;
        F f2 = this.f4183E;
        if (f2 != null) {
            f2.b();
        }
        R4();
        if (this.f4184F.getCurrentItem() < (C0280i.j() - this.f4217m0) - 1) {
            C0286o.u1 = C0286o.c.PAUSED_NO_CAMERA;
        } else if (this.f4184F.getCurrentItem() < C0280i.j() - 1) {
            C0286o.u1 = C0286o.c.PAUSED;
        }
        x5 x5Var = this.f4180B;
        if (x5Var != null) {
            x5Var.zc();
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (i2 == 22 && iArr.length == C0286o.f5636j.length) {
            if (iArr[0] != 0) {
                C0286o.f5642m.i("USER_PREFS_USE_LOCATION", false);
            } else {
                C0286o.f5642m.i("USER_PREFS_USE_LOCATION", true);
            }
        }
    }

    @Override // androidx.fragment.app.AbstractActivityC0157u, android.app.Activity
    protected void onResume() throws Resources.NotFoundException, CameraAccessException {
        super.onResume();
        if (new Date().getTime() - C0286o.f5642m.f("TIME_USER_LEFT_APP") > C0286o.f5611a0) {
            C0286o.f5576J = 1;
        }
        try {
            if (((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
                C0286o.f5588P = true;
            } else {
                C0286o.f5588P = false;
            }
        } catch (Exception unused) {
        }
        C0286o.f5587O0 = false;
        if (C0286o.f5588P) {
            C0280i.B();
        }
        if (PermissionsActivity.m2(C0286o.i(), this)) {
            U4(this.f4191M);
            try {
                this.f4209e0 = Settings.System.getInt(getContentResolver(), "screen_brightness");
                if (Settings.System.getInt(getContentResolver(), "screen_brightness_mode") == 1) {
                    this.f4209e0 = -1;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            B0();
            if (!I3()) {
                P4();
                return;
            }
            if (!this.f4182D && !C0286o.f5645n0) {
                this.f4181C.post(new Runnable() { // from class: o0.h1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6018a.o4();
                    }
                });
            }
            try {
                this.f4183E = new F(this);
            } catch (Exception e3) {
                this.f4183E = null;
                e3.printStackTrace();
            }
            this.f4184F.setAllowedSwipeDirection(ProShotViewPager.c.all);
            C0389b0 c0389b0G3 = G3();
            if (c0389b0G3 != null) {
                c0389b0G3.T5();
            }
            if (new Date().getTime() - C0286o.f5642m.f("TIME_USER_LEFT_APP") > C0286o.f5611a0 || !C0286o.f5617c0 || this.f4182D || C0286o.f5588P) {
                this.f4218n0.removeCallbacksAndMessages(null);
                y0(true);
                this.f4184F.setAlpha(1.0f);
            } else if (C0286o.u1 == C0286o.c.PAUSED || C0286o.u1 == C0286o.c.PAUSED_NO_CAMERA) {
                this.f4218n0.removeCallbacksAndMessages(null);
                if (new Date().getTime() - C0286o.f5642m.f("TIME_USER_LEFT_APP") > 30000) {
                    y0(true);
                }
            }
            if (v() && C0286o.f5642m.b("USER_PREFS_MAX_BRIGHTNESS")) {
                x0();
            }
            if (this.f4229y0 && this.f4184F.getCurrentItem() == 0) {
                y0(true);
            }
            this.f4229y0 = false;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor == this.f4189K) {
            float[] fArr = sensorEvent.values;
            if (fArr.length <= 4) {
                D3(fArr);
                return;
            }
            float[] fArr2 = new float[4];
            System.arraycopy(fArr, 0, fArr2, 0, 4);
            D3(fArr2);
        }
    }

    @Override // androidx.appcompat.app.c, androidx.fragment.app.AbstractActivityC0157u, android.app.Activity
    protected void onStop() {
        super.onStop();
        try {
            unregisterReceiver(this.f4205a0);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z2) {
        super.onWindowFocusChanged(z2);
        ActionBar actionBar = getActionBar();
        if (actionBar != null) {
            actionBar.hide();
        }
        k4();
        Y4();
        this.f4218n0.removeCallbacksAndMessages(null);
        if ((z2 || this.f4184F == null || C0286o.f5643m0) && z2 && this.f4184F != null) {
            this.f4218n0.postDelayed(new Runnable() { // from class: o0.r0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6056a.p4();
                }
            }, this.f4226v0 ? 250L : 1500L);
        }
    }

    @Override // n0.S.b
    public boolean p0() {
        x5 x5Var = this.f4180B;
        if (x5Var == null) {
            return false;
        }
        return x5Var.L7();
    }

    @Override // n0.S.b
    public void q() {
        SelectSaveLocationActivity.p2(this);
    }

    @Override // p0.x5.J
    public long q0(int i2, int i3) {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.y4(i2, i3);
        }
        return 0L;
    }

    @Override // com.riseupgames.proshot2.ProShotViewPager.b
    public boolean r(MotionEvent motionEvent, Point point, boolean z2) {
        View viewS0;
        if (this.f4184F == null) {
            return false;
        }
        x5 x5Var = this.f4180B;
        boolean z3 = true;
        if (x5Var == null) {
            viewS0 = null;
        } else {
            if (x5Var.C8()) {
                return true;
            }
            viewS0 = this.f4180B.s0();
        }
        Fragment fragment = this.f4185G.f4237j;
        if (fragment != null && fragment.getClass() == C0533x1.class) {
            viewS0 = fragment.s0();
        }
        if (this.f4186H != 0 || viewS0 == null || viewS0.getClass() != FrameLayout.class) {
            return false;
        }
        if (this.f4196R) {
            F3(motionEvent, point, false);
            return false;
        }
        if (fragment != null && fragment.getClass() == C0533x1.class) {
            return T.u(viewS0, (int) motionEvent.getX(), (int) motionEvent.getY(), point);
        }
        if (!T.t(viewS0, this.f4206b0, (int) motionEvent.getX(), (int) motionEvent.getY()) && !this.f4180B.V7() && !z2) {
            z3 = false;
        }
        boolean zT = T.t(viewS0, this.f4206b0, point.x, point.y);
        boolean z4 = (!z3 || zT || z2 || this.f4180B.V7()) ? z3 : false;
        if (zT || this.f4180B.V7() || this.f4180B.L6) {
            return z4;
        }
        F3(motionEvent, point, z4);
        return z4;
    }

    @Override // p0.x5.J
    public boolean s() {
        return this.f4196R;
    }

    @Override // p0.x5.J
    public void s0(float f2) {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.x6(f2, null);
        }
    }

    @Override // p0.x5.J
    public boolean t() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.k4();
        }
        return false;
    }

    @Override // p0.x5.J
    public int t0(int i2, int i3) {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            return c0389b0G3.x4(i2, i3);
        }
        return 0;
    }

    @Override // n0.S.b
    public void u0() {
        runOnUiThread(new Runnable() { // from class: o0.a1
            @Override // java.lang.Runnable
            public final void run() {
                this.f5996a.f4();
            }
        });
    }

    @Override // p0.x5.J
    public boolean v() {
        return Settings.System.canWrite(this);
    }

    @Override // p0.C0389b0.r
    public void v0() {
        runOnUiThread(new Runnable() { // from class: o0.T0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5980a.U3();
            }
        });
    }

    @Override // p0.C0389b0.r
    public void w(final T.i iVar) {
        if (n()) {
            runOnUiThread(new Runnable() { // from class: o0.j0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6025a.H4(iVar);
                }
            });
        }
    }

    @Override // p0.x5.J
    public void w0(boolean z2) {
        if (z2) {
            setRequestedOrientation(14);
        } else {
            i(C0286o.f5642m.e("ROTATION_LOCK_ORIENTATON"));
        }
    }

    @Override // p0.x5.J
    public void x() {
        C0389b0 c0389b0G3 = G3();
        if (c0389b0G3 != null) {
            c0389b0G3.v4();
        }
    }

    @Override // n0.S.b
    public void x0() {
        try {
            if (!v()) {
                if (C0286o.f5642m.b("USER_PREFS_MAX_BRIGHTNESS")) {
                    Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                    intent.setData(Uri.parse("package:" + getPackageName()));
                    startActivityForResult(intent, C0286o.f5638k);
                    return;
                }
                return;
            }
            if (C0286o.f5642m.b("USER_PREFS_MAX_BRIGHTNESS")) {
                this.f4209e0 = Settings.System.getInt(getContentResolver(), "screen_brightness");
                if (Settings.System.getInt(getContentResolver(), "screen_brightness_mode") == 1) {
                    this.f4209e0 = -1;
                }
                Settings.System.putInt(getContentResolver(), "screen_brightness_mode", 0);
                Settings.System.putInt(getContentResolver(), "screen_brightness", 255);
                return;
            }
            if (this.f4209e0 < 0) {
                Settings.System.putInt(getContentResolver(), "screen_brightness_mode", 1);
            } else {
                Settings.System.putInt(getContentResolver(), "screen_brightness_mode", 0);
                Settings.System.putInt(getContentResolver(), "screen_brightness", this.f4209e0);
            }
        } catch (Settings.SettingNotFoundException e2) {
            e2.printStackTrace();
        } catch (SecurityException e3) {
            e3.printStackTrace();
        }
    }

    @Override // p0.C0389b0.r
    public void y() {
        runOnUiThread(new Runnable() { // from class: o0.U0
            @Override // java.lang.Runnable
            public final void run() {
                this.f5982a.x4();
            }
        });
    }

    @Override // p0.C0533x1.f
    public void y0(boolean... zArr) throws Resources.NotFoundException {
        ProShotViewPager proShotViewPager;
        if ((zArr.length >= 1 ? zArr[0] : false) || !((proShotViewPager = this.f4184F) == null || proShotViewPager.getCurrentItem() == C0280i.j() - 1)) {
            this.f4184F.J(C0280i.j() - 1, false);
        }
    }
}
