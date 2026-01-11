package p0;

import B.Z;
import android.animation.ArgbEvaluator;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.RggbChannelVector;
import android.media.AudioManager;
import android.media.MicrophoneInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.renderscript.RenderScript;
import android.text.Html;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ScaleXSpan;
import android.text.style.TypefaceSpan;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.AbstractActivityC0157u;
import com.riseupgames.proshot2.R;
import com.riseupgames.proshot2.ViewCameraButton;
import com.riseupgames.proshot2.ViewCameraButtonInner;
import com.riseupgames.proshot2.ViewGrid;
import com.riseupgames.proshot2.ViewHistogram;
import com.riseupgames.proshot2.views.AudioBarView;
import com.riseupgames.proshot2.views.AutoFitTextureView;
import com.riseupgames.proshot2.views.PopupBackground;
import com.riseupgames.proshot2.views.ProShotSlider;
import com.riseupgames.proshot2.views.TargetView;
import com.riseupgames.proshot2.views.ViewLevel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import n0.C0272a;
import n0.C0280i;
import n0.C0286o;
import q0.AbstractC0570g;
import q0.AbstractC0578o;
import q0.C0564a;
import q0.C0569f;
import q0.T;
import s0.AbstractC0614j;
import s0.C0601E;
import s0.C0605a;
import s0.C0613i;
import s0.L;
import s0.e0;
import s0.r;
import t.AbstractC0630a;
import t.C0631b;

/* loaded from: classes.dex */
public class x5 extends M5 implements C0564a.c, r.b, e0.a, C0601E.a, L.c, C0613i.b {
    static int U7 = 3;
    public static String V7 = "LightPaintingPreviewTag";

    /* renamed from: A0, reason: collision with root package name */
    View f6718A0;
    View A1;
    FrameLayout A2;
    TextView A3;
    ImageView A4;
    private ObjectAnimator A6;

    /* renamed from: B0, reason: collision with root package name */
    FrameLayout f6719B0;
    GridView B1;
    ViewHistogram B2;
    ImageView B3;
    FrameLayout B4;

    /* renamed from: C0, reason: collision with root package name */
    AbstractC0614j f6720C0;
    Button C1;
    FrameLayout C2;
    ImageView C3;
    View C4;

    /* renamed from: D0, reason: collision with root package name */
    View f6721D0;
    TextView D1;
    TextView D2;
    ImageView D3;
    LinearLayout D4;

    /* renamed from: E0, reason: collision with root package name */
    FrameLayout f6722E0;
    TextView E1;
    TextView E2;
    ImageView E3;
    FrameLayout E4;
    Date E5;

    /* renamed from: F0, reason: collision with root package name */
    AbstractC0614j f6723F0;
    TextView F1;
    ImageView F2;
    ImageView F3;
    FrameLayout F4;

    /* renamed from: G0, reason: collision with root package name */
    FrameLayout f6724G0;
    ImageView G1;
    FrameLayout G2;
    FrameLayout G3;
    FrameLayout G4;

    /* renamed from: H0, reason: collision with root package name */
    FrameLayout f6725H0;
    ImageView H1;
    Button H2;
    FrameLayout H3;
    FrameLayout H4;

    /* renamed from: I0, reason: collision with root package name */
    FrameLayout f6726I0;
    FrameLayout I1;
    Button I2;
    FrameLayout I3;
    FrameLayout I4;

    /* renamed from: J0, reason: collision with root package name */
    FrameLayout f6727J0;
    FrameLayout J1;
    View J2;
    FrameLayout J3;
    FrameLayout J4;
    ImageSpan J6;

    /* renamed from: K0, reason: collision with root package name */
    FrameLayout f6728K0;
    ViewCameraButton K1;
    TextView K2;
    FrameLayout K3;
    TextView K4;

    /* renamed from: L0, reason: collision with root package name */
    ImageView f6729L0;
    ViewCameraButtonInner L1;
    TextView L2;
    LinearLayout L3;
    FrameLayout L4;

    /* renamed from: M0, reason: collision with root package name */
    Button f6730M0;
    FrameLayout M1;
    ImageView M2;
    LinearLayout M3;
    View M4;

    /* renamed from: N0, reason: collision with root package name */
    Button f6731N0;
    View N1;
    TextView N2;
    ProShotSlider N3;
    LinearLayout N4;

    /* renamed from: O0, reason: collision with root package name */
    Button f6732O0;
    FrameLayout O1;
    TextView O2;
    LinearLayout O3;
    LinearLayout O4;

    /* renamed from: P0, reason: collision with root package name */
    Button f6733P0;
    ImageView P1;
    TextView P2;
    LinearLayout P3;
    LinearLayout P4;

    /* renamed from: Q0, reason: collision with root package name */
    View f6734Q0;
    ImageView Q1;
    TextView Q2;
    Button Q3;
    ProShotSlider Q4;

    /* renamed from: R0, reason: collision with root package name */
    FrameLayout f6735R0;
    ImageView R1;
    ProgressBar R2;
    Button R3;
    TextView R4;

    /* renamed from: S0, reason: collision with root package name */
    View f6736S0;
    TextView S1;
    TextView S2;
    FrameLayout S3;
    TextView S4;

    /* renamed from: T0, reason: collision with root package name */
    View f6737T0;
    FrameLayout T1;
    TextView T2;
    FrameLayout T3;
    FrameLayout T4;

    /* renamed from: U0, reason: collision with root package name */
    FrameLayout f6738U0;
    FrameLayout U1;
    TextView U2;
    LinearLayout U3;
    View U4;

    /* renamed from: V0, reason: collision with root package name */
    FrameLayout f6739V0;
    TextView V1;
    TextView V2;
    LinearLayout V3;
    LinearLayout V4;

    /* renamed from: W0, reason: collision with root package name */
    FrameLayout f6740W0;
    TextView W1;
    TextView W2;
    FrameLayout W3;
    FrameLayout W4;

    /* renamed from: X0, reason: collision with root package name */
    TextView f6741X0;
    TextView X1;
    TextView X2;
    FrameLayout X3;
    View X4;

    /* renamed from: Y0, reason: collision with root package name */
    FrameLayout f6742Y0;
    TextView Y1;
    TextView Y2;
    FrameLayout Y3;
    LinearLayout Y4;

    /* renamed from: Z0, reason: collision with root package name */
    LinearLayout f6743Z0;
    FrameLayout Z1;
    TextView Z2;
    TextView Z3;
    Button Z4;

    /* renamed from: a1, reason: collision with root package name */
    FrameLayout f6744a1;
    FrameLayout a2;
    TextView a3;
    TextView a4;
    TextView a5;
    Date a7;

    /* renamed from: b1, reason: collision with root package name */
    LinearLayout f6745b1;
    FrameLayout b2;
    LinearLayout b3;
    LinearLayout b4;
    LinearLayout b5;
    Timer b7;

    /* renamed from: c1, reason: collision with root package name */
    LinearLayout f6746c1;
    FrameLayout c2;
    ImageView c3;
    LinearLayout c4;
    TextView c5;
    Date c7;

    /* renamed from: d1, reason: collision with root package name */
    LinearLayout f6747d1;
    FrameLayout d2;
    TextView d3;
    LinearLayout d4;
    LinearLayout d5;
    Timer d7;

    /* renamed from: e1, reason: collision with root package name */
    LinearLayout f6748e1;
    ViewLevel e2;
    View e3;
    LinearLayout e4;
    AudioBarView e5;

    /* renamed from: f1, reason: collision with root package name */
    ImageView f6749f1;
    View f2;
    View f3;
    TextView f4;
    AudioBarView f5;

    /* renamed from: g1, reason: collision with root package name */
    PopupBackground f6751g1;
    TextView g2;
    View g3;
    TextView g4;
    AudioBarView g5;

    /* renamed from: h0, reason: collision with root package name */
    float f6752h0;

    /* renamed from: h1, reason: collision with root package name */
    FrameLayout f6753h1;
    FrameLayout h2;
    TextView h3;
    TextView h4;
    AudioBarView h5;

    /* renamed from: i0, reason: collision with root package name */
    private Context f6754i0;
    TextView i1;
    ImageView i2;
    PopupBackground i3;
    ImageView i4;
    FrameLayout i5;
    TextView j1;
    ProgressBar j2;
    EditText j3;
    FrameLayout j4;
    FrameLayout j5;
    TextView k1;
    FrameLayout k2;
    EditText k3;
    ViewCameraButton k4;
    LinearLayout k5;
    GridView l1;
    FrameLayout l2;
    LinearLayout l3;
    View l4;
    LinearLayout l5;
    private J l7;

    /* renamed from: m0, reason: collision with root package name */
    FrameLayout f6758m0;
    Button m1;
    FrameLayout m2;
    FrameLayout m3;
    LinearLayout m4;
    LinearLayout m5;

    /* renamed from: n0, reason: collision with root package name */
    ProShotSlider f6759n0;
    FrameLayout n1;
    FrameLayout n2;
    Button n3;
    TextView n4;
    LinearLayout n5;

    /* renamed from: o0, reason: collision with root package name */
    View f6760o0;
    FrameLayout o1;
    FrameLayout o2;
    Button o3;
    TextView o4;
    LinearLayout o5;

    /* renamed from: p0, reason: collision with root package name */
    FrameLayout f6761p0;
    FrameLayout p1;
    FrameLayout p2;
    Button p3;
    TextView p4;
    FrameLayout p5;

    /* renamed from: q0, reason: collision with root package name */
    View f6762q0;
    FrameLayout q1;
    FrameLayout q2;
    Button q3;
    TextView q4;
    TextView q5;

    /* renamed from: r0, reason: collision with root package name */
    FrameLayout f6763r0;
    FrameLayout r1;
    TargetView r2;
    Button r3;
    TextView r4;
    TextView r5;

    /* renamed from: s0, reason: collision with root package name */
    View f6764s0;
    FrameLayout s1;
    FrameLayout s2;
    Button s3;
    TextView s4;
    FrameLayout s5;

    /* renamed from: t0, reason: collision with root package name */
    FrameLayout f6765t0;
    TextView t1;
    TargetView t2;
    FrameLayout t3;
    TextView t4;
    private C0564a t5;
    BroadcastReceiver t6;

    /* renamed from: u0, reason: collision with root package name */
    FrameLayout f6766u0;
    FrameLayout u1;
    FrameLayout u2;
    View u3;
    TextView u4;
    BroadcastReceiver u6;

    /* renamed from: v0, reason: collision with root package name */
    FrameLayout f6767v0;
    Button v1;
    TextView v2;
    FrameLayout v3;
    TextView v4;
    Handler v5;

    /* renamed from: w0, reason: collision with root package name */
    TextView f6768w0;
    FrameLayout w1;
    ViewGrid w2;
    TextView w3;
    TextView w4;

    /* renamed from: x0, reason: collision with root package name */
    TextView f6769x0;
    Button x1;
    FrameLayout x2;
    TextView x3;
    FrameLayout x4;
    Button[] x6;
    n0.S x7;

    /* renamed from: y0, reason: collision with root package name */
    TextView f6770y0;
    FrameLayout y1;
    FrameLayout y2;
    ImageView y3;
    FrameLayout y4;

    /* renamed from: z0, reason: collision with root package name */
    TextView f6771z0;
    TextView z1;
    FrameLayout z2;
    TextView z3;
    TextView z4;

    /* renamed from: g0, reason: collision with root package name */
    int f6750g0 = 0;

    /* renamed from: j0, reason: collision with root package name */
    private boolean f6755j0 = false;

    /* renamed from: k0, reason: collision with root package name */
    private boolean f6756k0 = true;

    /* renamed from: l0, reason: collision with root package name */
    private boolean f6757l0 = false;
    int u5 = 18792;
    boolean w5 = false;
    boolean x5 = false;
    boolean y5 = false;
    boolean z5 = false;
    boolean A5 = false;
    boolean B5 = false;
    int C5 = 1;
    int D5 = 1;
    private float F5 = 0.0f;
    private boolean G5 = false;
    boolean H5 = false;
    boolean I5 = false;
    int J5 = -1;
    int K5 = -1;
    int L5 = 0;
    int M5 = 0;
    int N5 = 0;
    int O5 = 0;
    int P5 = 0;
    int Q5 = 0;
    int R5 = 0;
    int S5 = 0;
    boolean T5 = false;
    Date U5 = new Date();
    boolean V5 = false;
    int W5 = 0;
    int X5 = 0;
    Date Y5 = new Date();
    int Z5 = 250;
    int a6 = 1000;
    Date b6 = new Date();
    boolean c6 = false;
    boolean d6 = false;
    boolean e6 = false;
    boolean f6 = false;
    boolean g6 = false;
    boolean h6 = false;
    boolean i6 = false;
    boolean j6 = false;
    boolean k6 = false;
    boolean l6 = false;
    boolean m6 = false;
    boolean n6 = false;
    Point o6 = new Point();
    Point p6 = new Point();
    Point q6 = null;
    boolean r6 = false;
    boolean s6 = false;
    LayoutTransition v6 = new LayoutTransition();
    boolean w6 = false;
    boolean y6 = false;
    private boolean z6 = true;
    private boolean B6 = false;
    private final int C6 = 350;
    final float D6 = q0.T.y(8.0f);
    final float E6 = q0.T.y(9.0f);
    final float F6 = q0.T.y(18.0f);
    boolean G6 = false;
    Timer H6 = new Timer();
    Date I6 = new Date();
    boolean K6 = false;
    public boolean L6 = false;
    boolean M6 = false;
    int N6 = 0;
    boolean O6 = false;
    Timer P6 = new Timer();
    Point Q6 = null;
    Point R6 = null;
    Point S6 = null;
    RenderScript T6 = null;
    Bitmap U6 = null;
    Bitmap V6 = null;
    Bitmap W6 = null;
    Bitmap X6 = null;
    private Timer Y6 = new Timer();
    private Date Z6 = new Date();
    String e7 = "";
    Date f7 = new Date();
    long g7 = 0;
    boolean h7 = false;
    ArrayList i7 = new ArrayList();
    ArrayList j7 = new ArrayList();
    private FrameLayout k7 = null;
    boolean m7 = false;
    LinkedHashMap n7 = new LinkedHashMap();
    int o7 = -1;
    boolean p7 = false;
    Size q7 = new Size(1280, 720);
    float r7 = 1.0f;
    float s7 = 1.0f;
    float t7 = 0.0f;
    float u7 = 1.33f;
    public boolean v7 = false;
    private boolean w7 = false;
    int y7 = -1;
    s0.r z7 = null;
    s0.e0 A7 = null;
    C0601E B7 = null;
    s0.L C7 = null;
    C0613i D7 = null;
    private String E7 = "";
    private String F7 = "";
    private String G7 = "";
    private String H7 = "";
    private String I7 = "";
    Date J7 = new Date();
    View K7 = null;
    Date L7 = new Date();
    String M7 = "";
    boolean N7 = false;
    boolean O7 = false;
    boolean P7 = false;
    String Q7 = "";
    boolean R7 = false;
    boolean S7 = false;
    private boolean T7 = false;

    static /* synthetic */ class A {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6772a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f6773b;

        static {
            int[] iArr = new int[T.i.values().length];
            f6773b = iArr;
            try {
                iArr[T.i.FOCUSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6773b[T.i.NOT_FOCUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6773b[T.i.FOCUSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6773b[T.i.FOCUS_FAILED_LOCKED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6773b[T.i.FOCUS_FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[T.h.values().length];
            f6772a = iArr2;
            try {
                iArr2[T.h.FLASH_OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6772a[T.h.FLASH_ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6772a[T.h.FLASH_AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6772a[T.h.FLASH_TORCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    class B implements Runnable {
        B() {
        }

        @Override // java.lang.Runnable
        public void run() {
            x5.this.ye();
            x5.this.v5.postDelayed(this, 1000L);
        }
    }

    class C implements View.OnTouchListener {
        C() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() throws Resources.NotFoundException {
            x5 x5Var;
            Point point;
            Point point2;
            if (x5.this.l7 == null || x5.this.l7.d0() != 0 || !x5.this.l7.n() || (point = (x5Var = x5.this).o6) == null || (point2 = x5Var.q6) == null) {
                return;
            }
            if (((float) Math.sqrt(Math.abs(Math.pow(point2.x - point.x, 2.0d) - Math.pow(point2.y - point.y, 2.0d)))) <= 8.0d) {
                x5 x5Var2 = x5.this;
                x5Var2.V5 = true;
                x5Var2.n8(true);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x0176  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r17, android.view.MotionEvent r18) throws android.content.res.Resources.NotFoundException {
            /*
                Method dump skipped, instructions count: 969
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.x5.C.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    class D implements View.OnTouchListener {
        D() {
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0078  */
        @Override // android.view.View.OnTouchListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouch(android.view.View r9, android.view.MotionEvent r10) {
            /*
                Method dump skipped, instructions count: 422
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.x5.D.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    class E implements View.OnTouchListener {
        E() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0 && action != 2) {
                return true;
            }
            float x2 = motionEvent.getX() / x5.this.f6760o0.getWidth();
            if (q0.T.m1(x5.this.C5)) {
                x2 = 1.0f - (motionEvent.getY() / x5.this.f6760o0.getHeight());
            }
            x5.this.dd(Math.max(0.0f, Math.min(1.0f, x2)), false);
            return true;
        }
    }

    class F implements View.OnTouchListener {
        F() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
            MotionEvent motionEventZ1 = q0.T.Z1(view, x5.this.f6765t0, motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                x5 x5Var = x5.this;
                if (!x5Var.A5) {
                    x5Var.w9(false);
                    x5.this.f6765t0.dispatchTouchEvent(motionEventZ1);
                    motionEventZ1.recycle();
                }
            } else if (action == 1) {
                x5.this.f6765t0.dispatchTouchEvent(motionEventZ1);
                motionEventZ1.recycle();
                x5 x5Var2 = x5.this;
                if (x5Var2.w5) {
                    boolean z2 = x5Var2.A5;
                }
            } else if (action == 2) {
                x5 x5Var3 = x5.this;
                if (x5Var3.w5) {
                    boolean zDispatchTouchEvent = x5Var3.f6765t0.dispatchTouchEvent(motionEventZ1);
                    motionEventZ1.recycle();
                    return zDispatchTouchEvent;
                }
            }
            return true;
        }
    }

    class G implements View.OnTouchListener {
        G() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
            x5 x5Var = x5.this;
            if (!x5Var.w5 || (x5Var.A5 && !x5Var.B5)) {
                return false;
            }
            Rect rect = new Rect();
            x5.this.f6761p0.getGlobalVisibleRect(rect);
            int iWidth = rect.left + (rect.width() / 2);
            int iHeight = rect.top + (rect.height() / 2);
            Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect2);
            int i2 = x5.this.C5;
            if (i2 == 0) {
                point.x += rect2.left;
                int iHeight2 = rect2.height();
                int height = view.getHeight();
                point.y = (point.y + height) - (height - iHeight2);
            } else if (i2 == 8) {
                int iWidth2 = rect2.width();
                int width = view.getWidth();
                point.x = (point.x + width) - (width - iWidth2);
                point.y += rect2.top;
            } else {
                point.x += rect2.left;
                point.y += rect2.top;
            }
            float f2 = iWidth - point.x;
            float f3 = iHeight - point.y;
            float fSqrt = (float) Math.sqrt((f2 * f2) + (f3 * f3));
            float width2 = x5.this.f6765t0.getWidth() / 2;
            float width3 = x5.this.f6761p0.getWidth() * 0.75f;
            int action = motionEvent.getAction();
            if (action == 0) {
                x5.this.E5 = new Date();
                x5.this.o7 = C0286o.f5572H;
                return true;
            }
            if (action != 1) {
                if (action == 2 && fSqrt > width3 * 1.15f) {
                    x5.this.Kc(f2, f3);
                }
                return true;
            }
            if (fSqrt > width3 * 1.15f && fSqrt < width2 + q0.T.y(15.0f) && x5.this.Kc(f2, f3) == x5.this.o7 && new Date().getTime() - x5.this.E5.getTime() > 25 && new Date().getTime() - x5.this.E5.getTime() < 300) {
                x5 x5Var2 = x5.this;
                if (!x5Var2.A5) {
                    x5Var2.w9(false);
                }
            }
            return true;
        }
    }

    class H implements View.OnTouchListener {
        H() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
            MotionEvent motionEventZ1 = q0.T.Z1(view, x5.this.f6766u0, motionEvent);
            int action = motionEvent.getAction();
            if (action == 0) {
                x5 x5Var = x5.this;
                if (!x5Var.A5) {
                    x5Var.C9(false);
                    x5.this.f6766u0.dispatchTouchEvent(motionEventZ1);
                    motionEventZ1.recycle();
                }
            } else if (action == 1) {
                x5.this.f6766u0.dispatchTouchEvent(motionEventZ1);
                motionEventZ1.recycle();
                x5 x5Var2 = x5.this;
                if (x5Var2.x5) {
                    boolean z2 = x5Var2.A5;
                }
            } else if (action == 2) {
                x5 x5Var3 = x5.this;
                if (x5Var3.x5) {
                    boolean zDispatchTouchEvent = x5Var3.f6766u0.dispatchTouchEvent(motionEventZ1);
                    motionEventZ1.recycle();
                    return zDispatchTouchEvent;
                }
            }
            return true;
        }
    }

    public enum I {
        FOCUS,
        FLASH,
        WHITE_BALANCE,
        ISO,
        SHUTTER,
        VX
    }

    public interface J {
        boolean A();

        int A0();

        void D();

        void E0(boolean z2, boolean z3);

        void F(PointF pointF);

        int F0();

        void G();

        Integer K0();

        void L();

        boolean N();

        void O();

        void O0();

        void P();

        long Q();

        void Q0(T.j jVar);

        void R0(PointF pointF);

        void T();

        boolean U();

        void V();

        void W0();

        void X(boolean z2);

        void X0();

        boolean Y0();

        boolean a();

        void a1();

        void c(int i2);

        void c1();

        void d();

        int d0();

        void f1();

        boolean g();

        boolean g1();

        void h1();

        void i(int i2);

        boolean i1();

        void l0(boolean z2);

        boolean n();

        void n0();

        void o();

        int o0(T.o oVar, int i2);

        long q0(int i2, int i3);

        boolean s();

        void s0(float f2);

        boolean t();

        int t0(int i2, int i3);

        boolean v();

        void w0(boolean z2);

        void x();
    }

    /* renamed from: p0.x5$a, reason: case insensitive filesystem */
    class ViewOnTouchListenerC0537a implements View.OnTouchListener {
        ViewOnTouchListenerC0537a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws Resources.NotFoundException {
            x5 x5Var = x5.this;
            if (!x5Var.x5 || (x5Var.A5 && !x5Var.B5)) {
                return false;
            }
            Rect rect = new Rect();
            x5.this.f6763r0.getGlobalVisibleRect(rect);
            int iWidth = rect.left + (rect.width() / 2);
            int iHeight = rect.top + (rect.height() / 2);
            Point point = new Point((int) motionEvent.getX(), (int) motionEvent.getY());
            Rect rect2 = new Rect();
            view.getGlobalVisibleRect(rect2);
            int i2 = x5.this.C5;
            if (i2 == 0) {
                point.x += rect2.left;
                point.y += rect2.top;
            } else if (i2 == 8) {
                int iWidth2 = rect2.width();
                int width = view.getWidth();
                int iHeight2 = rect2.height();
                int height = view.getHeight();
                point.x = (point.x + width) - (width - iWidth2);
                point.y = (point.y + height) - (height - iHeight2);
            } else {
                int iWidth3 = rect2.width();
                int width2 = view.getWidth();
                point.x = (point.x + width2) - (width2 - iWidth3);
                point.y += rect2.top;
            }
            float f2 = iWidth - point.x;
            float f3 = iHeight - point.y;
            float fSqrt = (float) Math.sqrt((f2 * f2) + (f3 * f3));
            float width3 = x5.this.f6766u0.getWidth() / 2;
            float width4 = x5.this.f6763r0.getWidth() * 0.75f;
            int action = motionEvent.getAction();
            if (action == 0) {
                x5.this.E5 = new Date();
                x5.this.o7 = C0286o.f5574I;
                return true;
            }
            if (action != 1) {
                if (action == 2 && fSqrt > width4 * 1.15f) {
                    x5.this.Lc(f2, f3);
                }
                return true;
            }
            if (fSqrt > width4 * 1.15f && fSqrt < width3 + q0.T.y(15.0f) && x5.this.Lc(f2, f3) == x5.this.o7 && new Date().getTime() - x5.this.E5.getTime() > 25 && new Date().getTime() - x5.this.E5.getTime() < 300) {
                x5 x5Var2 = x5.this;
                if (!x5Var2.A5) {
                    x5Var2.C9(false);
                }
            }
            return true;
        }
    }

    /* renamed from: p0.x5$b, reason: case insensitive filesystem */
    class ViewOnTouchListenerC0538b implements View.OnTouchListener {
        ViewOnTouchListenerC0538b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            double dFloor;
            int iFloor;
            int action = motionEvent.getAction();
            if (action == 0 || action == 2) {
                motionEvent.getAction();
                motionEvent.setAction(0);
                int i2 = x5.this.C5;
                if (i2 == 0) {
                    iFloor = 4 - ((int) Math.floor(motionEvent.getY() / (r2.f6746c1.getHeight() / 5)));
                } else {
                    if (i2 == 8) {
                        dFloor = Math.floor(motionEvent.getY() / (r2.f6746c1.getHeight() / 5));
                    } else {
                        dFloor = Math.floor(motionEvent.getX() / (r2.f6746c1.getWidth() / 5));
                    }
                    iFloor = (int) dFloor;
                }
                if (iFloor != 0) {
                    if (iFloor != 1) {
                        if (iFloor == 2) {
                            C0569f c0569f = q0.T.f6907a;
                            if (c0569f.f7079j || c0569f.f7081k) {
                                x5.this.Tc(2);
                                x5 x5Var = x5.this;
                                if (!x5Var.f6) {
                                    x5Var.Bc(I.ISO, true);
                                }
                            }
                        } else if (iFloor == 3) {
                            C0569f c0569f2 = q0.T.f6907a;
                            if (c0569f2.f7083l || c0569f2.f7085m) {
                                x5.this.Tc(3);
                                x5 x5Var2 = x5.this;
                                if (!x5Var2.g6) {
                                    x5Var2.Bc(I.SHUTTER, true);
                                }
                            }
                        } else if (iFloor == 4 && q0.T.f6907a.f7087n) {
                            x5.this.Tc(4);
                            x5 x5Var3 = x5.this;
                            if (!x5Var3.c6) {
                                x5Var3.Bc(I.FOCUS, true);
                            }
                        }
                    } else if (q0.T.f6907a.f7026L) {
                        x5.this.Tc(1);
                        x5 x5Var4 = x5.this;
                        if (!x5Var4.e6) {
                            x5Var4.Bc(I.WHITE_BALANCE, true);
                        }
                    }
                } else if (q0.T.f6907a.f7075h) {
                    x5.this.Tc(0);
                    x5 x5Var5 = x5.this;
                    if (!x5Var5.d6) {
                        x5Var5.Bc(I.FLASH, true);
                    }
                }
            }
            return true;
        }
    }

    /* renamed from: p0.x5$c, reason: case insensitive filesystem */
    class ViewOnLongClickListenerC0539c implements View.OnLongClickListener {

        /* renamed from: p0.x5$c$a */
        class a extends TimerTask {
            a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void b() {
                if (new Date().getTime() - x5.this.I6.getTime() < 166 || !x5.this.l7.U()) {
                    return;
                }
                x5.this.I6 = new Date();
                x5 x5Var = x5.this;
                x5Var.Z6(x5Var.L1);
                x5.this.K4.setText("" + (C0286o.f5593R0 + 1));
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (x5.this.H6 == null) {
                    cancel();
                }
                AbstractActivityC0157u abstractActivityC0157uK = x5.this.K();
                if (abstractActivityC0157uK != null) {
                    abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.y5
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6830a.b();
                        }
                    });
                }
            }
        }

        ViewOnLongClickListenerC0539c() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            if (C0286o.f5574I == 0 && !C0286o.f5657t0 && C0286o.f5642m.e("USER_PREFS_PHOTO_MODE") != T.k.BRACKET.d()) {
                x5 x5Var = x5.this;
                x5Var.G6 = true;
                x5Var.j2.setVisibility(0);
                x5.this.j2.setIndeterminate(true);
                x5.this.k2.setAlpha(0.33f);
                x5.this.H6 = new Timer();
                x5.this.H6.scheduleAtFixedRate(new a(), 0L, 16L);
                if (x5.this.l7 != null) {
                    x5.this.l7.X0();
                    x5.this.J4.setVisibility(0);
                    x5.this.x4.setAlpha(0.0f);
                }
            }
            return true;
        }
    }

    /* renamed from: p0.x5$d, reason: case insensitive filesystem */
    class ViewOnTouchListenerC0540d implements View.OnTouchListener {
        ViewOnTouchListenerC0540d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            x5.this.l7.O();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(float f2, float f3) {
            x5.this.J4.animate().translationXBy(-f2).translationYBy(-f3).setDuration(0L);
            x5.this.J4.setAlpha(1.0f);
            x5.this.J4.setVisibility(8);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(final float f2, final float f3) {
            x5.this.J4.animate().setDuration(C0286o.f5606Y).alpha(0.0f).setStartDelay(C0286o.f5602W).withEndAction(new Runnable() { // from class: p0.B5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6182a.e(f2, f3);
                }
            });
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                x5.this.k7();
                x5.this.s6 = true;
                return false;
            }
            if (action == 1 || action == 3) {
                x5.this.H6.cancel();
                x5 x5Var = x5.this;
                boolean z2 = x5Var.G6;
                x5Var.G6 = false;
                if (x5Var.l7 != null) {
                    x5.this.v5.postDelayed(new Runnable() { // from class: p0.z5
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6838a.d();
                        }
                    }, 250L);
                    if (z2) {
                        final float f2 = C0286o.f5578K * (-40.0f);
                        final float f3 = 0.0f;
                        if (!q0.T.m1(x5.this.C5)) {
                            f3 = f2;
                            f2 = 0.0f;
                        } else if (x5.this.C5 == 8) {
                            f2 *= -1.0f;
                        }
                        x5.this.J4.clearAnimation();
                        x5.this.J4.animate().setDuration(C0286o.f5602W).alpha(1.0f).translationXBy(f2).translationYBy(f3).setInterpolator(new DecelerateInterpolator(1.25f)).withEndAction(new Runnable() { // from class: p0.A5
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f6171a.f(f2, f3);
                            }
                        });
                        x5.this.x4.animate().alpha(1.0f).setDuration(C0286o.f5602W).setStartDelay(C0286o.f5602W);
                    }
                }
            }
            return false;
        }
    }

    /* renamed from: p0.x5$e, reason: case insensitive filesystem */
    class ViewOnLongClickListenerC0541e implements View.OnLongClickListener {
        ViewOnLongClickListenerC0541e() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            x5 x5Var = x5.this;
            boolean z2 = x5Var.I5;
            x5Var.I5 = !z2;
            if (z2) {
                x5Var.D2.setVisibility(8);
                return true;
            }
            x5Var.D2.setVisibility(0);
            return true;
        }
    }

    /* renamed from: p0.x5$f, reason: case insensitive filesystem */
    class ViewOnLongClickListenerC0542f implements View.OnLongClickListener {
        ViewOnLongClickListenerC0542f() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            x5.this.Nd();
            return true;
        }
    }

    /* renamed from: p0.x5$g, reason: case insensitive filesystem */
    class RunnableC0543g implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Date f6795a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f6796b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f6797c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f6798d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f6799e;

        RunnableC0543g(Date date, float f2, float f3, float f4, long j2) {
            this.f6795a = date;
            this.f6796b = f2;
            this.f6797c = f3;
            this.f6798d = f4;
            this.f6799e = j2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float time = (new Date().getTime() - this.f6795a.getTime()) * 4.0f;
            float f2 = this.f6796b;
            x5.this.Bd(f2 + ((this.f6797c - f2) * Math.min(1.0f, time / 1000.0f)), true, false);
            if (time < this.f6798d * 1000.0f) {
                x5.this.v5.postDelayed(this, this.f6799e);
            } else {
                x5.this.Bd(this.f6797c, true, false);
            }
        }
    }

    /* renamed from: p0.x5$h, reason: case insensitive filesystem */
    class C0544h extends T.e {
        C0544h() {
        }

        @Override // q0.T.e
        public void a(AdapterView adapterView, View view, int i2, long j2) {
            x5.this.g8(adapterView, i2, j2, false);
        }
    }

    /* renamed from: p0.x5$i, reason: case insensitive filesystem */
    class C0545i extends T.e {
        C0545i() {
        }

        @Override // q0.T.e
        public void a(AdapterView adapterView, View view, int i2, long j2) {
            x5.this.g8(adapterView, i2, j2, false);
        }
    }

    /* renamed from: p0.x5$j, reason: case insensitive filesystem */
    class C0546j extends T.e {
        C0546j() {
        }

        @Override // q0.T.e
        public void a(AdapterView adapterView, View view, int i2, long j2) {
            x5.this.g8(adapterView, i2, j2, false);
        }
    }

    class k extends BroadcastReceiver {
        k() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            x5.this.be(intent);
        }
    }

    class l implements View.OnTouchListener {
        l() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return false;
        }
    }

    class m implements View.OnTouchListener {
        m() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (!q0.T.f6907a.f7028M) {
                return false;
            }
            motionEvent.getY();
            float fMax = Math.max(0.0f, Math.min(motionEvent.getX() / x5.this.Q4.getWidth(), 1.0f));
            if (q0.T.m1(x5.this.C5)) {
                fMax = 1.0f - Math.max(0.0f, Math.min(motionEvent.getY() / x5.this.Q4.getHeight(), 1.0f));
                motionEvent.getX();
                if (x5.this.C5 == 8) {
                    q0.T.y(60.0f);
                }
            }
            int action = motionEvent.getAction();
            if (action == 0 || action == 1 || action == 2 || action == 3) {
                x5.this.Q4.setPercent(fMax);
                C0272a c0272aK0 = q0.T.k0();
                int i2 = c0272aK0.f5524e;
                int i3 = ((int) (((int) ((fMax * 8400.0f) + 1500.0f)) / 100.0f)) * 100;
                c0272aK0.f5524e = i3;
                if (!x5.this.f6756k0) {
                    x5.this.nd();
                    q0.T.P1(C0286o.f5572H, c0272aK0);
                }
                if (x5.this.f6755j0 && !x5.this.f6756k0 && i2 != i3) {
                    x5.this.l7.d();
                }
            }
            return true;
        }
    }

    class n implements View.OnClickListener {
        n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            C0286o.f5657t0 = true;
            x5 x5Var = x5.this;
            if (view == x5Var.E4) {
                C0286o.f5657t0 = false;
            } else if (view == x5Var.F4) {
                C0286o.f5661v0 = 1;
            } else if (view == x5Var.G4) {
                C0286o.f5661v0 = 2;
            } else if (view == x5Var.H4) {
                C0286o.f5661v0 = 3;
            } else if (view == x5Var.I4) {
                C0286o.f5661v0 = 4;
            }
            C0286o.f5639k0 = 1.0f;
            x5.this.Zc(0, false);
            C0286o.f5642m.l("USER_PREFS_PHOTO_MODE", T.k.PHOTO.d());
            C0286o.f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", 0);
            x5.this.x7(I.VX, true, false);
            x5.this.yd();
            x5.this.Oc(false, false);
        }
    }

    class o implements ValueAnimator.AnimatorUpdateListener {
        o() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            x5.this.e3.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            x5.this.f3.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    class p implements ValueAnimator.AnimatorUpdateListener {
        p() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            x5.this.e3.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            x5.this.f3.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    class q implements ValueAnimator.AnimatorUpdateListener {
        q() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            x5.this.f6744a1.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
            x5.this.f6744a1.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    class r implements View.OnTouchListener {
        r() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class s extends TimerTask {
        s() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            x5.this.O2.setText("" + x5.this.N6);
            if (q0.T.V0() > 3) {
                if (q0.T.V0() == 3) {
                    x5 x5Var = x5.this;
                    int i2 = x5Var.N6;
                    if (i2 == 1) {
                        x5Var.l7.c(R.raw.countdownbeephigh);
                    } else if (i2 == 2) {
                        x5Var.l7.c(R.raw.countdownbeeplow);
                    }
                } else if (q0.T.V0() > 3) {
                    x5 x5Var2 = x5.this;
                    int i3 = x5Var2.N6;
                    if (i3 == 1) {
                        x5Var2.l7.c(R.raw.countdownbeephigh);
                    } else if (i3 == 3 || i3 == 2) {
                        x5Var2.l7.c(R.raw.countdownbeeplow);
                    }
                }
            }
            x5 x5Var3 = x5.this;
            int i4 = x5Var3.N6 - 1;
            x5Var3.N6 = i4;
            if (i4 < 0) {
                x5Var3.s7();
                x5.this.K1.performClick();
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AbstractActivityC0157u abstractActivityC0157uK;
            if (x5.this.P6 == null) {
                cancel();
            }
            if (x5.this.f6754i0 == null || (abstractActivityC0157uK = x5.this.K()) == null) {
                return;
            }
            abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.C5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6193a.b();
                }
            });
        }
    }

    class t extends TimerTask {
        t() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(float f2, int i2) {
            if (x5.this.A8()) {
                float f3 = f2 / 1000.0f;
                if (i2 >= 9999000) {
                    TextView textView = x5.this.d3;
                    StringBuilder sb = new StringBuilder();
                    sb.append(String.format(f3 < 10.0f ? "%.1f" : "%.0f", Float.valueOf(f3)));
                    sb.append(" ");
                    sb.append(x5.this.q0(R.string.seconds_abbrev).toUpperCase());
                    textView.setText(sb.toString());
                    return;
                }
                float fMax = Math.max(0.0f, (i2 / 1000) - f3);
                TextView textView2 = x5.this.d3;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(String.format(fMax < 10.0f ? "%.1f" : "%.0f", Float.valueOf(fMax)));
                sb2.append(" ");
                sb2.append(x5.this.q0(R.string.seconds_abbrev).toUpperCase());
                textView2.setText(sb2.toString());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(float f2, float f3, int i2) {
            x5.this.K1.setCountdownPercent(f2);
            if (f3 >= i2) {
                x5.this.K1.performClick();
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (x5.this.Y6 == null) {
                cancel();
            }
            if (x5.this.f6754i0 == null) {
                return;
            }
            final float time = new Date().getTime() - x5.this.Z6.getTime();
            final int i2 = q0.T.f6917k[C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_TIME_INDEX")] * 1000;
            ((AbstractActivityC0157u) x5.this.f6754i0).runOnUiThread(new Runnable() { // from class: p0.D5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6203a.c(time, i2);
                }
            });
            if (i2 < 9999000) {
                float f2 = i2;
                final float fMin = Math.min(Math.max(0.0f, 1.0f - (time / f2)), 1.0f);
                ((AbstractActivityC0157u) x5.this.f6754i0).runOnUiThread(new Runnable() { // from class: p0.E5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6214a.d(fMin, time, i2);
                    }
                });
                if (time >= f2) {
                    cancel();
                }
            }
        }
    }

    class u extends TimerTask {
        u() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            int iA0 = x5.this.l7.A0();
            long time = new Date().getTime() - x5.this.a7.getTime();
            x5.this.K2.setText("[" + iA0 + "]");
            x5.this.E2.setText(String.format("%02d:%02d:%02d", Long.valueOf((time / 3600000) % 24), Long.valueOf((time / 60000) % 60), Long.valueOf((time / 1000) % 60)));
            int iE = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_DURATION_INDEX");
            int[] iArr = q0.T.f6915i;
            if (iE >= iArr.length - 1) {
                x5.this.L2.setText(q0.T.X1(-1));
                return;
            }
            long jAbs = Math.abs(time - (iArr[C0286o.f5642m.e("USER_PREFS_TIMELAPSE_DURATION_INDEX")] * 60000)) + 1000;
            x5.this.L2.setText(String.format("%02d:%02d:%02d", Long.valueOf((jAbs / 3600000) % 24), Long.valueOf((jAbs / 60000) % 60), Long.valueOf((jAbs / 1000) % 60)));
            if (time >= iArr[C0286o.f5642m.e("USER_PREFS_TIMELAPSE_DURATION_INDEX")] * 60000) {
                x5.this.K1.performClick();
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (x5.this.b7 == null) {
                cancel();
            }
            if (x5.this.f6754i0 == null) {
                return;
            }
            ((AbstractActivityC0157u) x5.this.f6754i0).runOnUiThread(new Runnable() { // from class: p0.F5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6230a.b();
                }
            });
        }
    }

    class v extends BroadcastReceiver {
        v() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean z2 = C0286o.f5651q0;
            if (intent.hasExtra("state")) {
                if (C0286o.f5651q0 && intent.getIntExtra("state", 0) == 0) {
                    if (!x5.this.y8()) {
                        C0286o.f5651q0 = false;
                    }
                } else if (!C0286o.f5651q0 && intent.getIntExtra("state", 0) == 1) {
                    C0286o.f5651q0 = true;
                    if (Build.VERSION.SDK_INT >= 33 && x5.this.x8() && !C0564a.f(x5.this.f6754i0)) {
                        C0286o.f5651q0 = false;
                    }
                }
            }
            x5.this.od();
            if (z2 != C0286o.f5651q0) {
                int i2 = C0286o.f5574I;
                if (i2 == 1 || i2 == 2) {
                    x5.this.l7.E0(false, true);
                }
            }
        }
    }

    class w extends TimerTask {
        w() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            long time = new Date().getTime() - x5.this.c7.getTime();
            x5 x5Var = x5.this;
            long time2 = (time - x5Var.g7) - (x5Var.h7 ? new Date().getTime() - x5.this.f7.getTime() : 0L);
            x5.this.E2.setText(String.format("%02d:%02d:%02d", Long.valueOf((time2 / 3600000) % 24), Long.valueOf((time2 / 60000) % 60), Long.valueOf((time2 / 1000) % 60)));
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (x5.this.d7 == null) {
                cancel();
            }
            if (x5.this.f6754i0 == null) {
                return;
            }
            ((AbstractActivityC0157u) x5.this.f6754i0).runOnUiThread(new Runnable() { // from class: p0.G5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6237a.b();
                }
            });
        }
    }

    class x implements View.OnTouchListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f6817a;

        x(View view) {
            this.f6817a = view;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) throws NumberFormatException {
            if (motionEvent.getAction() == 0) {
                this.f6817a.cancelPendingInputEvents();
            }
            if (motionEvent.getAction() == 1) {
                x5.this.s8();
            }
            return true;
        }
    }

    class y extends TimerTask {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Date f6819a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6820b;

        y(Date date, int i2) {
            this.f6819a = date;
            this.f6820b = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(float f2) {
            x5.this.K1.setCountdownPercent(f2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            x5.this.K1.b();
            x5.this.K1.setEnabled(true);
            x5.this.F2.setEnabled(true);
            if (q0.T.f6907a.f7065d) {
                x5.this.f6749f1.setEnabled(true);
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (x5.this.f6754i0 == null) {
                cancel();
                x5.this.T7 = false;
                return;
            }
            float time = new Date().getTime() - this.f6819a.getTime();
            final float fMin = Math.min(Math.max(0.0f, 1.0f - (time / this.f6820b)), 1.0f);
            ((AbstractActivityC0157u) x5.this.f6754i0).runOnUiThread(new Runnable() { // from class: p0.H5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6242a.c(fMin);
                }
            });
            if (time >= this.f6820b || x5.this.S7) {
                x5 x5Var = x5.this;
                x5Var.S7 = false;
                ((AbstractActivityC0157u) x5Var.f6754i0).runOnUiThread(new Runnable() { // from class: p0.I5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6248a.d();
                    }
                });
                x5.this.T7 = false;
                cancel();
            }
        }
    }

    class z extends TimerTask {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Date f6822a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f6823b;

        z(Date date, int i2) {
            this.f6822a = date;
            this.f6823b = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c(float f2) {
            x5.this.k4.setCountdownPercent(f2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            x5.this.k4.setVisibility(8);
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (x5.this.f6754i0 == null) {
                cancel();
                return;
            }
            float time = new Date().getTime() - this.f6822a.getTime();
            final float fMin = Math.min(Math.max(0.0f, 1.0f - (time / this.f6823b)), 1.0f);
            ((AbstractActivityC0157u) x5.this.f6754i0).runOnUiThread(new Runnable() { // from class: p0.J5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6257a.c(fMin);
                }
            });
            if (time >= this.f6823b) {
                x5.this.k4.b();
                ((AbstractActivityC0157u) x5.this.f6754i0).runOnUiThread(new Runnable() { // from class: p0.K5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6264a.d();
                    }
                });
                cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Aa(View view) throws Resources.NotFoundException {
        C0286o.f5647o0 = false;
        rd(1, 0, false);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ab() {
        this.A5 = false;
        this.B5 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01df  */
    /* renamed from: Ac, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s9(final android.widget.AdapterView r15, final int r16, final long r17, final boolean r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 630
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.s9(android.widget.AdapterView, int, long, boolean):void");
    }

    private void Ad() {
        int i2 = q0.T.k0().f5523d;
        View[] viewArr = {this.n1, this.o1, this.p1, this.q1, this.r1, this.s1, this.v1};
        q0.T.Q(viewArr);
        for (int i3 = 0; i3 < 7; i3++) {
            q0.T.L1(viewArr[i3], this.f6754i0, T.f.UNSET, false);
        }
        if (!q0.T.f6907a.f7074g0.contains(2)) {
            q0.T.J(new View[]{this.o1});
        }
        if (!q0.T.f6907a.f7074g0.contains(3)) {
            q0.T.J(new View[]{this.p1});
        }
        if (!q0.T.f6907a.f7074g0.contains(5)) {
            q0.T.J(new View[]{this.q1});
        }
        if (!q0.T.f6907a.f7074g0.contains(6)) {
            q0.T.J(new View[]{this.r1});
        }
        if (!q0.T.f6907a.f7028M) {
            q0.T.J(new View[]{this.s1});
        }
        this.N4.setVisibility(0);
        this.P4.setVisibility(8);
        if (i2 == 2) {
            q0.T.L1(this.o1, this.f6754i0, T.f.SET, false);
        } else if (i2 == 3) {
            q0.T.L1(this.p1, this.f6754i0, T.f.SET, false);
        } else if (i2 == 5) {
            q0.T.L1(this.q1, this.f6754i0, T.f.SET, false);
        } else if (i2 == 6) {
            q0.T.L1(this.r1, this.f6754i0, T.f.SET, false);
        } else if (i2 != 6500) {
            q0.T.L1(this.n1, this.f6754i0, T.f.SET, false);
        } else {
            q0.T.L1(this.s1, this.f6754i0, T.f.SET, false);
            this.N4.setVisibility(8);
            this.P4.setVisibility(0);
            this.Q4.setPercent((q0.T.k0().f5524e - 1500) / 8400.0f);
        }
        if (C0286o.f5647o0) {
            q0.T.L1(this.v1, this.f6754i0, T.f.SET, false);
        }
        this.v1.setTypeface(Typeface.MONOSPACE);
        de();
        nd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ae, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void cc() {
        if (Z7() == null) {
            this.v5.postDelayed(new Runnable() { // from class: p0.Q4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6310a.cc();
                }
            }, 250L);
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.C2.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.B2.getLayoutParams();
        FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.c4.getLayoutParams();
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.X1.getLayoutParams();
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.Y1.getLayoutParams();
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) this.k5.getLayoutParams();
        Point pointB1 = q0.T.b1(this.f6728K0, this.f6758m0);
        Point pointB12 = q0.T.b1(this.l2, this.f6758m0);
        this.m2.setVisibility(8);
        xb();
        this.E2.setTextColor(C0286o.f5560B);
        this.K2.setTextColor(C0286o.f5560B);
        this.L2.setTextColor(C0286o.f5560B);
        this.d5.setVisibility(8);
        int i2 = C0286o.f5574I;
        if (i2 != 1 && i2 != 2 && i2 != 4) {
            this.Y3.setVisibility(8);
            this.d5.setVisibility(8);
        } else if (q0.T.m1(this.C5)) {
            this.Y3.getLayoutParams().width = -1;
            this.Y3.getLayoutParams().height = (int) q0.T.y(110.0f);
            this.Y3.setVisibility(8);
            if (C0286o.f5574I != 4 && C0286o.f5642m.e("AUDIO_METER_MODE") == 1) {
                this.d5.setVisibility(0);
            }
            if (!this.x5 && !this.w5) {
                this.m2.setVisibility(0);
            }
        } else {
            this.Y3.getLayoutParams().width = (int) q0.T.y(110.0f);
            this.Y3.getLayoutParams().height = -1;
            this.Y3.setVisibility(0);
            if (C0286o.f5574I != 4 && C0286o.f5642m.e("AUDIO_METER_MODE") == 1) {
                this.d5.setVisibility(0);
            }
            this.m2.setVisibility(0);
        }
        int i3 = this.C5;
        if (i3 == 0) {
            this.O2.setTranslationX(this.t7);
            this.O2.setTranslationY(0.0f);
            this.m2.setTranslationX(this.t7);
            this.m2.setTranslationY(this.D6);
            this.m2.setBackgroundColor(C0286o.f5652r);
            if (C0286o.f5574I == 4 && E8()) {
                this.m2.setBackgroundColor(C0286o.f5650q);
                this.E2.setTextColor(C0286o.f5562C);
                this.K2.setTextColor(C0286o.f5562C);
                this.L2.setTextColor(C0286o.f5562C);
            } else if (a()) {
                this.m2.setBackgroundColor(C0286o.f5570G);
            }
            layoutParams2.width = (int) q0.T.y(120.0f);
            layoutParams2.height = (int) q0.T.y(33.5f);
            layoutParams2.gravity = 83;
            layoutParams3.gravity = 51;
            layoutParams4.gravity = 51;
            layoutParams5.gravity = 51;
            layoutParams6.gravity = 51;
            this.f6728K0.getWidth();
            int i4 = pointB12.x;
            ((LinearLayout.LayoutParams) this.b4.getLayoutParams()).gravity = 3;
            ((LinearLayout.LayoutParams) this.d4.getLayoutParams()).gravity = 3;
            Point pointB13 = q0.T.b1(this.A2, this.f6758m0);
            float width = (pointB13.y - this.g3.getWidth()) - this.F6;
            Point pointB14 = q0.T.b1(this.f6744a1, this.f6758m0);
            float width2 = (pointB14.y - this.g3.getWidth()) - this.F6;
            View view = this.g3;
            if (width >= width2) {
                width = width2;
            }
            view.setTranslationX(width);
            float f2 = i4;
            this.g3.setTranslationY(f2);
            ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).gravity = 53;
            ((FrameLayout.LayoutParams) this.w1.getLayoutParams()).gravity = 53;
            ((FrameLayout.LayoutParams) this.y1.getLayoutParams()).gravity = 53;
            ((FrameLayout.LayoutParams) this.x4.getLayoutParams()).gravity = 21;
            float width3 = ((pointB14.y - this.a5.getWidth()) - this.F6) + this.g3.getWidth();
            float width4 = ((pointB13.y - this.a5.getWidth()) - this.F6) + this.g3.getWidth();
            TextView textView = this.a5;
            if (width4 < width3) {
                width3 = width4;
            }
            textView.setTranslationX(width3);
            this.a5.setTranslationY(f2);
            ((FrameLayout.LayoutParams) this.J4.getLayoutParams()).gravity = 21;
            this.J4.setTranslationX(this.x4.getTranslationX());
            this.J4.setTranslationY(this.x4.getTranslationY());
            this.d5.getLayoutParams().width = (int) N7();
            this.d5.getLayoutParams().height = -1;
            ((FrameLayout.LayoutParams) this.d5.getLayoutParams()).gravity = 85;
            this.d5.setTranslationX(r2.getLayoutParams().width);
            this.d5.setTranslationY(0.0f);
            this.d5.setOrientation(0);
            this.i5.getLayoutParams().width = 0;
            this.i5.getLayoutParams().height = -1;
            this.j5.getLayoutParams().width = 0;
            this.j5.getLayoutParams().height = -1;
            ((LinearLayout.LayoutParams) this.b5.getLayoutParams()).gravity = 51;
            LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) this.b5.getLayoutParams();
            float f3 = C0286o.f5578K;
            layoutParams7.setMargins((int) (f3 * 0.5d), (int) (f3 * (-1.0f)), 0, 0);
            layoutParams.width = (int) q0.T.y(130.0f);
            layoutParams.height = (int) q0.T.y(30.0f);
            layoutParams.gravity = 21;
            return;
        }
        if (i3 != 8) {
            this.O2.setTranslationX(0.0f);
            this.O2.setTranslationY(this.t7);
            this.m2.setTranslationX(0.0f);
            this.m2.setTranslationY((q0.T.y(46.0f) - this.m2.getLayoutParams().height) / 2.0f);
            this.m2.setBackgroundColor(0);
            if (C0286o.f5574I == 4 && E8()) {
                this.m2.setBackgroundColor(C0286o.f5650q);
                this.E2.setTextColor(C0286o.f5562C);
                this.K2.setTextColor(C0286o.f5562C);
                this.L2.setTextColor(C0286o.f5562C);
            } else if (a()) {
                this.m2.setBackgroundColor(C0286o.f5570G);
            }
            layoutParams2.width = (int) q0.T.y(100.0f);
            layoutParams2.height = (int) q0.T.y(33.5f);
            layoutParams2.gravity = 83;
            layoutParams3.gravity = 51;
            layoutParams4.gravity = 51;
            layoutParams5.gravity = 51;
            layoutParams6.gravity = 51;
            float height = this.x2.getHeight() + this.E6;
            this.f6728K0.getHeight();
            ((LinearLayout.LayoutParams) this.b4.getLayoutParams()).gravity = 3;
            ((LinearLayout.LayoutParams) this.d4.getLayoutParams()).gravity = 3;
            this.g3.setTranslationX((pointB12.y + this.l2.getWidth()) - this.F6);
            float height2 = pointB12.x + this.l2.getHeight() + this.F6;
            View view2 = this.g3;
            if (height <= height2) {
                height = height2;
            }
            view2.setTranslationY(height);
            ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).gravity = 85;
            ((FrameLayout.LayoutParams) this.w1.getLayoutParams()).gravity = 85;
            ((FrameLayout.LayoutParams) this.y1.getLayoutParams()).gravity = 85;
            ((FrameLayout.LayoutParams) this.x4.getLayoutParams()).gravity = 81;
            this.a5.setTranslationX((pointB12.y + this.l2.getWidth()) - this.a5.getWidth());
            this.a5.setTranslationY(this.c4.getTranslationY());
            ((FrameLayout.LayoutParams) this.J4.getLayoutParams()).gravity = 81;
            this.J4.setTranslationX(this.x4.getTranslationX());
            this.J4.setTranslationY(this.x4.getTranslationY());
            this.d5.getLayoutParams().width = -1;
            this.d5.getLayoutParams().height = (int) N7();
            ((FrameLayout.LayoutParams) this.d5.getLayoutParams()).gravity = 83;
            this.d5.setTranslationX(0.0f);
            this.d5.setTranslationY(r2.getLayoutParams().height);
            this.d5.setOrientation(1);
            this.i5.getLayoutParams().width = -1;
            this.i5.getLayoutParams().height = 0;
            this.j5.getLayoutParams().width = -1;
            this.j5.getLayoutParams().height = 0;
            ((LinearLayout.LayoutParams) this.b5.getLayoutParams()).gravity = 51;
            LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) this.b5.getLayoutParams();
            float f4 = C0286o.f5578K;
            layoutParams8.setMargins((int) (f4 * 0.5d), (int) (f4 * (-1.0f)), 0, 0);
            layoutParams.width = (int) q0.T.y(130.0f);
            layoutParams.height = (int) q0.T.y(30.0f);
            layoutParams.gravity = 81;
            return;
        }
        this.O2.setTranslationX(this.t7);
        this.O2.setTranslationY(0.0f);
        this.m2.setTranslationX(this.t7);
        this.m2.setTranslationY(this.D6);
        this.m2.setBackgroundColor(C0286o.f5652r);
        if (C0286o.f5574I == 4 && E8()) {
            this.m2.setBackgroundColor(C0286o.f5650q);
            this.E2.setTextColor(C0286o.f5562C);
            this.K2.setTextColor(C0286o.f5562C);
            this.L2.setTextColor(C0286o.f5562C);
        } else if (a()) {
            this.m2.setBackgroundColor(C0286o.f5570G);
        }
        layoutParams2.width = (int) q0.T.y(120.0f);
        layoutParams2.height = (int) q0.T.y(33.5f);
        layoutParams2.gravity = 85;
        layoutParams3.gravity = 53;
        layoutParams4.gravity = 53;
        layoutParams5.gravity = 53;
        layoutParams6.gravity = 53;
        this.f6728K0.getWidth();
        int i5 = pointB1.x;
        ((LinearLayout.LayoutParams) this.b4.getLayoutParams()).gravity = 5;
        ((LinearLayout.LayoutParams) this.d4.getLayoutParams()).gravity = 5;
        float width5 = this.z2.getWidth() + this.F6;
        float width6 = this.f6744a1.getWidth() + this.F6;
        View view3 = this.g3;
        if (width5 <= width6) {
            width5 = width6;
        }
        view3.setTranslationX(width5);
        this.g3.setTranslationY(i5);
        ((FrameLayout.LayoutParams) this.u1.getLayoutParams()).gravity = 85;
        ((FrameLayout.LayoutParams) this.w1.getLayoutParams()).gravity = 85;
        ((FrameLayout.LayoutParams) this.y1.getLayoutParams()).gravity = 85;
        ((FrameLayout.LayoutParams) this.x4.getLayoutParams()).gravity = 21;
        this.a5.setTranslationX(this.g3.getTranslationX() - this.g3.getWidth());
        this.a5.setTranslationY(this.g3.getTranslationY());
        ((FrameLayout.LayoutParams) this.J4.getLayoutParams()).gravity = 21;
        this.J4.setTranslationX(this.x4.getTranslationX());
        this.J4.setTranslationY(this.x4.getTranslationY());
        this.d5.getLayoutParams().width = (int) N7();
        this.d5.getLayoutParams().height = -1;
        ((FrameLayout.LayoutParams) this.d5.getLayoutParams()).gravity = 83;
        this.d5.setTranslationX(-r2.getLayoutParams().width);
        this.d5.setTranslationY(0.0f);
        this.d5.setOrientation(0);
        this.i5.getLayoutParams().width = 0;
        this.i5.getLayoutParams().height = -1;
        this.j5.getLayoutParams().width = 0;
        this.j5.getLayoutParams().height = -1;
        ((LinearLayout.LayoutParams) this.b5.getLayoutParams()).gravity = 53;
        LinearLayout.LayoutParams layoutParams9 = (LinearLayout.LayoutParams) this.b5.getLayoutParams();
        float f5 = C0286o.f5578K;
        layoutParams9.setMargins(0, (int) (f5 * (-1.0f)), (int) (f5 * 0.5d), 0);
        layoutParams.width = (int) q0.T.y(130.0f);
        layoutParams.height = (int) q0.T.y(30.0f);
        layoutParams.gravity = 21;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B9(C0272a c0272a) {
        ge(T7(c0272a.f5526g), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ba(View view) throws Resources.NotFoundException {
        C0286o.f5647o0 = false;
        rd(2, 0, false);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bb() {
        this.j4.clearAnimation();
        this.j4.setScaleX(1.0f);
        this.j4.setScaleY(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bc(I i2, boolean z2) {
        String string;
        if (this.N7) {
            kd(true);
        } else if (this.O7) {
            v7();
        } else if (this.P7) {
            w7();
        }
        bd(i2, true);
        this.g3.setAlpha(0.1f);
        this.a5.setAlpha(this.g3.getAlpha());
        this.c4.setAlpha(0.1f);
        this.m3.setVisibility(8);
        this.x4.setVisibility(8);
        int iOrdinal = i2.ordinal();
        if (iOrdinal == 0) {
            string = k0().getText(R.string.focus).toString();
        } else if (iOrdinal == 1) {
            string = k0().getText(R.string.flash_title).toString();
        } else if (iOrdinal == 2) {
            string = k0().getText(R.string.white_balance).toString();
        } else if (iOrdinal == 3) {
            string = k0().getText(R.string.iso).toString();
        } else if (iOrdinal == 4) {
            string = k0().getText(R.string.shutter_title).toString();
        } else {
            if (iOrdinal != 5) {
                throw new IllegalArgumentException("Unknown bar type: " + i2);
            }
            string = "X-MODE";
        }
        ((TextView) this.C2.getChildAt(0)).setText(string);
        if (z2) {
            q0.T.e2(this.l4, this.f6754i0, a(), false);
        }
        FrameLayout frameLayoutR7 = R7(i2);
        View[] viewArrK7 = K7(i2);
        frameLayoutR7.setVisibility(0);
        this.C2.setVisibility(0);
        for (View view : viewArrK7) {
            if (view != null) {
                view.setVisibility(0);
                view.setAlpha(0.0f);
                view.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
            }
        }
        if (this.i6 || this.j6 || this.k6 || this.l6 || this.m6 || this.n6) {
            for (FrameLayout frameLayout : X7(i2)) {
                if (frameLayout != null) {
                    frameLayout.clearAnimation();
                    frameLayout.setVisibility(8);
                }
            }
            frameLayoutR7.setAlpha(1.0f);
            frameLayoutR7.setScaleX(1.0f);
            frameLayoutR7.setScaleY(1.0f);
        } else {
            frameLayoutR7.setAlpha(0.0f);
            frameLayoutR7.animate().scaleX(0.95f).scaleY(0.95f).setDuration(0L);
            frameLayoutR7.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
            this.C2.setAlpha(0.0f);
            this.C2.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
        }
        ad(I.FOCUS, false);
        ad(I.FLASH, false);
        ad(I.WHITE_BALANCE, false);
        ad(I.ISO, false);
        ad(I.SHUTTER, false);
        ad(I.VX, false);
        int iOrdinal2 = i2.ordinal();
        if (iOrdinal2 == 0) {
            this.N3.setPercent(C0286o.f5626f0);
            fd();
            je(true);
        } else if (iOrdinal2 == 1) {
            ed();
            he(true);
        } else if (iOrdinal2 == 2) {
            this.v5.postDelayed(new Runnable() { // from class: p0.T2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6328a.v9();
                }
            }, 1000L);
            Ad();
            Ce(true);
        } else if (iOrdinal2 == 3) {
            jd();
            Vc(this.l1, q0.T.k0().f5521b - 1);
            me(true);
        } else if (iOrdinal2 == 4) {
            td();
            Vc(this.B1, q0.T.k0().f5522c - 1);
            we(true);
        } else if (iOrdinal2 == 5) {
            yd();
        }
        qe(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void Bd(float r7, boolean r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.Bd(float, boolean, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ca(View view) throws Resources.NotFoundException {
        C0286o.f5647o0 = false;
        rd(3, 0, false);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Cb() {
        this.j4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(C0286o.f5602W).withEndAction(new Runnable() { // from class: p0.c5
            @Override // java.lang.Runnable
            public final void run() {
                this.f6488a.Bb();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Cc, reason: merged with bridge method [inline-methods] */
    public void w9(final boolean z2) throws Resources.NotFoundException {
        if (this.H5 || this.G5 || y7(true)) {
            return;
        }
        if ((this.f6720C0.getAnimation() != null && !this.f6720C0.getAnimation().hasEnded()) || (this.f6723F0.getAnimation() != null && !this.f6723F0.getAnimation().hasEnded())) {
            this.v5.postDelayed(new Runnable() { // from class: p0.z2
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.f6834a.w9(z2);
                }
            }, 50L);
            return;
        }
        if (this.x5 && !z2) {
            C9(true);
        }
        if (!z2) {
            q0.T.e2(this.f6765t0, this.f6754i0, a(), false);
        }
        if (this.w5) {
            this.f6718A0.animate().scaleX(0.0f).scaleY(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.K2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6262a.x9();
                }
            });
            this.f6720C0.setRotation(0.0f);
            this.f6720C0.animate().rotationBy(-170.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6719B0.setRotation(0.0f);
            this.f6719B0.animate().rotationBy(170.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6720C0.setAlpha(1.0f);
            this.f6719B0.setAlpha(1.0f);
            this.f6718A0.setAlpha(1.0f);
            this.E1.setAlpha(1.0f);
            this.f6720C0.animate().alpha(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6719B0.animate().alpha(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6718A0.animate().alpha(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.E1.animate().alpha(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            int i2 = C0286o.f5572H;
            if (i2 == 1) {
                int i3 = C0286o.f5574I;
                if (i3 == 1 || i3 == 2 || i3 == 3 || (i3 == 4 && C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1)) {
                    this.f6765t0.post(new Runnable() { // from class: p0.V2
                        @Override // java.lang.Runnable
                        public final void run() throws Resources.NotFoundException {
                            this.f6344a.y9();
                        }
                    });
                } else {
                    this.f6765t0.post(new Runnable() { // from class: p0.g3
                        @Override // java.lang.Runnable
                        public final void run() throws Resources.NotFoundException {
                            this.f6513a.z9();
                        }
                    });
                }
            } else if (i2 == 2) {
                this.f6765t0.post(new Runnable() { // from class: p0.r3
                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        this.f6602a.A9();
                    }
                });
            }
            final C0272a c0272aK0 = q0.T.k0();
            int i4 = C0286o.f5572H;
            if (i4 == 3 || i4 == 4) {
                float f2 = c0272aK0.f5525f;
                if (f2 >= 0.0f) {
                    if (q0.T.f6907a.f7087n) {
                        C0286o.f5626f0 = f2;
                        I7();
                    } else {
                        c0272aK0.f5525f = -1.0f;
                        q0.T.P1(C0286o.f5572H, c0272aK0);
                    }
                } else if (C0286o.f5620d0) {
                    Rc();
                }
                dd(c0272aK0.f5526g, false);
                this.f6759n0.setPercent(c0272aK0.f5526g);
                this.v5.post(new Runnable() { // from class: p0.C3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6189a.B9(c0272aK0);
                    }
                });
                C0286o.f5642m.k("EC_PERCENT_FLOAT_VALUE", 0.5f);
            } else {
                this.f6759n0.setPercent(C0286o.f5642m.d("EC_PERCENT_FLOAT_VALUE"));
            }
        } else {
            this.w7 = true;
            Zc(C0286o.f5572H, false);
            this.w7 = false;
            this.f6765t0.setVisibility(0);
            D(true);
            this.f6718A0.setScaleX(0.0f);
            this.f6718A0.setScaleY(0.0f);
            this.f6718A0.animate().scaleX(1.0f).scaleY(1.0f).setDuration((int) (C0286o.f5602W * 0.8f)).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6720C0.setRotation(170.0f);
            this.f6720C0.animate().rotationBy(-170.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6719B0.setRotation(-170.0f);
            this.f6719B0.animate().rotationBy(170.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6720C0.setAlpha(0.0f);
            this.f6719B0.setAlpha(0.0f);
            this.f6718A0.setAlpha(0.0f);
            this.E1.setAlpha(0.0f);
            this.f6720C0.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6719B0.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6718A0.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.E1.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            q0.T.L1(this.f6741X0, this.f6754i0, T.f.SET, false);
            this.f6741X0.setTypeface(C0286o.r1);
            this.f6734Q0.setBackgroundColor(C0286o.f5562C);
            this.f6735R0.setBackgroundColor(C0286o.f5650q);
            this.f6736S0.setVisibility(8);
            this.f6737T0.setVisibility(0);
            this.f6735R0.getChildAt(0).setScaleX(0.95f);
            this.f6734Q0.getLayoutParams().height = (int) (C0286o.f5578K * 2.9f);
            this.f6735R0.getLayoutParams().height = (int) (C0286o.f5578K * 7.5f);
        }
        boolean z3 = true ^ this.w5;
        this.w5 = z3;
        if (z2) {
            return;
        }
        Qd(z3);
    }

    private void Ce(boolean z2) {
        final boolean z3 = this.L4.getVisibility() == 8;
        if (z3) {
            this.L4.setVisibility(4);
        }
        int i2 = this.C5;
        if (i2 == 0 || i2 == 8) {
            int iMax = Math.max(0, (int) (((this.N4.getHeight() / 5.0f) - this.n1.getHeight()) / 4.0f));
            int height = ((FrameLayout) this.n1.getParent()).getHeight() - this.n1.getHeight();
            this.N4.setPadding(0, iMax, 0, iMax);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.P4.getLayoutParams();
            int i3 = (-height) / 2;
            layoutParams.setMargins(0, i3, 0, i3);
            this.P4.setLayoutParams(layoutParams);
            if (z2) {
                this.v5.post(new Runnable() { // from class: p0.b4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6478a.hc(z3);
                    }
                });
                return;
            }
            return;
        }
        int iMax2 = Math.max(0, (int) (((this.N4.getWidth() / 5.0f) - this.n1.getWidth()) / 4.0f));
        int width = ((FrameLayout) this.n1.getParent()).getWidth() - this.n1.getWidth();
        this.N4.setPadding(iMax2, 0, iMax2, 0);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.P4.getLayoutParams();
        int i4 = (-width) / 2;
        layoutParams2.setMargins(i4, 0, i4, 0);
        this.P4.setLayoutParams(layoutParams2);
        if (z2) {
            this.v5.post(new Runnable() { // from class: p0.c4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6486a.ic(z3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D7, reason: merged with bridge method [inline-methods] */
    public void d9(final boolean z2) {
        if (this.M6) {
            if (z2) {
                this.v5.postDelayed(new Runnable() { // from class: p0.E3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6211a.d9(z2);
                    }
                }, 50L);
                return;
            }
            return;
        }
        this.L6 = false;
        this.f6724G0.setScaleX(1.0f);
        this.f6724G0.setScaleY(1.0f);
        int iY = (int) q0.T.y(48.0f);
        ((TextView) this.C2.getChildAt(0)).setText(k0().getText(R.string.focus));
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        this.M6 = true;
        int i2 = this.C5;
        if (i2 == 0) {
            this.M1.animate().translationXBy(iY).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.F3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6228a.e9();
                }
            });
        } else if (i2 == 8) {
            this.M1.animate().translationXBy(-iY).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.G3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6235a.f9();
                }
            });
        } else {
            this.M1.animate().translationYBy(iY).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.H3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6240a.g9();
                }
            });
        }
        qe(true);
    }

    private boolean D8() {
        int i2;
        if (a() || (i2 = C0286o.f5574I) == 1 || i2 == 2) {
            return true;
        }
        return i2 == 4 && C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D9() {
        this.f6766u0.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Da(View view) throws Resources.NotFoundException {
        C0286o.f5647o0 = false;
        rd(5, 0, false);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Db() {
        this.f6727J0.setVisibility(8);
        this.f6742Y0.setAlpha(1.0f);
        this.f6742Y0.setScaleX(1.0f);
        this.f6742Y0.setScaleY(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dc, reason: merged with bridge method [inline-methods] */
    public void C9(final boolean z2) throws Resources.NotFoundException {
        if (this.H5 || this.G5 || y7(true)) {
            return;
        }
        if ((this.f6720C0.getAnimation() != null && !this.f6720C0.getAnimation().hasEnded()) || (this.f6723F0.getAnimation() != null && !this.f6723F0.getAnimation().hasEnded())) {
            this.v5.postDelayed(new Runnable() { // from class: p0.X3
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.f6358a.C9(z2);
                }
            }, 50L);
            return;
        }
        if (this.w5 && !z2) {
            w9(true);
        }
        if (!z2) {
            q0.T.e2(this.f6766u0, this.f6754i0, a(), false);
        }
        if (this.x5) {
            if (C0286o.f5574I == 2 && !q0.T.f6907a.i()) {
                o(1);
            }
            this.f6721D0.animate().scaleX(0.0f).scaleY(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.i4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6530a.D9();
                }
            });
            this.f6723F0.setRotation(0.0f);
            this.f6723F0.animate().rotationBy(-170.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6722E0.setRotation(0.0f);
            this.f6722E0.animate().rotationBy(170.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6723F0.setAlpha(1.0f);
            this.f6722E0.setAlpha(1.0f);
            this.f6721D0.setAlpha(1.0f);
            this.f6723F0.animate().alpha(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6722E0.animate().alpha(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6721D0.animate().alpha(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.H1.animate().alpha(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.a4.animate().alpha(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
        } else {
            this.f6766u0.setVisibility(0);
            D(false);
            this.f6721D0.setScaleX(0.0f);
            this.f6721D0.setScaleY(0.0f);
            this.f6721D0.animate().scaleX(1.0f).scaleY(1.0f).setDuration((int) (C0286o.f5602W * 0.8f)).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6723F0.setRotation(170.0f);
            this.f6723F0.animate().rotationBy(-170.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6722E0.setRotation(-170.0f);
            this.f6722E0.animate().rotationBy(170.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6723F0.setAlpha(0.0f);
            this.f6722E0.setAlpha(0.0f);
            this.f6721D0.setAlpha(0.0f);
            this.f6723F0.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6722E0.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6721D0.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.H1.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.a4.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6741X0.setBackground(k0().getDrawable(R.drawable.mode_ui_background, null));
            this.f6741X0.setTextColor(C0286o.f5560B);
            this.f6734Q0.setBackgroundColor(AbstractC0630a.j(C0286o.f5650q, 127));
            this.f6735R0.setBackground(null);
            this.f6736S0.setVisibility(0);
            this.f6737T0.setVisibility(8);
            this.f6735R0.getChildAt(0).setScaleX(1.0f);
            this.f6734Q0.getLayoutParams().height = (int) (C0286o.f5578K * 3.25f);
            this.f6735R0.getLayoutParams().height = (int) (C0286o.f5578K * 3.5f);
        }
        boolean z3 = true ^ this.x5;
        this.x5 = z3;
        if (z2) {
            return;
        }
        Qd(z3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Dd, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void y9() throws Resources.NotFoundException {
        int size;
        int size2;
        C0569f c0569f = q0.T.f6907a;
        if (c0569f.f7079j && c0569f.f7083l) {
            C0272a c0272aG0 = q0.T.g0(C0286o.f5572H);
            if (q0.T.g0(C0286o.f5572H).f5521b != 0 || this.i7.size() <= 0) {
                c0272aG0.f5521b = q0.T.g0(C0286o.f5572H).f5521b;
            } else {
                J j2 = this.l7;
                int i2 = C0286o.f5572H;
                int iT0 = j2.t0(i2, q0.T.g0(i2).f5522c);
                if (iT0 > ((Integer) this.i7.get(0)).intValue()) {
                    ArrayList arrayList = this.i7;
                    if (iT0 < ((Integer) arrayList.get(arrayList.size() - 1)).intValue()) {
                        int i3 = 1;
                        while (true) {
                            if (i3 >= this.i7.size() - 2) {
                                size2 = 0;
                                break;
                            }
                            int iIntValue = ((Integer) this.i7.get(i3 - 1)).intValue();
                            i3++;
                            int iIntValue2 = ((Integer) this.i7.get(i3)).intValue();
                            if (iT0 >= iIntValue && iT0 < iIntValue2) {
                                size2 = i3;
                                break;
                            }
                        }
                    } else {
                        size2 = this.i7.size() - 1;
                    }
                } else {
                    size2 = 1;
                }
                c0272aG0.f5521b = size2;
            }
            if (q0.T.g0(C0286o.f5572H).f5522c != 0 || this.j7.size() <= 0) {
                c0272aG0.f5522c = q0.T.g0(C0286o.f5572H).f5522c;
            } else {
                long jQ0 = this.l7.q0(C0286o.f5572H, c0272aG0.f5521b);
                if (jQ0 < ((Long) this.j7.get(0)).longValue()) {
                    ArrayList arrayList2 = this.j7;
                    if (jQ0 > ((Long) arrayList2.get(arrayList2.size() - 1)).longValue()) {
                        int i4 = 1;
                        while (true) {
                            if (i4 >= this.j7.size() - 2) {
                                size = 0;
                                break;
                            }
                            long jLongValue = ((Long) this.j7.get(i4 - 1)).longValue();
                            i4++;
                            long jLongValue2 = ((Long) this.j7.get(i4)).longValue();
                            if (jQ0 <= jLongValue && jQ0 > jLongValue2) {
                                size = i4;
                                break;
                            }
                        }
                    } else {
                        size = this.j7.size() - 1;
                    }
                } else {
                    size = 1;
                }
                c0272aG0.f5522c = size;
            }
            int i5 = c0272aG0.f5521b;
            int i6 = c0272aG0.f5522c;
            q0.T.P1(C0286o.f5572H, c0272aG0);
            s9(this.l1, i5 - 1, -9999L, false);
            s9(this.B1, i6 - 1, -10000L, false);
            this.l7.d();
            int i7 = C0286o.f5572H;
            if (i7 == 3 || i7 == 4) {
                Zc(i7, false);
            } else {
                Zc(2, false);
            }
        }
    }

    private void De(TotalCaptureResult totalCaptureResult) throws Resources.NotFoundException {
        String str;
        boolean z2;
        C0272a c0272aK0 = q0.T.k0();
        int i2 = c0272aK0.f5523d;
        boolean z3 = true;
        if (i2 == 6500) {
            str = "  " + c0272aK0.f5524e + " K";
            z2 = false;
        } else if (i2 != 1 || C0286o.f5647o0) {
            str = "      ";
            z2 = true;
        } else {
            RggbChannelVector rggbChannelVector = (RggbChannelVector) totalCaptureResult.get(CaptureResult.COLOR_CORRECTION_GAINS);
            if (rggbChannelVector != null) {
                str = AbstractC0570g.c(rggbChannelVector) + " K";
            } else {
                str = "";
            }
            z2 = false;
            z3 = false;
        }
        if (str == "") {
            String string = k0().getString(R.string.wb_abbrev);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.t1), 0, spannableStringBuilder.length(), 33);
            ((TextView) this.H3.getChildAt(0)).setText(spannableStringBuilder);
            this.F7 = string;
            return;
        }
        if (str.equals(this.F7)) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
        g7(spannableStringBuilder2, z3, z2);
        ((TextView) this.H3.getChildAt(0)).setText(spannableStringBuilder2);
        this.F7 = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E9(boolean z2) {
        this.F2.setEnabled(false);
        J j2 = this.l7;
        if (j2 != null) {
            j2.X(z2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ea(View view) throws Resources.NotFoundException {
        C0286o.f5647o0 = false;
        rd(6, 0, false);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Eb() {
        this.f6727J0.setVisibility(8);
        this.f6742Y0.setAlpha(1.0f);
        this.f6742Y0.setTranslationY(0.0f);
    }

    private void Ec() {
        int iE;
        if (this.N7) {
            this.N7 = false;
            kd(true);
            sd();
            return;
        }
        if (E8()) {
            return;
        }
        this.N7 = true;
        this.X1.setVisibility(8);
        this.Y1.setVisibility(8);
        this.P2.setText("JPEG");
        this.Q2.setText("HEIC");
        this.S2.setText("RAW");
        this.T2.setText("RAW+JPEG");
        this.U2.setText("RAW+HEIC");
        this.d4.setVisibility(0);
        TextView textView = this.X2;
        TextView textView2 = this.Y2;
        TextView textView3 = this.Z2;
        TextView[] textViewArr = {textView, textView2, textView3, textView3, textView3};
        for (int i2 = 0; i2 < 5; i2++) {
            textViewArr[i2].setVisibility(0);
        }
        Sc();
        C0286o.e eVar = C0286o.e.HIGH;
        textViewArr[eVar.d()].setText(q0.T.I0(q0.T.y0(eVar.d())) + " MP");
        C0286o.e eVar2 = C0286o.e.MID;
        textViewArr[eVar2.d()].setText(q0.T.I0(q0.T.y0(eVar2.d())) + " MP");
        C0286o.e eVar3 = C0286o.e.ULTRA_LOW;
        textViewArr[eVar3.d()].setText(q0.T.I0(q0.T.y0(eVar3.d())) + " MP");
        this.P2.setVisibility(0);
        TextView textView4 = this.P2;
        Typeface typeface = Typeface.MONOSPACE;
        textView4.setTypeface(typeface);
        C0569f c0569f = q0.T.f6907a;
        boolean z2 = c0569f.f7103v;
        if (z2 || c0569f.f7107x) {
            if (z2) {
                this.S2.setVisibility(0);
            }
            if (q0.T.f6907a.f7107x) {
                this.Q2.setVisibility(0);
            }
            C0569f c0569f2 = q0.T.f6907a;
            if (c0569f2.f7103v && c0569f2.f7107x) {
                this.U2.setVisibility(0);
            }
            this.T2.setVisibility(0);
        }
        if (!q0.T.f6907a.f7103v || (iE = C0286o.f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE")) == 0) {
            q0.T.L1(this.P2, this.f6754i0, T.f.SET, false);
            this.P2.setTypeface(typeface);
        } else if (iE == 1) {
            q0.T.L1(this.Q2, this.f6754i0, T.f.SET, false);
            this.Q2.setTypeface(typeface);
        } else if (iE == 2) {
            q0.T.L1(this.S2, this.f6754i0, T.f.SET, Y6());
            this.S2.setTypeface(typeface);
        } else if (iE == 3) {
            q0.T.L1(this.T2, this.f6754i0, T.f.SET, false);
            this.T2.setTypeface(typeface);
        } else if (iE == 4) {
            q0.T.L1(this.U2, this.f6754i0, T.f.SET, false);
            this.U2.setTypeface(typeface);
        }
        if (C0286o.f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE") <= 1) {
            q0.T.Q(textViewArr);
            int iE2 = C0286o.f5642m.e("USER_PREFS_IMAGE_RESOLUTION_REDUCED_MODE");
            q0.T.L1(textViewArr[iE2], this.f6754i0, T.f.SET, false);
            textViewArr[iE2].setTypeface(typeface);
            return;
        }
        q0.T.L1(textViewArr[eVar.d()], this.f6754i0, T.f.SET, false);
        textViewArr[eVar.d()].setTypeface(typeface);
        textViewArr[eVar2.d()].setText(q0.T.I0(q0.T.z0(q0.T.x0(q0.T.f6907a.f7059b, eVar2, 256))) + " MP");
        textViewArr[eVar3.d()].setText(q0.T.I0(q0.T.z0(q0.T.x0(q0.T.f6907a.f7059b, eVar3, 256))) + " MP");
        q0.T.J(new View[]{textViewArr[eVar2.d()], textViewArr[eVar3.d()]});
        textViewArr[eVar2.d()].setAlpha(0.0f);
        textViewArr[eVar3.d()].setAlpha(0.0f);
    }

    private void Ed(int i2) {
        this.f6768w0.setVisibility(0);
        this.f6770y0.setVisibility(0);
        this.f6771z0.setVisibility(0);
        if (i2 == 0) {
            this.f6767v0.setRotation(187.0f);
            this.f6768w0.setRotation(151.5f);
            this.f6769x0.setRotation(124.0f);
            this.f6770y0.setRotation(90.0f);
            this.f6771z0.setRotation(56.0f);
        } else if (i2 == 1 || i2 == 8) {
            this.f6767v0.setRotation(7.0f);
            this.f6768w0.setRotation(-28.5f);
            this.f6769x0.setRotation(-56.0f);
            this.f6770y0.setRotation(-90.0f);
            this.f6771z0.setRotation(-124.0f);
            this.f6767v0.setTranslationX(q0.T.y(118.0f));
            this.f6767v0.setTranslationY(q0.T.y(9.0f));
            this.f6768w0.setTranslationX(q0.T.y(76.0f));
            this.f6768w0.setTranslationY(q0.T.y(17.5f));
            this.f6769x0.setTranslationX(q0.T.y(28.0f));
            this.f6769x0.setTranslationY(q0.T.y(57.0f));
            this.f6770y0.setTranslationX(q0.T.y(8.0f));
            this.f6770y0.setTranslationY(q0.T.y(117.5f));
            this.f6771z0.setTranslationX(q0.T.y(22.5f));
            this.f6771z0.setTranslationY(q0.T.y(173.0f));
        }
        if (i2 == 8) {
            this.B3.setRotation(85.0f);
            this.C3.setRotation(114.0f);
            this.D3.setRotation(147.0f);
            this.F3.setRotation(209.0f);
            return;
        }
        this.B3.setRotation(-95.0f);
        this.C3.setRotation(-66.0f);
        this.D3.setRotation(-32.0f);
        this.E3.setRotation(-12.0f);
        this.F3.setRotation(29.0f);
        this.B3.setTranslationX(q0.T.y(0.0f));
        this.B3.setTranslationY(q0.T.y(122.0f));
        this.C3.setTranslationX(q0.T.y(10.0f));
        this.C3.setTranslationY(q0.T.y(61.0f));
        this.D3.setTranslationX(q0.T.y(50.0f));
        this.D3.setTranslationY(q0.T.y(13.5f));
        this.E3.setTranslationX(q0.T.y(108.5f));
        this.E3.setTranslationY(q0.T.y(-1.5f));
        this.F3.setTranslationX(q0.T.y(162.0f));
        this.F3.setTranslationY(q0.T.y(12.0f));
    }

    private void Ee(String str, float f2, float f3, final boolean z2) {
        if (this.f6756k0 || this.w5 || this.x5) {
            return;
        }
        this.X1.setText(str);
        this.X1.clearAnimation();
        if (f3 != 1.0f) {
            this.X1.setAlpha(1.0f);
        }
        if (q0.T.f6907a.f7046V && !C0286o.f() && !C0286o.y1.equals("") && q0.T.c1(f2, 1.0f)) {
            this.X1.animate().alpha(0.0f).setDuration(C0286o.f5602W).setStartDelay(1000L).withEndAction(new Runnable() { // from class: p0.g4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6514a.kc(z2);
                }
            });
            return;
        }
        if (C0286o.f5639k0 != 1.0f || (!(f3 == 1.0f || str.contains("1.0") || str.contains("1,0") || str.contains("Ø")) || this.l7 == null)) {
            this.X1.clearAnimation();
            this.X1.animate().alpha(1.0f).setDuration(C0286o.f5602W);
        } else if (this.X1.getAlpha() == 0.0f) {
            return;
        } else {
            this.X1.animate().alpha(0.0f).setDuration(C0286o.f5602W).setStartDelay(1000L).withEndAction(new Runnable() { // from class: p0.h4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6521a.mc(z2);
                }
            });
        }
        if (this.N7 || this.O7) {
            return;
        }
        this.X1.setVisibility(0);
    }

    private void F7() {
        this.R7 = true;
        q0.T.J(new View[]{this.f6749f1, this.f6763r0, this.f6764s0, this.f6728K0});
        for (Button button : this.x6) {
            String string = button.getTag() != null ? button.getTag().toString() : "-1";
            Iterator it = q0.T.Y(q0.T.f6907a.f7007B0).iterator();
            while (it.hasNext()) {
                T.j jVar = (T.j) it.next();
                if (jVar.f6949b.equals(string) && (!C0286o.f() || !jVar.f6957j || !q0.T.f6907a.f7046V)) {
                    button.setEnabled(false);
                    button.setAlpha(0.33f);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F8() {
        this.M6 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F9(boolean z2) {
        if (C0286o.f5620d0) {
            G7();
        }
        this.F2.setEnabled(false);
        this.l7.X(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fa(View view) throws Resources.NotFoundException {
        RggbChannelVector rggbChannelVector;
        C0286o.f5647o0 = false;
        TotalCaptureResult totalCaptureResult = C0286o.f5591Q0;
        if (totalCaptureResult == null || (rggbChannelVector = (RggbChannelVector) totalCaptureResult.get(CaptureResult.COLOR_CORRECTION_GAINS)) == null) {
            rd(6500, 0, false);
        } else {
            int iC = AbstractC0570g.c(rggbChannelVector);
            if (iC < 1500) {
                iC = 1500;
            } else if (iC > 9900) {
                iC = 9900;
            }
            rd(6500, 0, false);
            C0272a c0272aK0 = q0.T.k0();
            int iRound = Math.round(((int) ((8400.0f * r0) + 1500.0f)) / 100.0f) * 100;
            this.Q4.setPercent((iC - 1500) / 8400.0f);
            c0272aK0.f5524e = iRound;
            q0.T.P1(C0286o.f5572H, c0272aK0);
            nd();
            this.l7.d();
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Fb() {
        this.c4.setLayoutTransition(this.v6);
    }

    private void Fc() {
        if (a()) {
            return;
        }
        if (this.O7) {
            this.O7 = false;
            v7();
            sd();
            return;
        }
        this.X1.setVisibility(8);
        this.Y1.setVisibility(8);
        this.V2.setVisibility(0);
        TextView[] textViewArr = {this.V2, this.W2};
        for (int i2 = 0; i2 < 2; i2++) {
            TextView textView = textViewArr[i2];
            q0.T.L1(textView, this.f6754i0, T.f.UNSET, false);
            GradientDrawable gradientDrawable = (GradientDrawable) k0().getDrawable(R.drawable.onscreenbutton_neutral, null).getConstantState().newDrawable().mutate();
            gradientDrawable.setStroke((int) (C0286o.f5578K * C0286o.f5665x0), C0286o.f5646o);
            textView.setBackground(gradientDrawable);
            if (textView.getClass() == TextView.class) {
                textView.setTypeface(Typeface.MONOSPACE);
            }
        }
        if (q0.T.f6907a.f7018H) {
            this.O7 = true;
            this.W2.setVisibility(0);
            int iE = C0286o.f5642m.e("VIDEO_FORMAT");
            if (iE == 0) {
                q0.T.L1(this.V2, this.f6754i0, T.f.SET, false);
                this.V2.setTypeface(Typeface.MONOSPACE);
            } else {
                if (iE != 1) {
                    return;
                }
                q0.T.L1(this.W2, this.f6754i0, T.f.SET, Y6());
                this.W2.setTypeface(Typeface.MONOSPACE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Fd, reason: merged with bridge method [inline-methods] */
    public void z9() throws Resources.NotFoundException {
        if (q0.T.f6907a.f7079j) {
            C0272a c0272aG0 = q0.T.g0(C0286o.f5572H);
            if (q0.T.g0(C0286o.f5572H).f5521b == 0) {
                int size = 0;
                int iT0 = this.l7.t0(C0286o.f5572H, 0);
                if (iT0 > ((Integer) this.i7.get(0)).intValue()) {
                    ArrayList arrayList = this.i7;
                    if (iT0 < ((Integer) arrayList.get(arrayList.size() - 1)).intValue()) {
                        int i2 = 1;
                        while (true) {
                            if (i2 >= this.i7.size() - 2) {
                                break;
                            }
                            int iIntValue = ((Integer) this.i7.get(i2 - 1)).intValue();
                            i2++;
                            int iIntValue2 = ((Integer) this.i7.get(i2)).intValue();
                            if (iT0 >= iIntValue && iT0 < iIntValue2) {
                                size = i2;
                                break;
                            }
                        }
                    } else {
                        size = this.i7.size() - 1;
                    }
                } else {
                    size = 1;
                }
                c0272aG0.f5521b = size;
            }
            q0.T.P1(C0286o.f5572H, c0272aG0);
            s9(this.l1, c0272aG0.f5521b - 1, -9999L, false);
            s9(this.B1, -1, -10000L, false);
            this.l7.d();
        }
    }

    private void G7() {
        J j2;
        C0286o.f5620d0 = false;
        C0286o.f5626f0 = 0.5f;
        this.N3.setPercent(0.5f);
        fd();
        if (this.f6756k0 || !this.f6755j0 || (j2 = this.l7) == null) {
            return;
        }
        j2.f1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G8() {
        this.M6 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G9() {
        this.l7.O0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ga(View view) throws Resources.NotFoundException {
        C0286o.f5647o0 = !C0286o.f5647o0;
        rd(1, 0, false);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Gb(ValueAnimator valueAnimator) {
        if (valueAnimator.getAnimatedFraction() < 0.2f || this.B5) {
            return;
        }
        this.B5 = true;
    }

    private void Gc() {
        if (this.P7) {
            this.P7 = false;
            w7();
            return;
        }
        LinearLayout[] linearLayoutArr = {this.l5, this.m5, this.n5, this.o5};
        for (int i2 = 0; i2 < 4; i2++) {
            LinearLayout linearLayout = linearLayoutArr[i2];
            q0.T.L1(linearLayout, this.f6754i0, T.f.UNSET, false);
            GradientDrawable gradientDrawable = (GradientDrawable) k0().getDrawable(R.drawable.onscreenbutton_neutral, null).getConstantState().newDrawable().mutate();
            gradientDrawable.setStroke((int) (C0286o.f5578K * C0286o.f5665x0), C0286o.f5646o);
            linearLayout.setBackground(gradientDrawable);
            ((TextView) linearLayout.getChildAt(1)).setTypeface(Typeface.MONOSPACE);
        }
        if (q0.T.f6907a.f7010D) {
            this.P7 = true;
            for (int i3 = 0; i3 < 4; i3++) {
                LinearLayout linearLayout2 = linearLayoutArr[i3];
                if (linearLayout2 != this.m5) {
                    linearLayout2.setVisibility(0);
                }
            }
            LinearLayout linearLayout3 = linearLayoutArr[C0286o.f5642m.e("VIDEO_TONE_CURVE")];
            q0.T.L1(linearLayout3, this.f6754i0, T.f.SET, false);
            ((TextView) linearLayout3.getChildAt(1)).setTypeface(Typeface.MONOSPACE);
        }
    }

    private void Gd() {
        this.f6725H0.setOnClickListener(new View.OnClickListener() { // from class: p0.e5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6501a.Z9(view);
            }
        });
        this.f6725H0.setOnTouchListener(new C());
        this.f6745b1.setOnTouchListener(new View.OnTouchListener() { // from class: p0.q5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f6597a.aa(view, motionEvent);
            }
        });
        this.f6745b1.setOnClickListener(new View.OnClickListener() { // from class: p0.N1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6281a.ba(view);
            }
        });
        this.f6739V0.setOnTouchListener(new View.OnTouchListener() { // from class: p0.Z1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return x5.ca(view, motionEvent);
            }
        });
        this.f6744a1.setOnTouchListener(new View.OnTouchListener() { // from class: p0.l2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return x5.da(view, motionEvent);
            }
        });
        this.T1.setClickable(false);
        this.T1.setFocusable(false);
        this.s2.setClickable(false);
        this.s2.setFocusable(false);
        this.N3.setOnTouchListener(new D());
        this.Q3.setOnClickListener(new View.OnClickListener() { // from class: p0.x2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6715a.ea(view);
            }
        });
        this.R3.setOnClickListener(new View.OnClickListener() { // from class: p0.J2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6252a.fa(view);
            }
        });
        this.w1.setOnClickListener(new View.OnClickListener() { // from class: p0.O2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6290a.ga(view);
            }
        });
        this.y1.setOnClickListener(new View.OnClickListener() { // from class: p0.P2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6298a.ha(view);
            }
        });
        this.f6751g1.setOnClickListener(new View.OnClickListener() { // from class: p0.Q2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x5.ia(view);
            }
        });
        this.f6760o0.setOnTouchListener(new E());
        this.f6762q0.setOnTouchListener(new F());
        this.f6765t0.setOnTouchListener(new G());
        this.f6764s0.setOnTouchListener(new H());
        this.f6766u0.setOnTouchListener(new ViewOnTouchListenerC0537a());
        this.f6746c1.setOnTouchListener(new ViewOnTouchListenerC0538b());
        this.K1.setOnClickListener(new View.OnClickListener() { // from class: p0.f5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6509a.ja(view);
            }
        });
        this.K1.setOnLongClickListener(new ViewOnLongClickListenerC0539c());
        this.K1.setOnTouchListener(new ViewOnTouchListenerC0540d());
        this.f6749f1.setOnClickListener(new View.OnClickListener() { // from class: p0.g5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6516a.ka(view);
            }
        });
        this.f6728K0.setOnClickListener(new View.OnClickListener() { // from class: p0.h5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6523a.la(view);
            }
        });
        this.l2.setOnClickListener(new View.OnClickListener() { // from class: p0.i5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6531a.ma(view);
            }
        });
        this.X3.setOnClickListener(new View.OnClickListener() { // from class: p0.j5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6544a.na(view);
            }
        });
        this.l2.setOnLongClickListener(new ViewOnLongClickListenerC0541e());
        this.m2.setOnClickListener(new View.OnClickListener() { // from class: p0.k5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x5.oa(view);
            }
        });
        this.Z1.setOnClickListener(new View.OnClickListener() { // from class: p0.m5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6567a.pa(view);
            }
        });
        this.Z1.setOnClickListener(new View.OnClickListener() { // from class: p0.n5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6572a.qa(view);
            }
        });
        this.Z1.setOnLongClickListener(new ViewOnLongClickListenerC0542f());
        this.a2.setOnClickListener(new View.OnClickListener() { // from class: p0.o5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6582a.ra(view);
            }
        });
        this.b2.setOnClickListener(new View.OnClickListener() { // from class: p0.p5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6591a.sa(view);
            }
        });
        this.c2.setOnClickListener(new View.OnClickListener() { // from class: p0.r5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6604a.ta(view);
            }
        });
        this.n2.setOnClickListener(new View.OnClickListener() { // from class: p0.s5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6613a.ua(view);
            }
        });
        this.o2.setOnClickListener(new View.OnClickListener() { // from class: p0.t5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6618a.va(view);
            }
        });
        this.p2.setOnClickListener(new View.OnClickListener() { // from class: p0.u5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6624a.wa(view);
            }
        });
        this.q2.setOnClickListener(new View.OnClickListener() { // from class: p0.v5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6633a.xa(view);
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: p0.I1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6245a.ya(view);
            }
        };
        for (Button button : this.x6) {
            button.setOnClickListener(onClickListener);
        }
        C0544h c0544h = new C0544h();
        new C0545i();
        C0546j c0546j = new C0546j();
        this.l1.setChoiceMode(1);
        this.l1.setOnItemClickListener(c0544h);
        this.m1.setOnClickListener(new View.OnClickListener() { // from class: p0.J1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6251a.za(view);
            }
        });
        this.n1.setOnClickListener(new View.OnClickListener() { // from class: p0.K1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6261a.Aa(view);
            }
        });
        this.o1.setOnClickListener(new View.OnClickListener() { // from class: p0.L1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6267a.Ba(view);
            }
        });
        this.p1.setOnClickListener(new View.OnClickListener() { // from class: p0.M1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6274a.Ca(view);
            }
        });
        this.q1.setOnClickListener(new View.OnClickListener() { // from class: p0.O1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6289a.Da(view);
            }
        });
        this.r1.setOnClickListener(new View.OnClickListener() { // from class: p0.P1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6297a.Ea(view);
            }
        });
        this.s1.setOnClickListener(new View.OnClickListener() { // from class: p0.Q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6308a.Fa(view);
            }
        });
        this.u1.setOnClickListener(new View.OnClickListener() { // from class: p0.R1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6312a.Ga(view);
            }
        });
        this.B1.setChoiceMode(1);
        this.B1.setOnItemClickListener(c0546j);
        this.C1.setOnClickListener(new View.OnClickListener() { // from class: p0.T1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6327a.Ha(view);
            }
        });
        this.P4.setOnTouchListener(new l());
        this.Q4.setOnTouchListener(new m());
        this.u2.setOnClickListener(new View.OnClickListener() { // from class: p0.U1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6336a.Ia(view);
            }
        });
        this.x4.setOnClickListener(new View.OnClickListener() { // from class: p0.V1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6343a.Ja(view);
            }
        });
        n nVar = new n();
        this.E4.setOnClickListener(nVar);
        this.F4.setOnClickListener(nVar);
        this.G4.setOnClickListener(nVar);
        this.H4.setOnClickListener(nVar);
        this.I4.setOnClickListener(nVar);
        this.B2.setOnClickListener(new View.OnClickListener() { // from class: p0.W1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6350a.Ka(view);
            }
        });
        this.F2.setOnClickListener(new View.OnClickListener() { // from class: p0.X1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                this.f6356a.La(view);
            }
        });
        this.G2.setOnClickListener(new View.OnClickListener() { // from class: p0.Y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6365a.Na(view);
            }
        });
        this.I1.setOnClickListener(new View.OnClickListener() { // from class: p0.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6381a.Oa(view);
            }
        });
        this.I2.setOnClickListener(new View.OnClickListener() { // from class: p0.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6476a.Pa(view);
            }
        });
        this.H2.setOnClickListener(new View.OnClickListener() { // from class: p0.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6484a.Qa(view);
            }
        });
        this.f6729L0.setOnClickListener(new View.OnClickListener() { // from class: p0.e2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6498a.Ra(view);
            }
        });
        this.f6730M0.setOnClickListener(new View.OnClickListener() { // from class: p0.f2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6506a.Sa(view);
            }
        });
        this.f6731N0.setOnClickListener(new View.OnClickListener() { // from class: p0.g2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6512a.Ta(view);
            }
        });
        this.f6732O0.setOnClickListener(new View.OnClickListener() { // from class: p0.h2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6519a.Ua(view);
            }
        });
        this.f6733P0.setOnClickListener(new View.OnClickListener() { // from class: p0.i2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6528a.Va(view);
            }
        });
        this.e4.setOnClickListener(new View.OnClickListener() { // from class: p0.j2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6538a.Wa(view);
            }
        });
        this.j3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p0.k2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return this.f6547a.Xa(textView, i2, keyEvent);
            }
        });
        this.k3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: p0.m2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                return this.f6562a.Ya(textView, i2, keyEvent);
            }
        });
        this.v3.setOnClickListener(new View.OnClickListener() { // from class: p0.n2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6570a.Za(view);
            }
        });
        this.P2.setOnClickListener(new View.OnClickListener() { // from class: p0.p2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6588a.ab(view);
            }
        });
        this.Q2.setOnClickListener(new View.OnClickListener() { // from class: p0.q2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6594a.bb(view);
            }
        });
        this.S2.setOnClickListener(new View.OnClickListener() { // from class: p0.r2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6601a.cb(view);
            }
        });
        this.T2.setOnClickListener(new View.OnClickListener() { // from class: p0.s2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6610a.db(view);
            }
        });
        this.U2.setOnClickListener(new View.OnClickListener() { // from class: p0.t2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6615a.eb(view);
            }
        });
        this.V2.setOnClickListener(new View.OnClickListener() { // from class: p0.u2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6621a.fb(view);
            }
        });
        this.W2.setOnClickListener(new View.OnClickListener() { // from class: p0.v2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6629a.gb(view);
            }
        });
        this.l5.setOnClickListener(new View.OnClickListener() { // from class: p0.w2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6637a.hb(view);
            }
        });
        this.m5.setOnClickListener(new View.OnClickListener() { // from class: p0.y2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6827a.ib(view);
            }
        });
        this.n5.setOnClickListener(new View.OnClickListener() { // from class: p0.A2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6167a.jb(view);
            }
        });
        this.o5.setOnClickListener(new View.OnClickListener() { // from class: p0.B2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6177a.kb(view);
            }
        });
        this.X2.setOnClickListener(new View.OnClickListener() { // from class: p0.C2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6188a.lb(view);
            }
        });
        this.Y2.setOnClickListener(new View.OnClickListener() { // from class: p0.D2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6199a.mb(view);
            }
        });
        this.Z2.setOnClickListener(new View.OnClickListener() { // from class: p0.E2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6210a.nb(view);
            }
        });
        View[] viewArr = {this.f6744a1, this.M1, this.t3, this.L4, this.B4, this.T4, this.W4, this.f6741X0, this.f6735R0, this.f6734Q0, this.f6740W0, this.c4, this.b4, this.f6743Z0, this.F1, this.m4};
        View.OnClickListener onClickListener2 = new View.OnClickListener() { // from class: p0.F2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x5.ob(view);
            }
        };
        for (int i2 = 0; i2 < 16; i2++) {
            viewArr[i2].setOnClickListener(onClickListener2);
        }
        this.e3.setEnabled(false);
        this.e3.setFocusable(false);
        this.f3.setEnabled(false);
        this.f3.setFocusable(false);
        this.X1.setOnClickListener(new View.OnClickListener() { // from class: p0.G2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6234a.pb(view);
            }
        });
        this.Y1.setOnClickListener(new View.OnClickListener() { // from class: p0.H2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6239a.qb(view);
            }
        });
        this.b5.setOnClickListener(new View.OnClickListener() { // from class: p0.I2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x5.rb(view);
            }
        });
        this.r5.setOnClickListener(new View.OnClickListener() { // from class: p0.L2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6268a.sb(view);
            }
        });
        this.Z4.setOnClickListener(new View.OnClickListener() { // from class: p0.M2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6275a.tb(view);
            }
        });
        this.a5.setOnClickListener(new View.OnClickListener() { // from class: p0.N2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f6282a.ub(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ge, reason: merged with bridge method [inline-methods] */
    public void sc() {
        if (!this.f6755j0) {
            this.v5.postDelayed(new Runnable() { // from class: p0.y4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6829a.sc();
                }
            }, 50L);
            return;
        }
        J j2 = this.l7;
        if (j2 != null) {
            j2.L();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H8() {
        this.M6 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H9() {
        J j2 = this.l7;
        if (j2 != null) {
            j2.h1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ha(View view) throws Resources.NotFoundException {
        s9(this.B1, -1, -10000L, false);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Hb() {
        s0.r rVar = this.z7;
        if (rVar != null) {
            this.f6740W0.removeView(rVar);
            this.z7 = null;
        } else {
            s0.e0 e0Var = this.A7;
            if (e0Var != null) {
                this.f6740W0.removeView(e0Var);
                this.A7 = null;
            } else {
                C0601E c0601e = this.B7;
                if (c0601e != null) {
                    this.f6740W0.removeView(c0601e);
                    this.B7 = null;
                } else {
                    s0.L l2 = this.C7;
                    if (l2 != null) {
                        this.f6740W0.removeView(l2);
                        this.C7 = null;
                    } else {
                        C0613i c0613i = this.D7;
                        if (c0613i != null) {
                            this.f6740W0.removeView(c0613i);
                            this.D7 = null;
                        }
                    }
                }
            }
        }
        this.A5 = false;
        this.B5 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: He, reason: merged with bridge method [inline-methods] */
    public void tc() {
        if (!this.f6755j0) {
            this.v5.postDelayed(new Runnable() { // from class: p0.x4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6717a.tc();
                }
            }, 50L);
            return;
        }
        J j2 = this.l7;
        if (j2 != null) {
            j2.c1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I7() {
        J j2;
        C0286o.f5620d0 = true;
        z7();
        fd();
        this.R3.setText("" + ((int) (C0286o.f5626f0 * 100.0f)));
        if (this.f6756k0 || (j2 = this.l7) == null) {
            return;
        }
        j2.f1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void I8(View view) {
        view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I9() {
        this.O2.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ia(View view) {
        int iE = C0286o.f5642m.e("USER_PREFS_GRID") + 1;
        if (iE > 3) {
            iE = 0;
        }
        C0286o.f5642m.l("USER_PREFS_GRID", iE);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        f8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ic() {
        this.O1.setVisibility(0);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, q0.T.y(-40.0f));
        translateAnimation.setDuration(1500L);
        translateAnimation.setInterpolator(new DecelerateInterpolator(2.0f));
        translateAnimation.setRepeatCount(-1);
        translateAnimation.setRepeatMode(-1);
        this.P1.startAnimation(translateAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J9() {
        this.w6 = false;
        s0.e0 e0Var = this.A7;
        if (e0Var != null) {
            e0Var.setMicLabel(W7());
            return;
        }
        C0601E c0601e = this.B7;
        if (c0601e != null) {
            c0601e.setMicLabel(W7());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ja(View view) throws Resources.NotFoundException {
        if (!C0286o.f5642m.b("HAS_SHOWN_VENDOR_EXTENSION_NOTE")) {
            C0286o.f5642m.i("HAS_SHOWN_VENDOR_EXTENSION_NOTE", true);
            T.m.A2(this.f6754i0.getString(R.string.vendor_extensions), this.f6754i0.getString(R.string.vendor_extensions_note), false).x2(K().G1(), "dialog");
        }
        if (q0.T.f6907a.f7078i0.size() > 1) {
            Bc(I.VX, true);
            return;
        }
        C0286o.f5661v0 = (Integer) q0.T.f6907a.f7078i0.get(0);
        C0286o.f5657t0 = !C0286o.f5657t0;
        C0286o.f5639k0 = 1.0f;
        Zc(0, false);
        C0286o.f5642m.l("USER_PREFS_PHOTO_MODE", T.k.PHOTO.d());
        C0286o.f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", 0);
        yd();
        Oc(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Jb() {
        this.A5 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF Jc(Point point) {
        int[] iArr = new int[2];
        this.f6725H0.getLocationInWindow(iArr);
        Point point2 = new Point();
        point2.x = point.x - iArr[0];
        point2.y = point.y - iArr[1];
        C0631b c0631bF = B.L.q(this.f6758m0).f(Z.m.d() | Z.m.a());
        this.f6725H0.getGlobalVisibleRect(new Rect());
        int i2 = this.C5;
        if (i2 == 0) {
            point2.x += c0631bF.f7426a;
        } else if (i2 == 8) {
            int i3 = c0631bF.f7428c;
            if (i3 <= 0 || c0631bF.f7426a != 0) {
                point2.x += i3;
            }
        } else {
            point2.y += c0631bF.f7427b;
        }
        PointF pointF = new PointF(point2.x / this.f6725H0.getWidth(), point2.y / this.f6725H0.getHeight());
        pointF.x = Math.max(0.0f, Math.min(1.0f, pointF.x));
        pointF.y = Math.max(0.0f, Math.min(1.0f, pointF.y));
        return pointF;
    }

    private View[] K7(I i2) {
        int iOrdinal = i2.ordinal();
        return iOrdinal != 0 ? iOrdinal != 2 ? new View[0] : new View[]{this.u1} : new View[]{this.w1, this.y1};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K8(ViewGroup viewGroup, ImageView imageView) {
        viewGroup.removeView(imageView);
        this.K7 = null;
        this.l7.w0(a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K9() {
        if (!y8()) {
            if (Build.VERSION.SDK_INT >= 33 && x8() && !C0564a.f(this.f6754i0)) {
                N1(C0286o.f5625f, this.u5);
                return;
            }
            s0.e0 e0Var = this.A7;
            if (e0Var != null) {
                e0Var.setMicLabel(k0().getString(R.string.external_mic_not_found));
            } else {
                C0601E c0601e = this.B7;
                if (c0601e != null) {
                    c0601e.setMicLabel(k0().getString(R.string.external_mic_not_found));
                }
            }
            this.v5.postDelayed(new Runnable() { // from class: p0.m3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6563a.J9();
                }
            }, 1000L);
            return;
        }
        this.w6 = false;
        C0286o.f5651q0 = true;
        s0.e0 e0Var2 = this.A7;
        if (e0Var2 != null) {
            e0Var2.setMicLabel(W7());
        } else {
            C0601E c0601e2 = this.B7;
            if (c0601e2 != null) {
                c0601e2.setMicLabel(W7());
            }
        }
        int i2 = C0286o.f5574I;
        if (i2 == 1 || i2 == 2) {
            Pc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ka(View view) {
        if (q0.T.f6907a.f7093q) {
            int iE = C0286o.f5642m.e("HISTOGRAM_TYPE") + 1;
            C0286o.f5642m.l("HISTOGRAM_TYPE", iE <= 3 ? iE : 1);
            id();
            q0.T.e2(this.l4, this.f6754i0, a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Kb(View view, View view2, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            view.cancelPendingInputEvents();
        }
        if (motionEvent.getAction() == 1) {
            l9();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Kc(float f2, float f3) throws Resources.NotFoundException {
        int maxNumTicks;
        int iRound;
        float fAtan = (float) Math.atan(f3 / f2);
        int i2 = this.C5;
        if (i2 == 0) {
            if (f2 > 0.0f) {
                fAtan = (float) (fAtan + 3.141592653589793d);
            }
            float fMax = Math.max(Math.min(((float) (fAtan * 57.29577951308232d)) - 35.0f, 160.0f), 0.0f);
            float maxNumTicks2 = 160 / this.f6720C0.getMaxNumTicks();
            maxNumTicks = this.f6720C0.getMaxNumTicks();
            iRound = Math.round(fMax / maxNumTicks2);
        } else if (i2 == 8) {
            if (f2 > 0.0f) {
                fAtan = (float) (fAtan - 3.141592653589793d);
            }
            float fMax2 = Math.max(Math.min(((float) (fAtan * 57.29577951308232d)) + 150.0f, 160.0f), 0.0f);
            float maxNumTicks3 = 160 / this.f6720C0.getMaxNumTicks();
            maxNumTicks = this.f6720C0.getMaxNumTicks();
            iRound = Math.round(fMax2 / maxNumTicks3);
        } else {
            if (f2 < 0.0f) {
                fAtan = (float) (fAtan + 3.141592653589793d);
            }
            float fMax3 = Math.max(Math.min(((float) (fAtan * 57.29577951308232d)) + 75.0f, 175.0f), 0.0f);
            float maxNumTicks4 = 175 / this.f6720C0.getMaxNumTicks();
            maxNumTicks = this.f6720C0.getMaxNumTicks();
            iRound = Math.round(fMax3 / maxNumTicks4);
        }
        int i3 = maxNumTicks - iRound;
        if (this.f6720C0.a(i3)) {
            q0.T.e2(this.f6765t0, this.f6754i0, a(), false);
            this.f6720C0.setIndex(i3);
            Zc(i3, false);
        }
        return i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void L8(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void La(View view) throws Resources.NotFoundException {
        if (C0286o.f5574I == 3 && this.l7 != null) {
            vc();
        }
        l8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void Lb(View view) {
        view.clearAnimation();
        view.setAlpha(0.0f);
        view.animate().alphaBy(0.3f).setDuration(C0286o.f5606Y).withLayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int Lc(float f2, float f3) throws Resources.NotFoundException {
        int iRound;
        float fAtan = (float) Math.atan(f3 / f2);
        int i2 = this.C5;
        if (i2 == 0) {
            if (f2 < 0.0f) {
                fAtan = (float) (fAtan + 3.141592653589793d);
            }
            iRound = Math.round(Math.max(Math.min(((float) (fAtan * 57.29577951308232d)) + 15.0f, 175.0f), 0.0f) / (175 / this.f6723F0.getMaxNumTicks()));
        } else if (i2 == 8) {
            if (f2 > 0.0f) {
                fAtan = (float) (fAtan + 3.141592653589793d);
            }
            iRound = Math.round(Math.max(Math.min(((float) (fAtan * 57.29577951308232d)) + 5.0f, 165.0f), 0.0f) / (165 / this.f6723F0.getMaxNumTicks()));
        } else {
            if (f2 < 0.0f) {
                fAtan = (float) (fAtan + 3.141592653589793d);
            }
            iRound = Math.round(Math.max(Math.min(((float) (fAtan * 57.29577951308232d)) - 85.0f, 160.0f), 0.0f) / (160 / this.f6723F0.getMaxNumTicks()));
        }
        if (this.f6723F0.a(iRound)) {
            q0.T.e2(this.f6766u0, this.f6754i0, a(), false);
            o(iRound);
        }
        return iRound;
    }

    private void Ld(View view) {
        this.f6758m0 = (FrameLayout) view.findViewById(R.id.mainContainer);
        this.f6759n0 = (ProShotSlider) view.findViewById(R.id.ecDial);
        this.f6760o0 = view.findViewById(R.id.ecTouchArea);
        this.f6761p0 = (FrameLayout) view.findViewById(R.id.cameraModeButtonView);
        this.f6762q0 = view.findViewById(R.id.cameraModeButtonHitRect);
        this.f6763r0 = (FrameLayout) view.findViewById(R.id.driveModeButtonView);
        this.f6764s0 = view.findViewById(R.id.driveModeButtonHitRect);
        this.f6765t0 = (FrameLayout) view.findViewById(R.id.cameraModeDialContainer);
        this.f6766u0 = (FrameLayout) view.findViewById(R.id.driveModeDialContainer);
        this.f6767v0 = (FrameLayout) view.findViewById(R.id.modeDialLabelAuto);
        this.f6768w0 = (TextView) view.findViewById(R.id.modeDialLabelP);
        this.f6769x0 = (TextView) view.findViewById(R.id.modeDialLabelM);
        this.f6770y0 = (TextView) view.findViewById(R.id.modeDialLabelC1);
        this.f6771z0 = (TextView) view.findViewById(R.id.modeDialLabelC2);
        this.f6718A0 = view.findViewById(R.id.cameraModeDialBG);
        this.f6719B0 = (FrameLayout) view.findViewById(R.id.cameraModeDialLabels);
        this.f6720C0 = (AbstractC0614j) view.findViewById(R.id.cameraModeDialTicks);
        this.f6721D0 = view.findViewById(R.id.driveModeDialBG);
        this.f6722E0 = (FrameLayout) view.findViewById(R.id.driveModeDialLabels);
        this.f6723F0 = (AbstractC0614j) view.findViewById(R.id.driveModeDialTicks);
        this.f6724G0 = (FrameLayout) view.findViewById(R.id.viewfinder);
        this.f6725H0 = (FrameLayout) view.findViewById(R.id.viewfinderTouchArea);
        this.f6726I0 = (FrameLayout) view.findViewById(R.id.viewfinderUI);
        this.f6727J0 = (FrameLayout) view.findViewById(R.id.modeUI);
        this.f6728K0 = (FrameLayout) view.findViewById(R.id.photosButton);
        this.f6729L0 = (ImageView) view.findViewById(R.id.timerOffButton);
        this.f6730M0 = (Button) view.findViewById(R.id.timer1SecondButton);
        this.f6731N0 = (Button) view.findViewById(R.id.timer3SecondButton);
        this.f6732O0 = (Button) view.findViewById(R.id.timer7SecondButton);
        this.f6733P0 = (Button) view.findViewById(R.id.timer10SecondButton);
        this.f6734Q0 = view.findViewById(R.id.modeUIUnderline);
        this.f6735R0 = (FrameLayout) view.findViewById(R.id.modeUIUnderlineBGParent);
        this.f6736S0 = view.findViewById(R.id.modeUIUnderlineBGInner1);
        this.f6737T0 = view.findViewById(R.id.modeUIUnderlineBGInner2);
        this.f6738U0 = (FrameLayout) view.findViewById(R.id.modeUISettingsLowerContainer);
        this.f6739V0 = (FrameLayout) view.findViewById(R.id.cameraModeSettingsContainer);
        this.f6740W0 = (FrameLayout) view.findViewById(R.id.driveModeSettingsContainer);
        this.f6741X0 = (TextView) view.findViewById(R.id.modeUITitleText);
        this.f6742Y0 = (FrameLayout) view.findViewById(R.id.modeUISettingsContainer);
        this.f6743Z0 = (LinearLayout) view.findViewById(R.id.timerButtonsContainer);
        this.f6744a1 = (FrameLayout) view.findViewById(R.id.cameraButtonsContainer);
        this.f6745b1 = (LinearLayout) view.findViewById(R.id.cameraButtonsContainerLinearLayout);
        this.f6746c1 = (LinearLayout) view.findViewById(R.id.bottomBarTopAreaContainer);
        this.f6747d1 = (LinearLayout) view.findViewById(R.id.bottomBarTopAreaHighlightContainer);
        this.f6748e1 = (LinearLayout) view.findViewById(R.id.bottomBarBottomAreaContainer);
        this.f6749f1 = (ImageView) view.findViewById(R.id.switchCameraButton);
        this.f6751g1 = (PopupBackground) view.findViewById(R.id.rightBarExpanded);
        this.f6753h1 = (FrameLayout) view.findViewById(R.id.rightBarExpandedInnerContainer);
        this.i1 = (TextView) view.findViewById(R.id.rightBarExpandedTitle);
        this.j1 = (TextView) view.findViewById(R.id.rightBarExpandedTitleCarrot);
        this.k1 = (TextView) view.findViewById(R.id.rightBarExpandedDescription);
        this.l1 = (GridView) view.findViewById(R.id.isoGridView);
        this.m1 = (Button) view.findViewById(R.id.isoAutoButton);
        this.n1 = (FrameLayout) view.findViewById(R.id.wbAutoButton);
        this.o1 = (FrameLayout) view.findViewById(R.id.wbIncandescentButton);
        this.p1 = (FrameLayout) view.findViewById(R.id.wbFluorescentButton);
        this.q1 = (FrameLayout) view.findViewById(R.id.wbDaylightButton);
        this.r1 = (FrameLayout) view.findViewById(R.id.wbCloudyButton);
        this.s1 = (FrameLayout) view.findViewById(R.id.wbManualButton);
        this.t1 = (TextView) view.findViewById(R.id.wbManualButtonText);
        this.u1 = (FrameLayout) view.findViewById(R.id.wbLockButtonParent);
        this.v1 = (Button) view.findViewById(R.id.wbLockButton);
        this.w1 = (FrameLayout) view.findViewById(R.id.focusPeakingButtonParent);
        this.x1 = (Button) view.findViewById(R.id.focusPeakingButton);
        this.y1 = (FrameLayout) view.findViewById(R.id.focusPeakingColorButtonParent);
        this.z1 = (TextView) view.findViewById(R.id.focusPeakingColorButton);
        this.A1 = view.findViewById(R.id.focusPeakingColorButtonBackground);
        this.B1 = (GridView) view.findViewById(R.id.shutterGridView);
        this.C1 = (Button) view.findViewById(R.id.shutterAutoButton);
        this.D1 = (TextView) view.findViewById(R.id.cameraModeButtonText);
        this.E1 = (TextView) view.findViewById(R.id.cameraModeButtonTextCopy);
        this.F1 = (TextView) view.findViewById(R.id.cameraModeDescription);
        this.G1 = (ImageView) view.findViewById(R.id.driveModeButtonIcon);
        this.H1 = (ImageView) view.findViewById(R.id.driveModeButtonIconCopy);
        this.I1 = (FrameLayout) view.findViewById(R.id.videoStabilizationButton);
        this.J1 = (FrameLayout) view.findViewById(R.id.cameraButtonParent);
        this.K1 = (ViewCameraButton) view.findViewById(R.id.cameraButton);
        this.L1 = (ViewCameraButtonInner) view.findViewById(R.id.cameraButtonInner);
        this.M1 = (FrameLayout) view.findViewById(R.id.focusOptionsContainer);
        this.N1 = view.findViewById(R.id.focusOptionsContainerDecoration);
        this.O1 = (FrameLayout) view.findViewById(R.id.mfAssistArrowContainer);
        this.P1 = (ImageView) view.findViewById(R.id.mfAssistArrow);
        this.Q1 = (ImageView) view.findViewById(R.id.focusFarIcon);
        this.R1 = (ImageView) view.findViewById(R.id.focusNearIcon);
        this.S1 = (TextView) view.findViewById(R.id.focusAssistMultiplierText);
        this.T1 = (FrameLayout) view.findViewById(R.id.focusTargetContainer);
        this.U1 = (FrameLayout) view.findViewById(R.id.ecContainer);
        this.V1 = (TextView) view.findViewById(R.id.ecDialHighText);
        this.W1 = (TextView) view.findViewById(R.id.ecDialLowText);
        this.X1 = (TextView) view.findViewById(R.id.onScreenZoomText);
        this.Y1 = (TextView) view.findViewById(R.id.onScreenECText);
        this.Z1 = (FrameLayout) view.findViewById(R.id.aspectRatioCustomButton);
        this.a2 = (FrameLayout) view.findViewById(R.id.aspectRatio169Button);
        this.b2 = (FrameLayout) view.findViewById(R.id.aspectRatio43Button);
        this.c2 = (FrameLayout) view.findViewById(R.id.aspectRatio11Button);
        this.d2 = (FrameLayout) view.findViewById(R.id.levelContainer);
        this.e2 = (ViewLevel) view.findViewById(R.id.viewLevel);
        this.f2 = view.findViewById(R.id.horizontalLevel);
        this.g2 = (TextView) view.findViewById(R.id.levelText);
        this.h2 = (FrameLayout) view.findViewById(R.id.verticalLevel);
        this.i2 = (ImageView) view.findViewById(R.id.photosButtonImageView);
        this.j2 = (ProgressBar) view.findViewById(R.id.photosButtonProgressBar);
        this.k2 = (FrameLayout) view.findViewById(R.id.photosButtonContent);
        this.l2 = (FrameLayout) view.findViewById(R.id.settingsButton);
        this.m2 = (FrameLayout) view.findViewById(R.id.topScreenInfoPill);
        this.n2 = (FrameLayout) view.findViewById(R.id.flashOffButton);
        this.o2 = (FrameLayout) view.findViewById(R.id.flashOnButton);
        this.p2 = (FrameLayout) view.findViewById(R.id.flashAutoButton);
        this.q2 = (FrameLayout) view.findViewById(R.id.flashTorchButton);
        this.r2 = (TargetView) view.findViewById(R.id.focusTarget);
        this.s2 = (FrameLayout) view.findViewById(R.id.aeBracketsContainer);
        this.t2 = (TargetView) view.findViewById(R.id.aeBrackets);
        this.u2 = (FrameLayout) view.findViewById(R.id.gridButton);
        this.v2 = (TextView) view.findViewById(R.id.gridButtonText);
        this.w2 = (ViewGrid) view.findViewById(R.id.gridView);
        this.x2 = (FrameLayout) view.findViewById(R.id.aspectRatioBorderTop);
        this.y2 = (FrameLayout) view.findViewById(R.id.aspectRatioBorderBottom);
        this.z2 = (FrameLayout) view.findViewById(R.id.aspectRatioBorderLeft);
        this.A2 = (FrameLayout) view.findViewById(R.id.aspectRatioBorderRight);
        this.B2 = (ViewHistogram) view.findViewById(R.id.histogramView);
        this.C2 = (FrameLayout) view.findViewById(R.id.bottomBarPanelUITitle);
        this.D2 = (TextView) view.findViewById(R.id.debugText);
        this.E2 = (TextView) view.findViewById(R.id.topPillTimeText);
        this.F2 = (ImageView) view.findViewById(R.id.videoShortcutButton);
        this.G2 = (FrameLayout) view.findViewById(R.id.pauseButton);
        this.H2 = (Button) view.findViewById(R.id.timelapseResolutionButton);
        this.I2 = (Button) view.findViewById(R.id.videoQualityButton);
        this.J2 = view.findViewById(R.id.topScreenInfoPillUnderlineBar);
        this.K2 = (TextView) view.findViewById(R.id.topScreenInfoPillModeExtraText);
        this.L2 = (TextView) view.findViewById(R.id.topScreenInfoPillModeExtraTextLeft);
        this.M2 = (ImageView) view.findViewById(R.id.timerImageView);
        this.N2 = (TextView) view.findViewById(R.id.timerLabel);
        this.O2 = (TextView) view.findViewById(R.id.timerText);
        this.R2 = (ProgressBar) view.findViewById(R.id.jpegLongExposureCooldownIndicator);
        this.P2 = (TextView) view.findViewById(R.id.jpegButton);
        this.Q2 = (TextView) view.findViewById(R.id.heicButton);
        this.S2 = (TextView) view.findViewById(R.id.rawButton);
        this.T2 = (TextView) view.findViewById(R.id.jpegRAWButton);
        this.U2 = (TextView) view.findViewById(R.id.heicRAWButton);
        this.V2 = (TextView) view.findViewById(R.id.h264FormatButton);
        this.W2 = (TextView) view.findViewById(R.id.h265FormatButton);
        this.a3 = (TextView) view.findViewById(R.id.videoFileSizeText);
        this.b3 = (LinearLayout) view.findViewById(R.id.lightPaintingTimeElapsedTextContainer);
        this.c3 = (ImageView) view.findViewById(R.id.lightPaintingOnScreenIcon);
        this.d3 = (TextView) view.findViewById(R.id.lightPaintingTimeElapsedText);
        this.e3 = view.findViewById(R.id.navigationBarPaddingPortrait);
        this.f3 = view.findViewById(R.id.navigationBarPaddingLandscape);
        this.g3 = view.findViewById(R.id.focusIndicator);
        this.h3 = (TextView) view.findViewById(R.id.customAspectRatioCTextHack);
        this.i3 = (PopupBackground) view.findViewById(R.id.customAspectRatioContainer);
        this.j3 = (EditText) view.findViewById(R.id.customAspectRatioWidthEditText);
        this.k3 = (EditText) view.findViewById(R.id.customAspectRatioHeightEditText);
        this.l3 = (LinearLayout) view.findViewById(R.id.driveModeUITitleBarExtras);
        this.m3 = (FrameLayout) view.findViewById(R.id.lensButtonsContainer);
        this.t3 = (FrameLayout) view.findViewById(R.id.flashButtonsContainer);
        this.u3 = view.findViewById(R.id.flashButtonsContainerDecoration);
        this.n3 = (Button) view.findViewById(R.id.lensButton0);
        this.o3 = (Button) view.findViewById(R.id.lensButton1);
        this.p3 = (Button) view.findViewById(R.id.lensButton2);
        this.q3 = (Button) view.findViewById(R.id.lensButton3);
        this.r3 = (Button) view.findViewById(R.id.lensButton4);
        this.s3 = (Button) view.findViewById(R.id.lensButton5);
        this.v3 = (FrameLayout) view.findViewById(R.id.imagePlusButton);
        this.w3 = (TextView) view.findViewById(R.id.imagePlusButtonValue);
        this.x3 = (TextView) view.findViewById(R.id.imagePlusButtonLabel);
        this.y3 = (ImageView) view.findViewById(R.id.matchViewfinderRefreshToShutterButton);
        this.z3 = (TextView) view.findViewById(R.id.batteryText);
        this.A3 = (TextView) view.findViewById(R.id.storageText);
        this.B3 = (ImageView) view.findViewById(R.id.photoModeIcon);
        this.C3 = (ImageView) view.findViewById(R.id.videoModeIcon);
        this.D3 = (ImageView) view.findViewById(R.id.slomoModeIcon);
        this.E3 = (ImageView) view.findViewById(R.id.lightPaintingModeIcon);
        this.F3 = (ImageView) view.findViewById(R.id.timelapseModeIcon);
        this.G3 = (FrameLayout) view.findViewById(R.id.bottomBarFlashButton);
        this.H3 = (FrameLayout) view.findViewById(R.id.bottomBarWBButton);
        this.I3 = (FrameLayout) view.findViewById(R.id.bottomBarISOButton);
        this.J3 = (FrameLayout) view.findViewById(R.id.bottomBarShutterButton);
        this.K3 = (FrameLayout) view.findViewById(R.id.bottomBarFocusButton);
        this.L3 = (LinearLayout) view.findViewById(R.id.focusSliderContainer);
        this.M3 = (LinearLayout) view.findViewById(R.id.focusSliderContainerInnerLinearLayout);
        this.N3 = (ProShotSlider) view.findViewById(R.id.focusSlider);
        this.O3 = (LinearLayout) view.findViewById(R.id.flashButtonsOuterLinearLayout);
        this.P3 = (LinearLayout) view.findViewById(R.id.flashButtonsContainerLinearLayout);
        this.Q3 = (Button) view.findViewById(R.id.autoFocusButton);
        this.R3 = (Button) view.findViewById(R.id.manualFocusButton);
        this.S3 = (FrameLayout) view.findViewById(R.id.slomoNotAvailableSettingsContainer);
        this.T3 = (FrameLayout) view.findViewById(R.id.topBarContainer);
        this.U3 = (LinearLayout) view.findViewById(R.id.topBarLinearLayoutOuterButtons);
        this.V3 = (LinearLayout) view.findViewById(R.id.topBarLinearLayoutInnerButtons);
        this.W3 = (FrameLayout) view.findViewById(R.id.aeButton);
        this.X3 = (FrameLayout) view.findViewById(R.id.aeButtonContainer);
        this.Y3 = (FrameLayout) view.findViewById(R.id.topBarVideoTimelapsePlaceholder);
        this.Z3 = (TextView) view.findViewById(R.id.driveModeButtonText);
        this.a4 = (TextView) view.findViewById(R.id.driveModeButtonTextCopy);
        this.b4 = (LinearLayout) view.findViewById(R.id.imageFormatZoomAndECLabels);
        this.c4 = (LinearLayout) view.findViewById(R.id.imageFormatZoomAndECLabelsContainer);
        this.d4 = (LinearLayout) view.findViewById(R.id.resolutionButtonsContainer);
        this.e4 = (LinearLayout) view.findViewById(R.id.resumeSettingsButton);
        this.f4 = (TextView) view.findViewById(R.id.resumeSettingsButtonText);
        this.g4 = (TextView) view.findViewById(R.id.resumeSettingsValue);
        this.h4 = (TextView) view.findViewById(R.id.videoAndTimelapseStatsText);
        this.i4 = (ImageView) view.findViewById(R.id.micIcon);
        this.j4 = (FrameLayout) view.findViewById(R.id.modeUITargetDecoration);
        this.k4 = (ViewCameraButton) view.findViewById(R.id.shutterCooldownProgressIndicator);
        this.l4 = view.findViewById(R.id.justForClicks);
        this.X2 = (TextView) view.findViewById(R.id.resolutionHighButton);
        this.Y2 = (TextView) view.findViewById(R.id.resolutionMidButton);
        this.Z2 = (TextView) view.findViewById(R.id.resolutionLowButton);
        this.m4 = (LinearLayout) view.findViewById(R.id.customModesDescription);
        this.n4 = (TextView) view.findViewById(R.id.customModeEVText);
        this.o4 = (TextView) view.findViewById(R.id.customModeWBText);
        this.p4 = (TextView) view.findViewById(R.id.customModeISOText);
        this.q4 = (TextView) view.findViewById(R.id.customModeSHRText);
        this.r4 = (TextView) view.findViewById(R.id.customModeFocText);
        this.s4 = (TextView) view.findViewById(R.id.customModeEVVal);
        this.t4 = (TextView) view.findViewById(R.id.customModeWBVal);
        this.u4 = (TextView) view.findViewById(R.id.customModeISOVal);
        this.v4 = (TextView) view.findViewById(R.id.customModeSHRVal);
        this.w4 = (TextView) view.findViewById(R.id.customModeFocVal);
        this.x4 = (FrameLayout) view.findViewById(R.id.vxModeButtonParent);
        this.y4 = (FrameLayout) view.findViewById(R.id.vxModeButton);
        this.z4 = (TextView) view.findViewById(R.id.vxModeButtonText);
        this.A4 = (ImageView) view.findViewById(R.id.vxModeButtonIcon);
        this.B4 = (FrameLayout) view.findViewById(R.id.vxButtonsContainer);
        this.C4 = view.findViewById(R.id.vxButtonsContainerDecoration);
        this.D4 = (LinearLayout) view.findViewById(R.id.vxSelectorLinearLayout);
        this.E4 = (FrameLayout) view.findViewById(R.id.vxOffButton);
        this.F4 = (FrameLayout) view.findViewById(R.id.vxBeautyButton);
        this.G4 = (FrameLayout) view.findViewById(R.id.vxBokehButton);
        this.H4 = (FrameLayout) view.findViewById(R.id.vxHDRButton);
        this.I4 = (FrameLayout) view.findViewById(R.id.vxNightButton);
        this.J4 = (FrameLayout) view.findViewById(R.id.burstCountIndicatorParent);
        this.K4 = (TextView) view.findViewById(R.id.burstCountIndicatorText);
        this.L4 = (FrameLayout) view.findViewById(R.id.wbButtonsContainer);
        this.M4 = view.findViewById(R.id.wbButtonsContainerDecoration);
        this.N4 = (LinearLayout) view.findViewById(R.id.wbButtonsContainerLinearLayout);
        this.P4 = (LinearLayout) view.findViewById(R.id.mwbSliderContainerLinearLayout);
        this.O4 = (LinearLayout) view.findViewById(R.id.wbButtonsOuterLinearLayout);
        this.T4 = (FrameLayout) view.findViewById(R.id.isoButtonsContainer);
        this.U4 = view.findViewById(R.id.isoButtonsContainerDecoration);
        this.V4 = (LinearLayout) view.findViewById(R.id.isoButtonsContainerLinearLayout);
        this.W4 = (FrameLayout) view.findViewById(R.id.shutterButtonsContainer);
        this.X4 = view.findViewById(R.id.shutterButtonsContainerDecoration);
        this.Y4 = (LinearLayout) view.findViewById(R.id.shutterButtonsContainerLinearLayout);
        this.Q4 = (ProShotSlider) view.findViewById(R.id.mwbSlider);
        this.R4 = (TextView) view.findViewById(R.id.minMWBText);
        this.S4 = (TextView) view.findViewById(R.id.maxMWBText);
        this.Z4 = (Button) view.findViewById(R.id.testColorTransform);
        this.a5 = (TextView) view.findViewById(R.id.exitDemoButton);
        this.b5 = (LinearLayout) view.findViewById(R.id.audioMutedLabelContainer);
        this.c5 = (TextView) view.findViewById(R.id.audioMutedLabel);
        this.d5 = (LinearLayout) view.findViewById(R.id.audioBarContainerContainer);
        this.e5 = (AudioBarView) view.findViewById(R.id.audioBarL);
        this.f5 = (AudioBarView) view.findViewById(R.id.audioBarLBackground);
        this.g5 = (AudioBarView) view.findViewById(R.id.audioBar2);
        this.h5 = (AudioBarView) view.findViewById(R.id.audioBarBackground2);
        this.i5 = (FrameLayout) view.findViewById(R.id.audioBarLContainer);
        this.j5 = (FrameLayout) view.findViewById(R.id.audioBarRContainer);
        this.k5 = (LinearLayout) view.findViewById(R.id.videoToneCurveButtons);
        this.l5 = (LinearLayout) view.findViewById(R.id.videoToneCurveDefaultButton);
        this.m5 = (LinearLayout) view.findViewById(R.id.videoToneCurveREC709Button);
        this.n5 = (LinearLayout) view.findViewById(R.id.videoToneCurveFlatButton);
        this.o5 = (LinearLayout) view.findViewById(R.id.videoToneCurveLOGButton);
        this.p5 = (FrameLayout) view.findViewById(R.id.configuratorContainer);
        this.q5 = (TextView) view.findViewById(R.id.configuratorText);
        this.r5 = (TextView) view.findViewById(R.id.configuratorCancelButton);
        this.s5 = (FrameLayout) view.findViewById(R.id.viewfinderItems);
    }

    private float M7() {
        float height;
        float fY;
        float f2;
        int i2 = C0286o.f5574I;
        if (i2 != 1 && i2 != 2) {
            return 0.0f;
        }
        float fN7 = (int) N7();
        int i3 = this.C5;
        if (i3 == 0) {
            height = this.z2.getWidth();
            if (height < q0.T.y(46.0f) + fN7) {
                fY = q0.T.y(46.0f);
                f2 = (fY + fN7) - height;
            }
            f2 = 0.0f;
        } else if (i3 == 8) {
            height = this.A2.getWidth();
            if (height < q0.T.y(46.0f) + fN7) {
                fY = q0.T.y(46.0f);
                f2 = (fY + fN7) - height;
            }
            f2 = 0.0f;
        } else {
            height = this.x2.getHeight();
            if (height < q0.T.y(46.0f) + fN7) {
                fY = q0.T.y(46.0f);
                f2 = (fY + fN7) - height;
            }
            f2 = 0.0f;
        }
        if (C0286o.f5642m.e("AUDIO_METER_MODE") == 0) {
            return 0.0f;
        }
        return f2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M8() {
        if (this.l7 != null) {
            Rc();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M9(final GridView gridView, final int i2) {
        gridView.smoothScrollToPositionFromTop(i2, 0, 1);
        this.v5.postDelayed(new Runnable() { // from class: p0.l3
            @Override // java.lang.Runnable
            public final void run() {
                gridView.smoothScrollToPositionFromTop(i2, 0, 1);
            }
        }, 2L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ma() {
        this.G2.getChildAt(0).setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Mb() {
        this.K2.setText("[0]");
        this.E2.setText("00:00:00");
    }

    private void Mc() {
        this.R7 = false;
        ArrayList arrayList = new ArrayList();
        if (q0.T.f6907a.f7065d) {
            arrayList.add(this.f6749f1);
        }
        Collections.addAll(arrayList, this.f6763r0, this.f6764s0, this.f6728K0);
        q0.T.Q((View[]) arrayList.toArray(new View[0]));
        for (Button button : this.x6) {
            button.setEnabled(true);
            button.setAlpha(1.0f);
        }
    }

    private void Md() {
        this.r6 = true;
        this.u2.setVisibility(8);
        this.X3.setVisibility(8);
        View[] viewArr = {this.Z1, this.a2, this.b2, this.c2};
        for (int i2 = 0; i2 < 4; i2++) {
            View view = viewArr[i2];
            view.setVisibility(0);
            ((FrameLayout) view).getChildAt(0).setBackgroundColor(0);
        }
        ((FrameLayout) viewArr[C0286o.f5642m.e("SELECTED_ASPECT_RATIO")]).getChildAt(0).setBackground(k0().getDrawable(R.drawable.onscreenbutton_nobackground, null));
        for (int i3 = 0; i3 < 4; i3++) {
            viewArr[i3].invalidate();
        }
    }

    private float N7() {
        return Pd() ? q0.T.y(8.0f) : q0.T.y(8.0f) / 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N8() {
        o8(0.0f, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N9() {
        J j2 = this.l7;
        if (j2 != null) {
            j2.h1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Na(View view) {
        if (this.l7.g1()) {
            this.h7 = true;
            this.f7 = new Date();
            this.G2.getChildAt(0).setVisibility(0);
            this.G2.getChildAt(0).setAlpha(0.0f);
            this.G2.getChildAt(0).animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
            this.G2.getChildAt(1).animate().scaleX(0.7f).scaleY(0.7f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
            this.m2.animate().alpha(0.7f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
            return;
        }
        this.h7 = false;
        this.g7 += new Date().getTime() - this.f7.getTime();
        this.G2.getChildAt(1).setScaleX(0.75f);
        this.G2.getChildAt(1).setScaleY(0.75f);
        this.G2.getChildAt(0).setVisibility(0);
        this.G2.getChildAt(0).animate().alpha(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
        this.G2.getChildAt(1).animate().scaleX(1.0f).scaleY(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withEndAction(new Runnable() { // from class: p0.c3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6485a.Ma();
            }
        });
        this.m2.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Nb(boolean z2) {
        he(false);
        if (z2) {
            this.t3.setVisibility(8);
        }
    }

    private void Nc(String str) {
        View viewFindViewWithTag = this.f6726I0.findViewWithTag(str);
        if (viewFindViewWithTag != null) {
            this.f6726I0.removeView(viewFindViewWithTag);
            return;
        }
        View viewFindViewWithTag2 = this.f6758m0.findViewWithTag(str);
        if (viewFindViewWithTag2 != null) {
            this.f6758m0.removeView(viewFindViewWithTag2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Nd() {
        this.z5 = true;
        this.i3.setVisibility(0);
        this.h3.setVisibility(0);
        this.i3.setCarrotLocation(PopupBackground.f4339m);
        this.h3.setAlpha(0.0f);
        this.i3.setAlpha(0.0f);
        this.h3.animate().alpha(1.0f).setDuration(C0286o.f5602W);
        this.i3.animate().alpha(1.0f).setDuration(C0286o.f5602W);
        this.v5.post(new Runnable() { // from class: p0.d3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6492a.xb();
            }
        });
        this.j3.requestFocus();
        this.j3.setCursorVisible(true);
        EditText editText = this.j3;
        editText.setSelection(editText.getText().length());
        int iIndexOfChild = this.f6758m0.indexOfChild(this.h3);
        final View viewYc = yc("CUSTOM_ASPECT_RATIO_TEMP_VIEW_TAG");
        if (viewYc != null) {
            viewYc.setBackgroundColor(-16777216);
            viewYc.setOnTouchListener(new x(viewYc));
            this.f6758m0.addView(viewYc, iIndexOfChild);
            ((AbstractActivityC0157u) this.f6754i0).runOnUiThread(new Runnable() { // from class: p0.e3
                @Override // java.lang.Runnable
                public final void run() {
                    x5.yb(viewYc);
                }
            });
        }
    }

    private int O7() {
        return this.y6 ? 140 : 133;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O8() {
        o8(-1.0f, true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O9(Point point) {
        J j2 = this.l7;
        if (j2 != null) {
            j2.F(Jc(point));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Oa(View view) {
        int iE = C0286o.f5642m.e("VIDEO_STABILIZATION") + 1;
        if (iE > 1) {
            iE = 0;
        }
        C0286o.f5642m.l("VIDEO_STABILIZATION", iE);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        int i2 = C0286o.f5574I;
        if (i2 == 1 || i2 == 2) {
            c();
        }
        J j2 = this.l7;
        if (j2 == null || !this.f6755j0 || this.f6756k0) {
            return;
        }
        j2.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ob(boolean z2) {
        he(false);
        if (z2) {
            this.t3.setVisibility(8);
        }
    }

    private int P7(C0272a c0272a) {
        int i2 = C0286o.f5572H;
        if (i2 != 0) {
            if (i2 == 1) {
                if (c0272a.f5523d != 1 || C0286o.f5647o0 || c0272a.f5521b != 0 || c0272a.f5522c != 0) {
                    if (c0272a.f5522c <= 0) {
                        return i2;
                    }
                }
            } else {
                if (i2 != 2) {
                    return i2;
                }
                if (c0272a.f5523d != 1 || c0272a.f5521b != 0 || c0272a.f5522c != 0) {
                    if (c0272a.f5522c == 0) {
                        return 1;
                    }
                    return i2;
                }
            }
            return 0;
        }
        if (c0272a.f5523d > 1 || C0286o.f5647o0) {
            i2 = 1;
        }
        if (c0272a.f5521b > 0) {
            i2 = 1;
        }
        if (c0272a.f5522c <= 0) {
            return i2;
        }
        return 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P8() {
        try {
            boolean zB = C0286o.f5642m.b("SHOWN_WHATS_NEW50");
            boolean zB2 = C0286o.f5642m.b("ENABLE_CHANGELOG");
            if (C0286o.f5642m.b("IS_FIRST_APP_LAUNCH_FOR_CHANGELOG")) {
                C0286o.f5642m.i("SHOWN_WHATS_NEW50", true);
                C0286o.f5642m.i("IS_FIRST_APP_LAUNCH_FOR_CHANGELOG", false);
            } else if (!zB) {
                C0286o.f5642m.i("SHOWN_WHATS_NEW50", true);
                if (zB2) {
                    q0.T.U1(this.f6754i0, K().G1(), false, true);
                }
            } else if (this.B6) {
                this.B6 = false;
                T.m.A2(k0().getString(R.string.raw_format), k0().getString(R.string.raw_format_note), false).x2(K().G1(), "dialog");
                C0286o.f5642m.i("HAS_SHOWN_RAW_NOTE", true);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void P9() {
        if (this.f6754i0 != null) {
            s0.e0 e0Var = this.A7;
            if (e0Var != null) {
                e0Var.setMicLabel(W7());
                return;
            }
            C0601E c0601e = this.B7;
            if (c0601e != null) {
                c0601e.setMicLabel(W7());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pa(View view) {
        int iE = C0286o.f5642m.e("USER_PREFS_VIDEO_QUALITY_INDEX") + 1;
        if (iE > 2) {
            iE = -1;
        }
        C0286o.f5642m.l("USER_PREFS_VIDEO_QUALITY_INDEX", iE);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        int i2 = C0286o.f5574I;
        if (i2 == 1 || i2 == 2) {
            c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Pb(boolean z2) {
        je(false);
        if (z2) {
            this.M1.setVisibility(8);
        }
    }

    private void Pc() {
        C0286o.f5629g0 = false;
        if (this.f6756k0 || this.l7 == null) {
            return;
        }
        View viewYc = yc("TEMP_VIEW_TAG");
        if (viewYc != null) {
            this.f6758m0.addView(viewYc);
        }
        this.F2.setEnabled(false);
        this.v5.post(new Runnable() { // from class: p0.R4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6315a.G9();
            }
        });
    }

    private boolean Pd() {
        return true;
    }

    private boolean Q7(I i2) {
        int iOrdinal = i2.ordinal();
        if (iOrdinal == 0) {
            return this.i6;
        }
        if (iOrdinal == 1) {
            return this.j6;
        }
        if (iOrdinal == 2) {
            return this.k6;
        }
        if (iOrdinal == 3) {
            return this.l6;
        }
        if (iOrdinal == 4) {
            return this.m6;
        }
        if (iOrdinal == 5) {
            return this.n6;
        }
        throw new IllegalArgumentException("Unknown bar type: " + i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q8() {
        this.p7 = false;
        this.p5.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q9() {
        this.b4.setLayoutTransition(this.v6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Qa(View view) {
        int i2 = 1;
        if (q0.T.f6907a.f7068e) {
            int iE = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_FRONT");
            if (iE == 0 && q0.T.f6907a.f7043T0) {
                iE = 1;
            }
            int i3 = iE + 1;
            if (i3 <= 2 && q0.T.f6907a.f7043T0) {
                i2 = i3;
            }
            C0286o.f5642m.l("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_FRONT", i2);
        } else {
            int iE2 = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_REAR");
            if (iE2 == 0 && q0.T.f6907a.f7043T0) {
                iE2 = 1;
            }
            int i4 = iE2 + 1;
            if (i4 <= 2 && q0.T.f6907a.f7043T0) {
                i2 = i4;
            }
            C0286o.f5642m.l("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_REAR", i2);
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Qb(boolean z2) {
        je(false);
        if (z2) {
            this.M1.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Qc() {
        J j2;
        C0286o.f5635i0 = C0286o.b.AUTO;
        b8(null);
        this.s2.invalidate();
        if (this.f6756k0 || (j2 = this.l7) == null) {
            return;
        }
        j2.d();
    }

    private void Qd(boolean z2) throws Resources.NotFoundException {
        int i2;
        J j2;
        int i3;
        int iH0 = q0.T.H0(this.f6754i0);
        this.A5 = true;
        int color = 0;
        if (!z2) {
            kd(false);
            this.j4.clearAnimation();
            ((AbstractActivityC0157u) this.f6754i0).runOnUiThread(new Runnable() { // from class: p0.H4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6241a.Cb();
                }
            });
            this.f6726I0.setVisibility(0);
            for (int i4 = 0; i4 < this.f6745b1.getChildCount(); i4++) {
                if (i4 != 0 && i4 != 4) {
                    this.f6745b1.getChildAt(i4).setVisibility(0);
                }
            }
            this.J1.setVisibility(0);
            this.f6748e1.setVisibility(0);
            this.f6746c1.setVisibility(0);
            this.f6747d1.setVisibility(0);
            this.f6743Z0.setVisibility(8);
            this.h4.setVisibility(8);
            int i5 = C0286o.f5574I;
            if (i5 == 1 || i5 == 2 || i5 == 4) {
                this.m2.setVisibility(0);
            }
            this.w2.setAlpha(1.0f);
            this.f6742Y0.setAlpha(1.0f);
            if (this.f6739V0.getVisibility() == 0) {
                this.f6742Y0.animate().alpha(0.0f).scaleX(0.9f).scaleY(0.9f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.I4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6247a.Db();
                    }
                });
            } else {
                this.f6742Y0.animate().alpha(0.0f).translationY((int) q0.T.y(R6() + 40)).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(2.0f)).withLayer().withEndAction(new Runnable() { // from class: p0.J4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6256a.Eb();
                    }
                });
            }
            int i6 = C0286o.f5574I;
            if (i6 == 1 || i6 == 2) {
                if (C0286o.f5642m.b("MUTE_VIDEO")) {
                    this.b5.setVisibility(0);
                } else {
                    this.c4.setLayoutTransition(null);
                    this.v5.post(new Runnable() { // from class: p0.K4
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6263a.Fb();
                        }
                    });
                    this.b5.setVisibility(8);
                }
            }
            this.f6724G0.clearAnimation();
            this.f6724G0.animate().alpha(1.0f).setDuration(C0286o.f5602W).setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p0.L4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f6270a.Gb(valueAnimator);
                }
            }).withLayer().withEndAction(new Runnable() { // from class: p0.M4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6277a.Hb();
                }
            });
            int i7 = this.C5;
            if ((i7 == 1 && iH0 > 0) || ((q0.T.m1(i7) && (iH0 > 0 || U7 > 0)) || ((i2 = this.C5) != 1 ? !(!q0.T.m1(i2) || Math.max((iH0 + ((int) q0.T.y(U7))) - ((int) q0.T.y(3.0f)), C0286o.f5598U) <= 0.0f) : Math.max((iH0 + ((int) q0.T.y(U7))) - ((int) q0.T.y(3.0f)), C0286o.f5598U) > 0.0f))) {
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(Color.parseColor("#000000")), 0);
                valueAnimatorOfObject.setDuration(C0286o.f5606Y);
                valueAnimatorOfObject.addUpdateListener(new p());
                valueAnimatorOfObject.start();
            }
            if (C0286o.f5574I != 3 && this.K5 == 3) {
                vc();
            }
            int i8 = C0286o.f5574I;
            int i9 = this.K5;
            if (i8 != i9) {
                C0286o.f5639k0 = 1.0f;
            }
            int i10 = C0286o.f5574I;
            if (i10 != 3 || i9 != i10 || this.S5 == C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_RESOLUTION_MODE")) {
                int i11 = C0286o.f5574I;
                if (i11 == 3) {
                    if (this.K5 != i11 && (j2 = this.l7) != null) {
                        j2.c1();
                    }
                } else if (i11 == 1 || i11 == 2) {
                    boolean z3 = this.K5 == i11 && this.L5 == q0.T.Z0().getWidth() && this.N5 == q0.T.Y0() && this.M5 == C0286o.f5642m.e("USER_PREFS_VIDEO_QUALITY_INDEX");
                    if (!this.l7.i1() || C0286o.f5595S0) {
                        this.l7.E0(false, z3);
                    } else if (!z3) {
                        this.l7.E0(false, false);
                    }
                } else if (i11 == 4) {
                    int iE = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_REAR");
                    if (q0.T.f6907a.f7068e) {
                        iE = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_FRONT");
                    }
                    boolean z4 = this.K5 == C0286o.f5574I && this.R5 == C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") && this.P5 == C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_FPS_INDEX") && this.Q5 == C0286o.f5642m.e("USER_PREFS_TIMELAPSE_INTERVAL_INDEX") && this.O5 == iE;
                    if (this.K5 == 3) {
                        Pc();
                    } else if (C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1) {
                        this.l7.E0(false, z4);
                    } else if (this.l7.i1()) {
                        this.l7.L();
                    } else if (this.R5 != C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") || this.K5 != C0286o.f5574I) {
                        Pc();
                    }
                } else if (this.l7.i1()) {
                    this.l7.L();
                } else {
                    int i12 = this.K5;
                    if (i12 == 3 || C0286o.f5574I != i12) {
                        Pc();
                    }
                }
            } else if (!this.f6756k0 && this.f6755j0 && this.l7 != null) {
                Pc();
            }
            int i13 = C0286o.f5652r;
            int i14 = C0286o.f5574I;
            if (i14 == 1 || i14 == 2) {
                int color2 = C0286o.f5652r;
                Drawable background = this.f6744a1.getBackground();
                if (background instanceof ColorDrawable) {
                    color2 = ((ColorDrawable) background).getColor();
                }
                color = color2;
                i13 = 0;
            } else {
                Drawable background2 = this.f6744a1.getBackground();
                if (background2 instanceof ColorDrawable) {
                    color = ((ColorDrawable) background2).getColor();
                }
            }
            ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(color), Integer.valueOf(i13));
            valueAnimatorOfObject2.setDuration(C0286o.f5602W);
            valueAnimatorOfObject2.addUpdateListener(new q());
            valueAnimatorOfObject2.start();
            return;
        }
        S6();
        this.S5 = C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_RESOLUTION_MODE");
        this.K5 = C0286o.f5574I;
        this.L5 = q0.T.Z0().getWidth();
        this.M5 = C0286o.f5642m.e("USER_PREFS_VIDEO_QUALITY_INDEX");
        this.N5 = q0.T.Y0();
        this.O5 = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_REAR");
        if (q0.T.f6907a.f7068e) {
            this.O5 = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_FRONT");
        }
        this.P5 = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_FPS_INDEX");
        this.Q5 = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_INTERVAL_INDEX");
        this.R5 = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO");
        this.T5 = C0286o.f5642m.b("MUTE_VIDEO");
        this.f6726I0.setVisibility(4);
        for (int i15 = 0; i15 < this.f6745b1.getChildCount(); i15++) {
            if (i15 != 0 && i15 != 4) {
                this.f6745b1.getChildAt(i15).setVisibility(4);
            }
        }
        this.J1.setVisibility(4);
        this.f6748e1.setVisibility(4);
        this.f6746c1.setVisibility(4);
        this.f6747d1.setVisibility(4);
        this.f6727J0.setVisibility(0);
        this.f6743Z0.setVisibility(8);
        this.f6739V0.setVisibility(8);
        this.f6740W0.setVisibility(8);
        this.m2.setVisibility(8);
        this.w2.setAlpha(0.0f);
        if (!q0.T.m1(this.C5) && ((i3 = C0286o.f5574I) == 1 || i3 == 2 || i3 == 4)) {
            this.m2.setVisibility(0);
        }
        if (this.w5) {
            this.I1.setVisibility(8);
            this.I2.setVisibility(8);
            this.l3.setVisibility(8);
            this.e4.setVisibility(0);
            this.f6739V0.setVisibility(0);
            this.h4.setVisibility(8);
            int i16 = C0286o.f5574I;
            if (i16 == 0 || i16 == 3) {
                this.f6743Z0.setAlpha(1.0f);
            } else {
                this.f6743Z0.setAlpha(0.33f);
            }
            this.f6743Z0.setTranslationY(q0.T.y(-54.5f) + R6());
        } else if (this.x5) {
            this.f6740W0.setVisibility(0);
            this.e4.setVisibility(8);
            o(C0286o.f5574I);
            this.f6743Z0.setTranslationY(q0.T.y(-108.25f) + R6());
        }
        float f2 = this.x5 ? -10.0f : 30.5f;
        this.f6741X0.setAlpha(0.0f);
        this.f6738U0.setAlpha(0.0f);
        this.f6735R0.setAlpha(0.0f);
        if (this.w5) {
            this.f6742Y0.setAlpha(1.0f);
            this.f6742Y0.setScaleX(0.9f);
            this.f6742Y0.setScaleY(0.9f);
            this.f6742Y0.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
            this.f6741X0.setAlpha(0.0f);
            this.f6741X0.setTranslationY((int) q0.T.y(f2 + 35.0f));
            this.f6741X0.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
            this.f6738U0.setAlpha(0.0f);
            this.f6738U0.setTranslationY((int) q0.T.y(80.0f + f2));
            this.f6738U0.animate().alpha(1.0f).setDuration(C0286o.f5602W).setStartDelay(this.w5 ? 0L : 150L).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6735R0.setAlpha(0.0f);
            this.f6735R0.setTranslationY((int) q0.T.y((77.0f + f2) - 2.0f));
            this.f6735R0.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
            this.e4.setAlpha(0.0f);
            this.e4.setTranslationY((int) q0.T.y(42.0f + f2));
            this.e4.animate().alpha(1.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
        } else {
            float f3 = f2 + 35.0f;
            this.f6741X0.setTranslationY(((int) q0.T.y(f3)) + ((int) q0.T.y(40.0f)));
            this.f6741X0.animate().alpha(1.0f).translationY((int) q0.T.y(f3)).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
            float f4 = 80.0f + f2;
            this.f6738U0.setTranslationY(((int) q0.T.y(f4)) + ((int) q0.T.y(40.0f)));
            this.f6738U0.animate().alpha(1.0f).translationY((int) q0.T.y(f4)).setDuration(C0286o.f5602W).setStartDelay(this.w5 ? 0L : 150L).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            float f5 = 77.0f + f2;
            this.f6735R0.setTranslationY(((int) q0.T.y((this.x5 ? 0 : -2) + f5)) + ((int) q0.T.y(40.0f)));
            this.f6735R0.animate().alpha(1.0f).translationY((int) q0.T.y(f5 + (this.x5 ? 0 : -2))).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
            this.f6743Z0.setVisibility(0);
            this.f6729L0.setTranslationY((int) q0.T.y(-50.0f));
            this.f6729L0.animate().translationY(0.0f).setDuration(C0286o.f5606Y).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6730M0.setTranslationY((int) q0.T.y(-50.0f));
            this.f6730M0.animate().translationY(0.0f).setDuration(C0286o.f5606Y).setStartDelay(75L).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6730M0.setAlpha(0.0f);
            this.f6730M0.animate().alpha(1.0f).setStartDelay(75L);
            this.f6731N0.setTranslationY((int) q0.T.y(-50.0f));
            this.f6731N0.animate().translationY(0.0f).setDuration(C0286o.f5606Y).setStartDelay(150L).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6731N0.setAlpha(0.0f);
            this.f6731N0.animate().alpha(1.0f).setStartDelay(150L);
            this.f6732O0.setTranslationY((int) q0.T.y(-50.0f));
            this.f6732O0.animate().translationY(0.0f).setDuration(C0286o.f5606Y).setStartDelay(225L).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6732O0.setAlpha(0.0f);
            this.f6732O0.animate().alpha(1.0f).setStartDelay(225L);
            this.f6733P0.setTranslationY((int) q0.T.y(-50.0f));
            this.f6733P0.animate().translationY(0.0f).setDuration(C0286o.f5606Y).setStartDelay(300L).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            this.f6733P0.setAlpha(0.0f);
            this.f6733P0.animate().alpha(1.0f).setStartDelay(300L);
        }
        this.l3.setAlpha(0.0f);
        float f6 = f2 + 35.0f;
        this.l3.setTranslationY(((int) q0.T.y(f6)) + ((int) q0.T.y(40.0f)));
        this.l3.animate().alpha(1.0f).translationY((int) q0.T.y(f6)).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f));
        this.f6724G0.clearAnimation();
        this.f6724G0.animate().alpha(0.7f).setDuration(300L).setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p0.F4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f6229a.zb(valueAnimator);
            }
        }).withLayer().withEndAction(new Runnable() { // from class: p0.G4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6236a.Ab();
            }
        });
        if (this.w5) {
            this.j4.getLayoutParams().height = (int) q0.T.y(105.0f);
        } else {
            this.j4.getLayoutParams().height = (int) q0.T.y(243.5f);
        }
        this.j4.setAlpha(1.0f);
        this.j4.setScaleX(1.0f);
        this.j4.setScaleY(1.0f);
        this.j4.animate().scaleX(1.015f).scaleY(1.015f).setDuration(999999999).setInterpolator(new CycleInterpolator(571428));
        int i17 = this.C5;
        if ((i17 != 1 || iH0 <= 0) && (!q0.T.m1(i17) || (iH0 <= 0 && U7 <= 0))) {
            int i18 = this.C5;
            if (i18 == 1) {
                if (Math.max((iH0 + ((int) q0.T.y(U7))) - ((int) q0.T.y(3.0f)), C0286o.f5598U) <= 0.0f) {
                    return;
                }
            } else if (!q0.T.m1(i18) || Math.max((iH0 + ((int) q0.T.y(U7))) - ((int) q0.T.y(3.0f)), C0286o.f5598U) <= 0.0f) {
                return;
            }
        }
        pd();
        ValueAnimator valueAnimatorOfObject3 = ValueAnimator.ofObject(new ArgbEvaluator(), 0, Integer.valueOf(Color.parseColor("#000000")));
        valueAnimatorOfObject3.setDuration(C0286o.f5606Y);
        valueAnimatorOfObject3.addUpdateListener(new o());
        valueAnimatorOfObject3.start();
    }

    private int R6() {
        int i2 = -((int) q0.T.C(q0.T.H0(this.f6754i0) / 2, this.f6754i0));
        if (this.C5 != 1) {
            return 0;
        }
        return i2;
    }

    private FrameLayout R7(I i2) {
        int iOrdinal = i2.ordinal();
        if (iOrdinal == 0) {
            return this.M1;
        }
        if (iOrdinal == 1) {
            return this.t3;
        }
        if (iOrdinal == 2) {
            return this.L4;
        }
        if (iOrdinal == 3) {
            return this.T4;
        }
        if (iOrdinal == 4) {
            return this.W4;
        }
        if (iOrdinal == 5) {
            return this.B4;
        }
        throw new IllegalArgumentException("Unknown bar type: " + i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ra(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMER_INDEX", 0);
        this.N6 = q0.T.V0();
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        ud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Rb(boolean z2) {
        me(false);
        if (z2) {
            this.T4.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Rc() {
        int i2;
        z7();
        if (this.f6756k0 || !this.f6755j0 || this.l7 == null) {
            return;
        }
        if (C0286o.f5620d0) {
            G7();
            i2 = 150;
        } else {
            i2 = 0;
        }
        this.v5.postDelayed(new Runnable() { // from class: p0.M3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6276a.H9();
            }
        }, i2);
        int i3 = C0286o.f5572H;
        if (i3 == 3 || i3 == 4) {
            C0272a c0272aK0 = q0.T.k0();
            c0272aK0.f5525f = -1.0f;
            q0.T.P1(C0286o.f5572H, c0272aK0);
        }
        this.R3.setText("MF");
    }

    private void S6() {
        this.f6742Y0.setTranslationY(R6() + ((int) q0.T.y(15.0f)));
    }

    private int S7() {
        return C0286o.f5642m.e("LOW_POWER_MODE") > 0 ? 2000 : 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S8() {
        Nc("TEMP_VIEW_TAG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void S9(ArrayList arrayList, int i2, float f2) {
        ((View) arrayList.get(i2)).clearAnimation();
        ((View) arrayList.get(i2)).setAlpha(f2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sa(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMER_INDEX", 1);
        this.N6 = q0.T.V0();
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        ud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Sb(boolean z2) {
        me(false);
        if (z2) {
            this.T4.setVisibility(8);
        }
    }

    private void Sc() {
        View[] viewArr = {this.P2, this.Q2, this.S2, this.T2, this.U2, this.X2, this.Y2, this.Z2};
        for (int i2 = 0; i2 < 8; i2++) {
            View view = viewArr[i2];
            q0.T.L1(view, this.f6754i0, T.f.UNSET, false);
            GradientDrawable gradientDrawable = (GradientDrawable) k0().getDrawable(R.drawable.onscreenbutton_neutral, null).getConstantState().newDrawable().mutate();
            gradientDrawable.setStroke((int) (C0286o.f5578K * C0286o.f5665x0), C0286o.f5646o);
            view.setBackground(gradientDrawable);
            if (view.getClass() == TextView.class) {
                ((TextView) view).setTypeface(Typeface.MONOSPACE);
            }
        }
        this.P2.setTypeface(Typeface.MONOSPACE);
    }

    private String T7(float f2) {
        Rational rational = q0.T.f6907a.f7098s0;
        if (rational == null || rational.isZero() || rational.isNaN()) {
            rational = Rational.ZERO;
        }
        if (rational.isZero()) {
            f2 = 0.0f;
        }
        C0569f c0569f = q0.T.f6907a;
        int i2 = c0569f.f7102u0;
        int i3 = c0569f.f7100t0;
        float fAbs = Math.abs(i2 - i3);
        float fRound = Math.round(f2 * fAbs) / fAbs;
        return (((double) fRound) > 0.5d ? "+" : "") + String.format("%.1f", Float.valueOf((i3 + (fAbs * fRound)) * rational.floatValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T9(final ArrayList arrayList, final int i2, final float f2) {
        this.v5.post(new Runnable() { // from class: p0.X4
            @Override // java.lang.Runnable
            public final void run() {
                x5.S9(arrayList, i2, f2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ta(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMER_INDEX", 2);
        this.N6 = q0.T.V0();
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        ud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Tb(boolean z2, float f2, int i2) {
        this.m3.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(f2 + this.m3.getPaddingRight());
        this.m3.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY((-i2) + this.m3.getPaddingBottom());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Tc(int i2) {
        if (i2 < 0) {
            return;
        }
        if (this.h6) {
            x7(I.VX, false, i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4);
        }
        boolean[] zArr = {this.d6, this.e6, this.f6, this.g6, this.c6};
        if (!zArr[i2]) {
            for (int i3 = 0; i3 < 5; i3++) {
                if (i3 != i2) {
                    if (i3 == 0) {
                        if (zArr[i3]) {
                            x7(I.FLASH, false, true);
                        }
                    } else if (i3 == 1) {
                        if (zArr[i3]) {
                            x7(I.WHITE_BALANCE, false, true);
                        }
                    } else if (i3 == 2) {
                        if (zArr[i3]) {
                            x7(I.ISO, false, true);
                        }
                    } else if (i3 == 3) {
                        if (zArr[i3]) {
                            x7(I.SHUTTER, false, true);
                        }
                    } else if (i3 == 4 && zArr[i3]) {
                        x7(I.FOCUS, false, true);
                    }
                }
            }
        }
        View[] viewArr = {this.f6747d1.getChildAt(0), this.f6747d1.getChildAt(1), this.f6747d1.getChildAt(2), this.f6747d1.getChildAt(3), this.f6747d1.getChildAt(4)};
        for (int i4 = 0; i4 < 5; i4++) {
            viewArr[i4].setBackgroundColor(0);
        }
        if (this.C5 == 0) {
            GradientDrawable gradientDrawable = (GradientDrawable) k0().getDrawable(R.drawable.bottom_bar_top_area_highlight, null);
            gradientDrawable.setColor(C0286o.f5652r);
            gradientDrawable.setStroke((int) (C0286o.f5578K * 1.0f), C0286o.f5650q);
            viewArr[4 - i2].setBackground(gradientDrawable);
            return;
        }
        GradientDrawable gradientDrawable2 = (GradientDrawable) k0().getDrawable(R.drawable.bottom_bar_top_area_highlight, null);
        gradientDrawable2.setColor(C0286o.f5652r);
        gradientDrawable2.setStroke((int) (C0286o.f5578K * 1.0f), C0286o.f5650q);
        viewArr[i2].setBackground(gradientDrawable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U8() {
        if (this.l7 != null) {
            I7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ua(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMER_INDEX", 3);
        this.N6 = q0.T.V0();
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        ud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ub(boolean z2, float f2) {
        this.x4.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX((((f2 + this.x4.getPaddingRight()) + (this.x4.getWidth() / 2)) - (this.x4.getHeight() / 2)) + ((FrameLayout.LayoutParams) this.y4.getLayoutParams()).rightMargin);
        this.x4.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY(0.0f);
    }

    private void Uc() {
        if (this.N6 == 0) {
            this.K1.performClick();
            return;
        }
        this.O6 = true;
        this.O2.setText("" + this.N6);
        this.v5.postDelayed(new Runnable() { // from class: p0.i3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6529a.I9();
            }
        }, 100L);
        Timer timer = new Timer();
        this.P6 = timer;
        timer.scheduleAtFixedRate(new s(), 0L, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ud, reason: merged with bridge method [inline-methods] */
    public void Ib() throws Resources.NotFoundException {
        if (this.A5) {
            this.v5.postDelayed(new Runnable() { // from class: p0.W2
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.f6351a.Ib();
                }
            }, 100L);
            return;
        }
        y7(false);
        n0.S s2 = this.x7;
        if (s2 != null) {
            this.f6758m0.removeView(s2);
        }
        this.x7 = new n0.S(this.f6754i0);
        this.f6758m0.addView(this.x7, this.f6758m0.indexOfChild(this.p5));
        this.x7.getLayoutParams().width = -1;
        this.x7.getLayoutParams().height = (int) q0.T.y(312.0f);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        this.A5 = true;
        this.y5 = true;
        this.x7.g0();
        if (this.w5) {
            w9(false);
        } else if (this.x5) {
            C9(false);
        }
        this.x7.clearAnimation();
        this.x7.setTranslationY(-q0.T.y(312.0f));
        this.x7.animate().translationY(0.0f).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.X2
            @Override // java.lang.Runnable
            public final void run() {
                this.f6357a.Jb();
            }
        });
        int iIndexOfChild = this.f6758m0.indexOfChild(this.x7);
        final View viewYc = yc("SETTINGS_PANEL_TEMP_VIEW_TAG");
        if (viewYc != null) {
            viewYc.setBackgroundColor(-16777216);
            viewYc.setOnTouchListener(new View.OnTouchListener() { // from class: p0.Y2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f6366a.Kb(viewYc, view, motionEvent);
                }
            });
            this.f6758m0.addView(viewYc, iIndexOfChild);
            ((AbstractActivityC0157u) this.f6754i0).runOnUiThread(new Runnable() { // from class: p0.Z2
                @Override // java.lang.Runnable
                public final void run() {
                    x5.Lb(viewYc);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void V8() {
        this.O6 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Va(View view) {
        C0286o.f5642m.l("USER_PREFS_TIMER_INDEX", 4);
        this.N6 = q0.T.V0();
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        ud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Vb(boolean z2, float f2, int i2) {
        this.m3.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX((f2 + this.m3.getWidth()) - this.m3.getPaddingBottom());
        this.m3.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY((-i2) + this.m3.getPaddingBottom());
    }

    private void Vc(final GridView gridView, final int i2) {
        this.v5.post(new Runnable() { // from class: p0.S2
            @Override // java.lang.Runnable
            public final void run() {
                this.f6320a.M9(gridView, i2);
            }
        });
    }

    private void Vd() {
        if (a()) {
            j(false);
        } else {
            this.L1.setIsRecordingVideo(true);
            this.L1.invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W6() {
        if (this.L6 || this.M6) {
            return;
        }
        this.L6 = true;
        FrameLayout frameLayout = this.f6724G0;
        frameLayout.setScaleX(frameLayout.getScaleX() * 3.0f);
        FrameLayout frameLayout2 = this.f6724G0;
        frameLayout2.setScaleY(frameLayout2.getScaleY() * 3.0f);
        int iY = (int) q0.T.y(-48.0f);
        ((TextView) this.C2.getChildAt(0)).setText(((Object) k0().getText(R.string.focus)) + " (3X)");
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        this.M6 = true;
        int i2 = this.C5;
        if (i2 == 0) {
            this.M1.animate().translationXBy(iY).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.x3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6716a.F8();
                }
            });
        } else if (i2 == 8) {
            this.M1.animate().translationXBy(-iY).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.y3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6828a.G8();
                }
            });
        } else {
            this.M1.animate().translationYBy(iY).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.z3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6836a.H8();
                }
            });
        }
        qe(true);
    }

    private String W7() throws NumberFormatException {
        String strQ0 = q0(R.string.tap_to_scan_for_mic);
        try {
            for (MicrophoneInfo microphoneInfo : ((AudioManager) K().getSystemService("audio")).getMicrophones()) {
                int type = microphoneInfo.getType();
                if (type == 3 || type == 4 || type == 5 || type == 6 || type == 7 || type == 11 || type == 19 || type == 22 || type == 26) {
                    if (type != 7 || Build.VERSION.SDK_INT < 33 || C0564a.f(this.f6754i0)) {
                        strQ0 = microphoneInfo.getDescription();
                        if (strQ0.equals("")) {
                            return "EXT-MIC";
                        }
                        try {
                            strQ0 = "EXT-MIC ID: " + Integer.parseInt(strQ0);
                        } catch (NumberFormatException unused) {
                        }
                        try {
                            return "EXT-MIC ID: " + Double.parseDouble(strQ0);
                        } catch (NumberFormatException unused2) {
                            return strQ0;
                        }
                    }
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        return strQ0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W8() {
        this.O2.setText("");
        this.O2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void W9() {
        pe(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wa(View view) {
        int iE = C0286o.f5642m.e("RESUME_SETTINGS") + 1;
        if (iE > 2) {
            iE = 0;
        }
        C0286o.f5642m.l("RESUME_SETTINGS", iE);
        ve();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Wb(boolean z2, float f2) {
        this.x4.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(((((f2 + this.x4.getWidth()) - this.x4.getPaddingBottom()) - (this.x4.getWidth() / 2)) + (this.x4.getHeight() / 2)) - ((FrameLayout.LayoutParams) this.y4.getLayoutParams()).leftMargin).translationY(0.0f);
    }

    private void Wc() {
        C0286o.f5635i0 = C0286o.b.LOCK;
        b8(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Wd() {
        this.P1.clearAnimation();
        this.O1.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Point X6(Point point, boolean z2) {
        Point point2 = new Point(point.x, point.y);
        C0631b c0631bF = B.L.q(this.f6758m0).f(Z.m.d() | Z.m.a());
        Rect rect = new Rect();
        this.f6725H0.getGlobalVisibleRect(rect);
        int i2 = this.C5;
        if (i2 == 0) {
            point2.x += rect.left - (z2 ? c0631bF.f7426a : 0);
        } else if (i2 == 8) {
            int i3 = c0631bF.f7428c;
            if (i3 <= 0 || c0631bF.f7426a != 0) {
                point2.x += rect.left - (z2 ? i3 : 0);
            } else {
                point2.x += rect.left;
            }
        } else {
            point2.y += rect.top - (z2 ? c0631bF.f7427b : 0);
        }
        return point2;
    }

    private FrameLayout[] X7(I i2) {
        FrameLayout[] frameLayoutArr = {this.M1, this.t3, this.L4, this.T4, this.W4, this.B4};
        FrameLayout[] frameLayoutArr2 = new FrameLayout[5];
        FrameLayout frameLayoutR7 = R7(i2);
        int i3 = 0;
        for (int i4 = 0; i4 < 6; i4++) {
            FrameLayout frameLayout = frameLayoutArr[i4];
            if (frameLayout != frameLayoutR7) {
                frameLayoutArr2[i3] = frameLayout;
                i3++;
            }
        }
        return frameLayoutArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void X8() {
        this.k5.setLayoutTransition(this.v6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Xa(TextView textView, int i2, KeyEvent keyEvent) throws NumberFormatException {
        if (i2 != 6) {
            return false;
        }
        d8();
        return false;
    }

    private void Xc(boolean z2) {
        int height;
        int width;
        float f2;
        J j2;
        C0286o.f5635i0 = C0286o.b.SPOT;
        if (!z2 && (new Date().getTime() - this.U5.getTime() < 500 || this.Q6 == null || (j2 = this.l7) == null || j2.s())) {
            return;
        }
        Point pointQ0 = q0.T.Q0(this.f6754i0);
        if (z2) {
            width = this.z2.getWidth() + (((pointQ0.x - this.z2.getWidth()) - this.A2.getWidth()) / 2);
            height = this.x2.getHeight() + (((pointQ0.y - this.x2.getHeight()) - this.y2.getHeight()) / 2);
            int i2 = this.C5;
            if (i2 == 0) {
                f2 = width + this.t7;
            } else if (i2 == 8) {
                f2 = width - this.t7;
            } else {
                height = (int) (height + this.t7);
            }
            width = (int) f2;
        } else {
            this.H5 = true;
            this.V5 = true;
            Point point = this.Q6;
            int i3 = point.x;
            height = point.y;
            width = i3;
        }
        b8(new Point(width, height));
    }

    private void Xd() {
        cc();
        Mc();
        q0.T.Q(new View[]{this.F2});
        this.K1.clearAnimation();
        this.a3.setVisibility(8);
        if (C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1) {
            v7();
            w7();
        }
        Timer timer = this.b7;
        if (timer != null) {
            timer.cancel();
        }
        this.v5.postDelayed(new Runnable() { // from class: p0.E4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6213a.Mb();
            }
        }, 100L);
    }

    private boolean Y6() {
        return !this.f6756k0;
    }

    private String Y7() {
        Size sizeZ0 = q0.T.Z0();
        if (sizeZ0.getHeight() == 4320) {
            return "8K";
        }
        if (sizeZ0.getHeight() > 2160) {
            return q0.T.I0(q0.T.a1(sizeZ0)) + "K";
        }
        if (sizeZ0.getHeight() == 2160) {
            return "4K";
        }
        return sizeZ0.getHeight() + "P";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Y8(I i2, FrameLayout frameLayout) {
        if (Q7(i2)) {
            frameLayout.setAlpha(0.2f);
            frameLayout.setVisibility(8);
        }
        ad(i2, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean Ya(TextView textView, int i2, KeyEvent keyEvent) throws NumberFormatException {
        if (i2 != 6) {
            return false;
        }
        d8();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Yb() {
        Xb();
        this.v5.post(new Runnable() { // from class: p0.S4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6324a.Xb();
            }
        });
    }

    private void Yc(boolean z2) {
        Point pointQ0 = q0.T.Q0(this.f6754i0);
        int i2 = pointQ0.x;
        int i3 = pointQ0.y;
        if (q0.T.m1(this.C5)) {
            i2 -= this.W5;
        } else {
            i3 -= this.X5;
        }
        Rect rectF = q0.T.F(i2, i3, this.C5, false, D8());
        int iHeight = (i3 - rectF.height()) / 2;
        if (iHeight < 1) {
            iHeight = 0;
        }
        if (q0.T.m1(this.C5)) {
            q0.T.l(this.x2, i2, iHeight, z2 ? C0286o.f5602W : 0L);
            q0.T.l(this.y2, i2, iHeight, z2 ? C0286o.f5602W : 0L);
        } else {
            q0.T.l(this.x2, i2, ((int) this.t7) + iHeight, z2 ? C0286o.f5602W : 0L);
            q0.T.l(this.y2, i2, iHeight - ((int) this.t7), z2 ? C0286o.f5602W : 0L);
        }
        int iWidth = (i2 - rectF.width()) / 2;
        int i4 = iWidth >= 1 ? iWidth : 0;
        if (q0.T.m1(this.C5)) {
            q0.T.l(this.z2, ((int) this.t7) + i4, i3, z2 ? C0286o.f5602W : 0L);
            q0.T.l(this.A2, i4 - ((int) this.t7), i3, z2 ? C0286o.f5602W : 0L);
        } else {
            q0.T.l(this.z2, i4, i3, z2 ? C0286o.f5602W : 0L);
            q0.T.l(this.A2, i4, i3, z2 ? C0286o.f5602W : 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z6(final View view) {
        if (view == null) {
            return;
        }
        view.clearAnimation();
        view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(C0286o.f5606Y).setInterpolator(new OvershootInterpolator(10.0f)).withLayer();
        view.animate().scaleX(0.9f).scaleY(0.9f).setDuration(250L).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.U2
            @Override // java.lang.Runnable
            public final void run() {
                x5.I8(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z8() {
        this.T1.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Z9(View view) throws Resources.NotFoundException {
        if (this.f6755j0) {
            if (this.V5) {
                this.V5 = false;
                this.Q6 = null;
                return;
            }
            Point point = this.q6;
            if (point != null) {
                double d2 = point.x;
                double d3 = point.y;
                Point point2 = this.o6;
                if (Math.hypot(point2.x - d2, point2.y - d3) > q0.T.y(10.0f)) {
                    return;
                }
            }
            n8(false);
            this.Q6 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Za(View view) {
        int iE = C0286o.f5642m.e("IMAGE_PLUS") + 1;
        if (iE > 1) {
            iE = 0;
        }
        C0286o.f5642m.l("IMAGE_PLUS", iE);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        t();
        this.l7.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Zb(Animation animation, Animation animation2) {
        if (animation != null) {
            try {
                animation.setDuration(0L);
                this.X1.startAnimation(animation);
            } catch (Exception unused) {
                return;
            }
        }
        if (animation2 != null) {
            animation2.setDuration(0L);
            this.Y1.startAnimation(animation2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zc(int i2, boolean z2) throws Resources.NotFoundException {
        int i3;
        String upperCase;
        String upperCase2;
        int i4 = C0286o.f5572H;
        C0286o.f5572H = i2;
        C0286o.f5642m.l("CurrentCameraMode", C0286o.f5572H);
        int i5 = C0286o.f5572H;
        if (i5 == 0 || i5 == 3 || i5 == 4) {
            C0286o.f5647o0 = false;
        }
        if ((i4 == 0 || i2 > 2) && !C0286o.f5655s0) {
            q0.T.N1();
        }
        this.f6720C0.setIndex(C0286o.f5572H);
        this.f6751g1.a();
        this.f6734Q0.setTranslationX(r3.getWidth() * C0286o.f5572H);
        this.F1.setVisibility(0);
        this.m4.setVisibility(8);
        int i6 = C0286o.f5572H;
        if (i6 == 0) {
            this.D1.setText("A");
            this.F1.setText(q0(R.string.auto_mode_desc));
        } else if (i6 == 1) {
            this.D1.setText("P");
            this.F1.setText(q0(R.string.p_mode_desc));
        } else if (i6 == 2) {
            this.D1.setText("M");
            this.F1.setText(q0(R.string.m_mode_desc));
        } else if (i6 == 3) {
            this.F1.setVisibility(8);
            this.m4.setVisibility(0);
            this.D1.setText("C1");
            this.s4.setText(T7(q0.T.k0().f5526g));
            this.t4.setText(q0.T.p0(Q()).toUpperCase());
            this.u4.setText(q0.T.m0(Q()).toUpperCase());
            this.v4.setText(q0.T.o0(Q()).toUpperCase());
            TextView textView = this.w4;
            if (q0.T.k0().f5525f < 0.0f) {
                upperCase = q0(R.string.auto).toUpperCase();
            } else {
                upperCase = "MF " + ((int) (q0.T.k0().f5525f * 100.0f));
            }
            textView.setText(upperCase);
        } else if (i6 == 4) {
            this.F1.setVisibility(8);
            this.m4.setVisibility(0);
            this.D1.setText("C2");
            this.s4.setText(T7(q0.T.k0().f5526g));
            this.t4.setText(q0.T.p0(Q()).toUpperCase());
            this.u4.setText(q0.T.m0(Q()).toUpperCase());
            this.v4.setText(q0.T.o0(Q()).toUpperCase());
            TextView textView2 = this.w4;
            if (q0.T.k0().f5525f < 0.0f) {
                upperCase2 = q0(R.string.auto).toUpperCase();
            } else {
                upperCase2 = "MF " + ((int) (q0.T.k0().f5525f * 100.0f));
            }
            textView2.setText(upperCase2);
        }
        this.E1.setText(this.D1.getText());
        V9();
        if (this.f6755j0) {
            if (i4 > 2 && i2 <= 2) {
                dd(0.5f, true);
            }
            int size = q0.T.k0().f5521b;
            if (this.l7.o0(T.o.ISO, size) < size) {
                size = this.i7.size() - 1;
            }
            int iO0 = this.l7.o0(T.o.SHUTTER, q0.T.k0().f5522c);
            boolean zIsSoundEffectsEnabled = this.l1.isSoundEffectsEnabled();
            this.l1.setSoundEffectsEnabled(false);
            this.B1.setSoundEffectsEnabled(false);
            g8(this.l1, size - 1, -9999L, z2);
            rd(q0.T.k0().f5523d, -9999, z2);
            g8(this.B1, iO0 - 1, -10000L, z2);
            this.l1.setSoundEffectsEnabled(zIsSoundEffectsEnabled);
            this.B1.setSoundEffectsEnabled(zIsSoundEffectsEnabled);
            C0272a c0272aK0 = q0.T.k0();
            if (!this.w5 && ((i3 = C0286o.f5572H) == 3 || i3 == 4)) {
                float f2 = c0272aK0.f5525f;
                if (f2 >= 0.0f) {
                    if (q0.T.f6907a.f7087n) {
                        C0286o.f5626f0 = f2;
                        I7();
                    } else {
                        c0272aK0.f5525f = -1.0f;
                        q0.T.P1(C0286o.f5572H, c0272aK0);
                    }
                } else if (C0286o.f5620d0) {
                    Rc();
                }
            }
            int i7 = C0286o.f5572H;
            if (i7 != 3 && i7 != 4 && ((i4 == 3 || i4 == 4) && C0286o.f5620d0)) {
                Rc();
            }
        }
        e8();
        D(true);
    }

    private void a7(final View view) {
        if (view == null) {
            return;
        }
        view.clearAnimation();
        view.setScaleX(0.8f);
        view.setScaleY(0.8f);
        view.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(C0286o.f5606Y).setInterpolator(new OvershootInterpolator(10.0f)).withLayer().withEndAction(new Runnable() { // from class: p0.t4
            @Override // java.lang.Runnable
            public final void run() {
                view.setAlpha(1.0f);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a9(Drawable drawable) {
        if (E8()) {
            this.m2.setBackground(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean aa(View view, MotionEvent motionEvent) {
        MotionEvent motionEventZ1 = q0.T.Z1(view, this.f6725H0, motionEvent);
        this.f6725H0.dispatchTouchEvent(motionEventZ1);
        motionEventZ1.recycle();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ab(View view) {
        i8(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ac(boolean z2) {
        we(false);
        if (z2) {
            this.W4.setVisibility(8);
        }
    }

    private void ad(I i2, boolean z2) {
        int iOrdinal = i2.ordinal();
        if (iOrdinal == 0) {
            this.i6 = z2;
            return;
        }
        if (iOrdinal == 1) {
            this.j6 = z2;
            return;
        }
        if (iOrdinal == 2) {
            this.k6 = z2;
            return;
        }
        if (iOrdinal == 3) {
            this.l6 = z2;
            return;
        }
        if (iOrdinal == 4) {
            this.m6 = z2;
        } else {
            if (iOrdinal == 5) {
                this.n6 = z2;
                return;
            }
            throw new IllegalArgumentException("Unknown bar type: " + i2);
        }
    }

    private boolean ae() {
        return this.C5 != 1 ? this.f6758m0.getWidth() > this.f6758m0.getHeight() : this.f6758m0.getHeight() > this.f6758m0.getWidth();
    }

    private void b7() {
        if (((ViewGroup) this.f6724G0.findViewWithTag("BLUR_VIEW_PARENT_TAG")) != null) {
            float width = r0.getWidth() / r0.getHeight();
            float fJ0 = q0.T.j0(D8());
            if (width != fJ0) {
                ViewGroup viewGroup = (ViewGroup) this.f6724G0.findViewWithTag("BLUR_VIEW_PARENT_TAG");
                j7();
                if (viewGroup != null) {
                    AutoFitTextureView autoFitTextureViewZ7 = Z7();
                    int width2 = autoFitTextureViewZ7.getWidth();
                    int height = (int) (width2 * fJ0);
                    if (q0.T.m1(this.C5)) {
                        height = autoFitTextureViewZ7.getHeight();
                        width2 = (int) (height * fJ0);
                    }
                    q0.T.l(viewGroup, width2, height, C0286o.f5602W);
                }
                if (q0.T.m1(this.C5)) {
                    viewGroup.animate().setInterpolator(new DecelerateInterpolator(1.25f)).translationX(this.t7).setDuration(C0286o.f5602W);
                    viewGroup.setTranslationY(0.0f);
                } else {
                    viewGroup.setTranslationX(0.0f);
                    viewGroup.animate().setInterpolator(new DecelerateInterpolator(1.25f)).translationY(this.t7).setDuration(C0286o.f5602W);
                }
            }
        }
        le(true);
        pe(true);
        Yc(true);
        qe(true);
    }

    private void b8(Point point) {
        J j2;
        J j3;
        if (point == null) {
            point = new Point();
        }
        C0286o.f5637j0 = point;
        int i2 = point.x;
        int i3 = point.y;
        int width = i2 - (this.s2.getWidth() / 2);
        int height = i3 - (this.s2.getHeight() / 2);
        if (width < 0) {
            width = 0;
        }
        if (height < 0) {
            height = 0;
        }
        if (C0286o.f5635i0 == C0286o.b.AUTO) {
            if (this.s2.getVisibility() == 0) {
                this.s2.animate().scaleX(0.1f).scaleY(0.1f).alpha(0.0f).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().setDuration(C0286o.f5602W).withLayer().withEndAction(new Runnable() { // from class: p0.w5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6641a.h9();
                    }
                });
                this.s2.invalidate();
            } else {
                this.s2.setVisibility(4);
            }
            this.W3.getChildAt(0).setBackground(k0().getDrawable(R.drawable.transparent, null));
            ((TextView) this.W3.getChildAt(1)).setText("AE");
            q0.T.L1(this.W3, this.f6754i0, T.f.UNSET, false);
            this.W3.setBackground(k0().getDrawable(R.drawable.transparent, null));
            ((TextView) this.W3.getChildAt(1)).setTextAppearance(R.style.textStyleMediumUnselected);
            if (!this.f6755j0 || (j3 = this.l7) == null) {
                return;
            }
            j3.n0();
            return;
        }
        if (C0286o.f5635i0 == C0286o.b.LOCK) {
            this.s2.setVisibility(4);
            q0.T.L1(this.W3, this.f6754i0, T.f.SET, false);
            this.W3.setBackground(k0().getDrawable(R.drawable.transparent, null));
            this.W3.getChildAt(0).setBackground(k0().getDrawable(R.drawable.onscreen_button_selected, null));
            ((TextView) this.W3.getChildAt(1)).setText("AE-L");
            if (!this.f6755j0 || (j2 = this.l7) == null) {
                return;
            }
            j2.T();
            return;
        }
        if (C0286o.f5635i0 == C0286o.b.SPOT) {
            if (this.s2.getVisibility() != 0) {
                Point pointQ0 = q0.T.Q0(this.f6754i0);
                int width2 = (pointQ0.x / 2) - (this.s2.getWidth() / 2);
                int height2 = (pointQ0.y / 2) - (this.s2.getHeight() / 2);
                this.s2.setTranslationX(width2);
                this.s2.setTranslationY(height2);
                this.s2.setAlpha(0.2f);
            }
            this.s2.animate().translationX(width).translationY(height).scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().setDuration(C0286o.f5604X).withLayer();
            if (this.f6755j0 && this.l7 != null) {
                this.s2.setVisibility(0);
                this.l7.R0(Jc(point));
            }
            q0.T.L1(this.W3, this.f6754i0, T.f.SET, false);
            this.W3.setBackground(k0().getDrawable(R.drawable.transparent, null));
            this.W3.getChildAt(0).setBackground(k0().getDrawable(R.drawable.onscreen_button_selected, null));
            ((TextView) this.W3.getChildAt(1)).setText("[ • ]");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b9() {
        this.l7.X(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ba(View view) {
        this.f6725H0.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void bb(View view) {
        i8(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void bc(boolean z2) {
        we(false);
        if (z2) {
            this.W4.setVisibility(8);
        }
    }

    private void bd(I i2, boolean z2) {
        int iOrdinal = i2.ordinal();
        if (iOrdinal == 0) {
            this.c6 = z2;
            return;
        }
        if (iOrdinal == 1) {
            this.d6 = z2;
            return;
        }
        if (iOrdinal == 2) {
            this.e6 = z2;
            return;
        }
        if (iOrdinal == 3) {
            this.f6 = z2;
            return;
        }
        if (iOrdinal == 4) {
            this.g6 = z2;
        } else {
            if (iOrdinal == 5) {
                this.h6 = z2;
                return;
            }
            throw new IllegalArgumentException("Unknown bar type: " + i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void be(Intent intent) {
        String str;
        int color = Color.parseColor("#fffe00");
        String string = this.z3.getText().toString();
        if (intent != null) {
            float intExtra = (intent.getIntExtra("level", -1) * 100) / intent.getIntExtra("scale", -1);
            int intExtra2 = intent.getIntExtra("plugged", -1);
            if (intExtra2 == 1) {
                str = "+" + ((int) intExtra) + "%";
            } else if (intExtra2 == 2) {
                str = "+" + ((int) intExtra) + "%";
            } else if (intExtra2 == 0) {
                str = "" + ((int) intExtra) + "%";
            } else {
                str = ((int) intExtra) + "%";
            }
            if (C0286o.f5642m.e("LOW_POWER_MODE") > 0) {
                str = "⬤ " + str;
            }
            string = str;
        } else if (C0286o.f5642m.e("LOW_POWER_MODE") > 0) {
            if (string.contains("⬤ ")) {
                string = "⬤ " + this.z3.getText().toString().replace("⬤ ", "");
            } else {
                string = "⬤ " + this.z3.getText().toString();
            }
        } else if (string.contains("⬤ ")) {
            string = this.z3.getText().toString().replace("⬤ ", "");
        }
        if (string.length() >= 2) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
            if (C0286o.f5642m.e("LOW_POWER_MODE") > 0) {
                spannableStringBuilder.setSpan(new ForegroundColorSpan(color), 0, 1, 33);
                spannableStringBuilder.setSpan(new ScaleXSpan(0.4f), 1, 2, 33);
                spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, spannableStringBuilder.length(), 33);
            }
            this.z3.setText(spannableStringBuilder);
        }
    }

    private void c7() {
        J j2;
        View viewFindViewWithTag;
        int i2;
        int i3;
        if (this.f6754i0 == null || (j2 = this.l7) == null || !j2.n()) {
            return;
        }
        KeyEvent.Callback callbackZ7 = Z7();
        if (C0286o.f5583M0) {
            callbackZ7 = this.f6758m0.findViewWithTag(C0286o.f5581L0);
        }
        if (callbackZ7 == null) {
            return;
        }
        AutoFitTextureView autoFitTextureView = (AutoFitTextureView) callbackZ7;
        if (!autoFitTextureView.isAvailable() || autoFitTextureView.getWidth() == 0 || autoFitTextureView.getHeight() == 0) {
            return;
        }
        autoFitTextureView.setAlpha(0.0f);
        ViewGroup viewGroup = (ViewGroup) this.f6724G0.findViewWithTag("BLUR_VIEW_PARENT_TAG");
        if (viewGroup != null && (viewFindViewWithTag = viewGroup.findViewWithTag("BLUR_VIEW_TAG")) == null) {
            ImageView imageView = new ImageView(this.f6754i0);
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            boolean z2 = C0286o.f5583M0;
            if (!(z2 && ((i3 = this.C5) == 0 || i3 == 8)) && (z2 || (i2 = this.C5) == 0 || i2 == 8)) {
                this.U6 = autoFitTextureView.getBitmap(autoFitTextureView.getHeight() / 4, autoFitTextureView.getWidth() / 4);
            } else {
                this.U6 = autoFitTextureView.getBitmap(autoFitTextureView.getWidth() / 4, autoFitTextureView.getHeight() / 4);
            }
            if (this.U6 == null) {
                return;
            }
            int i4 = this.C5;
            if (i4 == 0) {
                if (!C0286o.f5583M0) {
                    Matrix matrix = new Matrix();
                    matrix.postRotate(-90.0f);
                    Bitmap bitmap = this.U6;
                    this.U6 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.U6.getHeight(), matrix, true);
                } else if (q0.T.f6907a.f7005A0 == 270) {
                    Matrix matrix2 = new Matrix();
                    if (q0.T.f6907a.f7068e) {
                        matrix2.postScale(-1.0f, 1.0f);
                    } else {
                        matrix2.postScale(-1.0f, -1.0f);
                    }
                    Bitmap bitmap2 = this.U6;
                    this.U6 = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), this.U6.getHeight(), matrix2, true);
                }
            } else if (i4 == 8) {
                if (C0286o.f5583M0) {
                    Matrix matrix3 = new Matrix();
                    matrix3.postRotate(-180.0f);
                    C0569f c0569f = q0.T.f6907a;
                    if (c0569f.f7005A0 == 270) {
                        if (c0569f.f7068e) {
                            matrix3.postScale(-1.0f, 1.0f);
                        } else {
                            matrix3.postScale(-1.0f, -1.0f);
                        }
                    }
                    Bitmap bitmap3 = this.U6;
                    this.U6 = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), this.U6.getHeight(), matrix3, true);
                } else {
                    Matrix matrix4 = new Matrix();
                    matrix4.postRotate(90.0f);
                    Bitmap bitmap4 = this.U6;
                    this.U6 = Bitmap.createBitmap(bitmap4, 0, 0, bitmap4.getWidth(), this.U6.getHeight(), matrix4, true);
                }
            } else if (C0286o.f5583M0) {
                Matrix matrix5 = new Matrix();
                matrix5.postRotate(90.0f);
                C0569f c0569f2 = q0.T.f6907a;
                if (c0569f2.f7005A0 == 270) {
                    if (c0569f2.f7068e) {
                        matrix5.postScale(1.0f, -1.0f);
                    } else {
                        matrix5.postScale(-1.0f, -1.0f);
                    }
                }
                Bitmap bitmap5 = this.U6;
                this.U6 = Bitmap.createBitmap(bitmap5, 0, 0, bitmap5.getWidth(), this.U6.getHeight(), matrix5, true);
            }
            Bitmap bitmap6 = this.U6;
            if (bitmap6 == null) {
                return;
            }
            Bitmap bitmapN = q0.T.n(this.T6, bitmap6, 1.5f, this.f6754i0);
            this.V6 = bitmapN;
            Bitmap bitmapN2 = q0.T.n(this.T6, bitmapN, 6.0f, this.f6754i0);
            this.W6 = bitmapN2;
            this.X6 = q0.T.n(this.T6, bitmapN2, 15.0f, this.f6754i0);
            imageView.setImageBitmap(this.V6);
            imageView.setTag("BLUR_VIEW_TAG");
            if (viewFindViewWithTag != null) {
                viewGroup.removeView(viewFindViewWithTag);
            }
            this.l7.w0(true);
            this.K7 = imageView;
            viewGroup.addView(imageView);
            q0.T.o(viewGroup, this.W6, 50, 0.0f);
            q0.T.o(viewGroup, this.X6, 100, 0.0f);
        }
    }

    private void c8(int i2, int i3) {
        if (i2 == i3) {
            return;
        }
        int i4 = 90;
        if ((i2 != 0 || i3 != 1) && ((i2 == 8 && i3 == 1) || (i2 == 1 && i3 == 0))) {
            i4 = -90;
        }
        View[] viewArr = {this.f6749f1, this.k2, this.u2, this.b2, this.c2, this.a2, this.Z1, this.W3, this.l2.getChildAt(0), this.K1, this.F2};
        for (int i5 = 0; i5 < 11; i5++) {
            View view = viewArr[i5];
            view.setRotation(i4);
            view.animate().rotation(0).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
        }
        if (this.w5 || this.x5) {
            this.f6727J0.setRotation(i4);
            this.f6727J0.animate().rotation(0).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
            return;
        }
        float f2 = i4;
        this.f6761p0.setRotation(f2);
        float f3 = 0;
        this.f6761p0.animate().rotation(f3).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
        this.f6763r0.setRotation(f2);
        this.f6763r0.animate().rotation(f3).setDuration(C0286o.f5602W).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c9() {
        K().onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean ca(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void cb(View view) {
        if (q0.T.f6907a.f7046V && !C0286o.f5642m.b("HAS_SHOWN_RAW_NOTE")) {
            this.B6 = true;
        }
        i8(2);
    }

    private void cd(ViewGroup viewGroup, String str, Typeface typeface, boolean z2) {
        TextView textView = (TextView) viewGroup.getChildAt(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new TypefaceSpan(typeface), 0, str.length(), 33);
        if (z2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.t1), 0, q0(R.string.flash_abbrev).toUpperCase().length(), 33);
            spannableStringBuilder.setSpan(new ScaleXSpan(0.5f), q0(R.string.flash_abbrev).toUpperCase().length(), q0(R.string.flash_abbrev).toUpperCase().length() + 2, 33);
        }
        textView.setText(spannableStringBuilder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ce, reason: merged with bridge method [inline-methods] */
    public void dc() {
        ViewGroup viewGroup = (ViewGroup) this.f6724G0.findViewWithTag("BLUR_VIEW_PARENT_TAG");
        if (viewGroup != null) {
            float fJ0 = q0.T.j0(D8());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
            AutoFitTextureView autoFitTextureViewZ7 = Z7();
            if (autoFitTextureViewZ7 != null) {
                int width = autoFitTextureViewZ7.getWidth();
                int height = (int) (width * fJ0);
                viewGroup.setTranslationX(0.0f);
                viewGroup.setTranslationY(this.t7);
                if (q0.T.m1(this.C5)) {
                    height = autoFitTextureViewZ7.getHeight();
                    width = (int) (height * fJ0);
                    viewGroup.setTranslationX(this.t7);
                    viewGroup.setTranslationY(0.0f);
                }
                layoutParams.gravity = 17;
                layoutParams.width = width;
                layoutParams.height = height;
                viewGroup.setLayoutParams(layoutParams);
                viewGroup.requestLayout();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d7, reason: merged with bridge method [inline-methods] */
    public void R8() {
        int i2;
        int i3;
        if (this.f6754i0 == null) {
            return;
        }
        KeyEvent.Callback callbackZ7 = Z7();
        if (C0286o.f5583M0) {
            callbackZ7 = this.f6758m0.findViewWithTag(C0286o.f5581L0);
        }
        if (callbackZ7 == null) {
            this.l7.w0(false);
            return;
        }
        AutoFitTextureView autoFitTextureView = (AutoFitTextureView) callbackZ7;
        if (!autoFitTextureView.isAvailable() || autoFitTextureView.getWidth() == 0 || autoFitTextureView.getHeight() == 0) {
            this.l7.w0(false);
            return;
        }
        autoFitTextureView.setAlpha(1.0f);
        View viewFindViewWithTag = this.f6724G0.findViewWithTag("BLUR_VIEW_PARENT_TAG");
        if (viewFindViewWithTag == null) {
            this.l7.w0(false);
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) viewFindViewWithTag;
        final ImageView imageView = (ImageView) viewGroup.findViewWithTag("BLUR_VIEW_TAG");
        if (imageView != null) {
            boolean z2 = C0286o.f5583M0;
            if (!(z2 && ((i3 = this.C5) == 0 || i3 == 8)) && (z2 || (i2 = this.C5) == 0 || i2 == 8)) {
                this.U6 = autoFitTextureView.getBitmap(autoFitTextureView.getHeight() / 4, autoFitTextureView.getWidth() / 4);
            } else {
                this.U6 = autoFitTextureView.getBitmap(autoFitTextureView.getWidth() / 4, autoFitTextureView.getHeight() / 4);
            }
            if (this.U6 == null) {
                this.l7.w0(false);
                return;
            }
            int i4 = this.C5;
            if (i4 == 0) {
                if (C0286o.f5583M0) {
                    this.U6 = autoFitTextureView.getBitmap(autoFitTextureView.getWidth() / 4, autoFitTextureView.getHeight() / 4);
                    if (q0.T.f6907a.f7005A0 == 270) {
                        Matrix matrix = new Matrix();
                        if (q0.T.f6907a.f7068e) {
                            matrix.postScale(-1.0f, 1.0f);
                        } else {
                            matrix.postScale(-1.0f, -1.0f);
                        }
                        Bitmap bitmap = this.U6;
                        this.U6 = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), this.U6.getHeight(), matrix, true);
                    }
                } else {
                    this.U6 = autoFitTextureView.getBitmap(autoFitTextureView.getHeight() / 4, autoFitTextureView.getWidth() / 4);
                    Matrix matrix2 = new Matrix();
                    matrix2.postRotate(-90.0f);
                    Bitmap bitmap2 = this.U6;
                    this.U6 = Bitmap.createBitmap(bitmap2, 0, 0, bitmap2.getWidth(), this.U6.getHeight(), matrix2, true);
                }
            } else if (i4 == 8) {
                if (C0286o.f5583M0) {
                    this.U6 = autoFitTextureView.getBitmap(autoFitTextureView.getWidth() / 4, autoFitTextureView.getHeight() / 4);
                    Matrix matrix3 = new Matrix();
                    matrix3.postRotate(-180.0f);
                    C0569f c0569f = q0.T.f6907a;
                    if (c0569f.f7005A0 == 270) {
                        if (c0569f.f7068e) {
                            matrix3.postScale(-1.0f, 1.0f);
                        } else {
                            matrix3.postScale(-1.0f, -1.0f);
                        }
                    }
                    Bitmap bitmap3 = this.U6;
                    this.U6 = Bitmap.createBitmap(bitmap3, 0, 0, bitmap3.getWidth(), this.U6.getHeight(), matrix3, true);
                } else {
                    this.U6 = autoFitTextureView.getBitmap(autoFitTextureView.getHeight() / 4, autoFitTextureView.getWidth() / 4);
                    Matrix matrix4 = new Matrix();
                    matrix4.postRotate(90.0f);
                    Bitmap bitmap4 = this.U6;
                    this.U6 = Bitmap.createBitmap(bitmap4, 0, 0, bitmap4.getWidth(), this.U6.getHeight(), matrix4, true);
                }
            } else if (C0286o.f5583M0) {
                this.U6 = autoFitTextureView.getBitmap(autoFitTextureView.getHeight() / 4, autoFitTextureView.getWidth() / 4);
                Matrix matrix5 = new Matrix();
                matrix5.postRotate(90.0f);
                C0569f c0569f2 = q0.T.f6907a;
                if (c0569f2.f7005A0 == 270) {
                    if (c0569f2.f7068e) {
                        matrix5.postScale(1.0f, -1.0f);
                    } else {
                        matrix5.postScale(-1.0f, -1.0f);
                    }
                }
                Bitmap bitmap5 = this.U6;
                this.U6 = Bitmap.createBitmap(bitmap5, 0, 0, bitmap5.getWidth(), this.U6.getHeight(), matrix5, true);
            } else {
                this.U6 = autoFitTextureView.getBitmap(autoFitTextureView.getWidth() / 4, autoFitTextureView.getHeight() / 4);
            }
            Bitmap bitmap6 = this.U6;
            if (bitmap6 == null) {
                this.l7.w0(false);
                return;
            }
            Bitmap bitmapN = q0.T.n(this.T6, bitmap6, 1.0f, this.f6754i0);
            this.V6 = bitmapN;
            Bitmap bitmapN2 = q0.T.n(this.T6, bitmapN, 4.0f, this.f6754i0);
            this.W6 = bitmapN2;
            Bitmap bitmapN3 = q0.T.n(this.T6, bitmapN2, 10.0f, this.f6754i0);
            this.X6 = bitmapN3;
            imageView.setImageBitmap(bitmapN3);
            q0.T.o(viewGroup, this.W6, 50, 0.1f);
            q0.T.o(viewGroup, this.V6, 100, 0.3f);
            this.v5.postDelayed(new Runnable() { // from class: p0.J3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6253a.K8(viewGroup, imageView);
                }
            }, 133L);
        }
    }

    private void d8() throws NumberFormatException {
        String string = this.j3.getText().toString();
        String string2 = this.k3.getText().toString();
        if (string.equals("") || string.equals("0")) {
            string = "2";
        } else if (Integer.parseInt(string) > Integer.parseInt("50")) {
            string = "50";
        }
        if (string2.equals("") || string2.equals("0")) {
            string2 = "2";
        } else if (Integer.parseInt(string2) > Integer.parseInt("50")) {
            string2 = "50";
        }
        float fD = C0286o.f5642m.d("USER_PREFS_CUSTOM_ASPECT_RATIO_WIDTH");
        float fD2 = C0286o.f5642m.d("USER_PREFS_CUSTOM_ASPECT_RATIO_HEIGHT");
        float f2 = Float.parseFloat(string);
        float f3 = Float.parseFloat(string2);
        if (f2 == fD && f3 == fD2 && C0286o.f5642m.e("SELECTED_ASPECT_RATIO") == 0) {
            return;
        }
        C0286o.f5642m.k("USER_PREFS_CUSTOM_ASPECT_RATIO_WIDTH", f2);
        C0286o.f5642m.k("USER_PREFS_CUSTOM_ASPECT_RATIO_HEIGHT", f3);
        C0286o.f5642m.l("SELECTED_ASPECT_RATIO", 0);
        qd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean da(View view, MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void db(View view) {
        if (q0.T.f6907a.f7046V && !C0286o.f5642m.b("HAS_SHOWN_RAW_NOTE")) {
            this.B6 = true;
        }
        i8(3);
    }

    private void de() {
        int i2 = q0.T.k0().f5523d;
        if (i2 == 1) {
            if (!C0286o.f5647o0) {
                this.H3.getChildAt(0).setVisibility(0);
                this.H3.getChildAt(1).setVisibility(8);
                return;
            }
            this.H3.getChildAt(0).setVisibility(0);
            this.H3.getChildAt(1).setVisibility(0);
            ((ImageView) this.H3.getChildAt(1)).setImageDrawable(k0().getDrawable(R.drawable.lock_icon));
            if (((TextView) this.H3.getChildAt(0)).getText().toString().contains("K")) {
                ((TextView) this.H3.getChildAt(0)).setText(Html.fromHtml("", 0));
                this.F7 = "";
                return;
            }
            return;
        }
        if (i2 == 6500) {
            int i3 = q0.T.k0().f5524e;
            if (i3 < ((Integer) q0.T.f6907a.f7069e0.getLower()).intValue()) {
                ((Integer) q0.T.f6907a.f7069e0.getLower()).intValue();
            } else if (i3 > ((Integer) q0.T.f6907a.f7069e0.getUpper()).intValue()) {
                ((Integer) q0.T.f6907a.f7069e0.getUpper()).intValue();
            }
            this.H3.getChildAt(0).setVisibility(0);
            this.H3.getChildAt(1).setVisibility(8);
            return;
        }
        this.H3.getChildAt(0).setVisibility(0);
        this.H3.getChildAt(1).setVisibility(0);
        Drawable drawable = i2 != 2 ? i2 != 3 ? i2 != 5 ? i2 != 6 ? null : ((ImageView) this.r1.getChildAt(0)).getDrawable() : ((ImageView) this.q1.getChildAt(0)).getDrawable() : ((ImageView) this.p1.getChildAt(0)).getDrawable() : ((ImageView) this.o1.getChildAt(0)).getDrawable();
        if (drawable != null) {
            ((ImageView) this.H3.getChildAt(1)).setImageDrawable(drawable.mutate().getConstantState().newDrawable());
            ((ImageView) this.H3.getChildAt(1)).setColorFilter(C0286o.f5560B);
        }
    }

    private void e7(SpannableStringBuilder spannableStringBuilder, boolean z2) {
        if (z2) {
            spannableStringBuilder.setSpan(this.J6, 0, 1, 33);
            spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, spannableStringBuilder.length(), 33);
            spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), 2, 4, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.t1), 2, 4, 33);
            spannableStringBuilder.setSpan(new ScaleXSpan(0.4f), 1, 2, 33);
            spannableStringBuilder.setSpan(new ScaleXSpan(0.3f), 4, 5, 33);
            return;
        }
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), 0, 2, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.t1), 0, 2, 33);
        if (spannableStringBuilder.length() > 2) {
            spannableStringBuilder.setSpan(new ScaleXSpan(0.3f), 2, 3, 33);
        }
    }

    private void e8() {
        ed();
        J j2 = this.l7;
        if (j2 == null || !this.f6755j0 || this.f6756k0) {
            return;
        }
        j2.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e9() {
        this.M6 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ea(View view) {
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        G7();
        Rc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void eb(View view) {
        if (q0.T.f6907a.f7046V && !C0286o.f5642m.b("HAS_SHOWN_RAW_NOTE")) {
            this.B6 = true;
        }
        i8(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void ec(View view, ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        view.setScaleX(fFloatValue);
        view.setScaleY(fFloatValue);
    }

    private void ed() {
        FrameLayout[] frameLayoutArr = {this.n2, this.o2, this.p2, this.q2};
        for (int i2 = 0; i2 < 4; i2++) {
            q0.T.L1(frameLayoutArr[i2], this.f6754i0, T.f.UNSET, false);
        }
        q0.T.L1(frameLayoutArr[q0.T.t0(q0.T.k0().f5520a).d()], this.f6754i0, T.f.SET, false);
        ImageView imageView = (ImageView) this.G3.getChildAt(1);
        imageView.setTranslationX(0.0f);
        imageView.setTranslationY(0.0f);
        int i3 = this.C5;
        if (i3 == 0) {
            imageView.setTranslationY(q0.T.y(-11.0f));
        } else if (i3 == 8) {
            imageView.setTranslationY(q0.T.y(11.0f));
        } else {
            imageView.setTranslationX(q0.T.y(11.0f));
        }
        int i4 = A.f6772a[q0.T.t0(q0.T.k0().f5520a).ordinal()];
        if (i4 == 1) {
            imageView.setImageDrawable(k0().getDrawable(R.drawable.flash_off, null));
        } else if (i4 == 2) {
            imageView.setImageDrawable(k0().getDrawable(R.drawable.flash_on, null));
        } else if (i4 == 3) {
            imageView.setImageDrawable(k0().getDrawable(R.drawable.flash_auto, null));
        } else if (i4 == 4) {
            imageView.setImageDrawable(k0().getDrawable(R.drawable.torch, null));
        }
        imageView.setColorFilter(C0286o.f5560B);
    }

    private void f7(SpannableStringBuilder spannableStringBuilder, boolean z2, boolean z3, boolean z4) {
        if (z2) {
            spannableStringBuilder.setSpan(this.J6, 0, 1, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.f5650q), 0, 1, 33);
            spannableStringBuilder.setSpan(new ScaleXSpan(0.4f), 1, 2, 33);
        }
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, spannableStringBuilder.length() - (!z3 ? 1 : 0), 33);
        if (z3) {
            return;
        }
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.t1), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new ScaleXSpan(z4 ? 0.2f : 0.4f), spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 33);
    }

    private void f8() {
        int iE = C0286o.f5642m.e("USER_PREFS_GRID");
        this.v2.setVisibility(8);
        if (iE > 0) {
            this.v2.setVisibility(0);
        }
        if (iE == 0) {
            this.v2.setText(q0(R.string.grid).toUpperCase());
            this.w2.setVisibility(8);
            q0.T.L1(this.u2.getChildAt(0), this.f6754i0, T.f.UNSET, false);
            this.u2.getChildAt(0).setBackground(k0().getDrawable(R.drawable.transparent, null));
        } else {
            this.v2.setText("" + iE);
            this.w2.setVisibility(0);
        }
        this.v2.setBackgroundColor(C0286o.f5650q);
        this.v2.setTextColor(C0286o.f5562C);
        this.v2.invalidate();
        this.w2.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f9() {
        this.M6 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fa(View view) {
        if (C0286o.f5620d0) {
            return;
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        if (this.l7.K0() != null) {
            C0286o.f5626f0 = r4.intValue() / 100.0f;
        } else {
            C0286o.f5626f0 = 0.5f;
        }
        this.N3.setPercent(C0286o.f5626f0);
        I7();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void fb(View view) {
        k8(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void fc(View view, ValueAnimator valueAnimator) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void fd() {
        if (C0286o.f5620d0) {
            q0.T.L1(this.Q3, this.f6754i0, T.f.UNSET, false);
            q0.T.L1(this.R3, this.f6754i0, T.f.SET, false);
        } else {
            q0.T.L1(this.Q3, this.f6754i0, T.f.SET, false);
            q0.T.L1(this.R3, this.f6754i0, T.f.UNSET, false);
        }
        int iE = C0286o.f5642m.e("FOCUS_PEAKING");
        q0.T.Q(new View[]{this.w1, this.x1, this.y1, this.A1, this.z1});
        if (iE > 0) {
            q0.T.L1(this.x1, this.f6754i0, T.f.SET, false);
            if (this.c6) {
                this.y1.setVisibility(0);
            }
        } else {
            q0.T.L1(this.x1, this.f6754i0, T.f.UNSET, false);
            this.y1.setVisibility(8);
        }
        if (!this.l7.g()) {
            q0.T.J(new View[]{this.w1, this.x1, this.y1, this.A1, this.z1});
        }
        String str = iE == 3 ? "MF-A" : "MF";
        if (iE > 1) {
            this.x1.setText(Html.fromHtml(q0(R.string.peak).toUpperCase() + "<small><br>" + str + "</small>"));
            this.x1.setLineSpacing(-2.0f, 1.0f);
        } else {
            this.x1.setText(q0(R.string.peak));
        }
        this.x1.setTypeface(Typeface.MONOSPACE);
    }

    private void g7(SpannableStringBuilder spannableStringBuilder, boolean z2, boolean z3) {
        if (z2) {
            spannableStringBuilder.setSpan(this.J6, 0, 1, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.f5650q), 0, 1, 33);
            spannableStringBuilder.setSpan(new ScaleXSpan(0.4f), 1, 2, 33);
        }
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, spannableStringBuilder.length() - 1, 33);
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.t1), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        if (z3) {
            return;
        }
        spannableStringBuilder.setSpan(new ScaleXSpan(0.4f), spannableStringBuilder.length() - 2, spannableStringBuilder.length() - 1, 33);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g8(AdapterView adapterView, int i2, long j2, boolean z2) {
        s9(adapterView, i2, j2, z2);
        if (j2 == -9999 || j2 == -10000) {
            return;
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g9() {
        this.M6 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ga(View view) {
        int iE = C0286o.f5642m.e("FOCUS_PEAKING") + 1;
        if (iE > 3) {
            iE = 0;
        }
        C0286o.f5642m.l("FOCUS_PEAKING", iE);
        fd();
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void gb(View view) {
        k8(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void gc(View view, ValueAnimator valueAnimator) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    private void gd() {
        this.A1.setBackgroundColor(q0.T.V());
        this.z1.setText("");
        if (C0286o.f5642m.e("FOCUS_PEAKING_COLOR_INDEX") == 4) {
            this.z1.setText("A");
        }
        this.z1.setTypeface(Typeface.MONOSPACE);
    }

    private void ge(String str, boolean z2) {
        boolean z3 = str.equals("0.0") || str.equals("0,0") || str.equals("0");
        if (z2 || !((this.f6756k0 && z3) || this.w5 || this.x5)) {
            if (z3 && this.Y1.getAlpha() == 0.0f && !z2) {
                return;
            }
            this.Y1.setText(str);
            this.Y1.clearAnimation();
            this.Y1.setAlpha(1.0f);
            if (!this.N7 && !this.O7) {
                this.Y1.setVisibility(0);
            }
            if (z3) {
                this.Y1.setText(str);
                this.Y1.animate().alpha(0.0f).setDuration(C0286o.f5602W).setStartDelay(1000L);
            } else {
                this.Y1.setText(str);
                this.Y1.animate().alpha(1.0f).setDuration(C0286o.f5602W).setStartDelay(1000L);
            }
        }
    }

    private void h8() {
        if (!z8() && q0.T.f6907a.f7077i) {
            this.U1.setAlpha(1.0f);
            q0.T.R(this.U1, true);
            this.X3.setEnabled(true);
            this.X3.setAlpha(1.0f);
            return;
        }
        dd(0.5f, false);
        this.U1.setAlpha(0.1f);
        q0.T.R(this.U1, false);
        if (C0286o.f5635i0 != C0286o.b.AUTO) {
            Qc();
            J j2 = this.l7;
            if (j2 != null && this.f6755j0) {
                j2.d();
            }
        }
        this.X3.setEnabled(false);
        this.X3.setAlpha(0.33f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h9() {
        this.s2.setVisibility(4);
        this.s2.setScaleX(1.0f);
        this.s2.setScaleY(1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ha(View view) {
        int iE = C0286o.f5642m.e("FOCUS_PEAKING_COLOR_INDEX") + 1;
        if (iE > 4) {
            iE = 0;
        }
        C0286o.f5642m.l("FOCUS_PEAKING_COLOR_INDEX", iE);
        gd();
        this.l7.x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hb(View view) {
        m8(C0286o.h.DEFAULT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void hc(boolean z2) {
        Ce(false);
        if (z2) {
            this.L4.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hd(final Point point, boolean z2) {
        C0286o.f5632h0 = point;
        if (C0286o.f5620d0) {
            G7();
        }
        this.T1.setTranslationX(point.x - (r0.getWidth() / 2));
        this.T1.setTranslationY(point.y - (r0.getHeight() / 2));
        int i2 = 0;
        this.T1.setVisibility(0);
        C0286o.f5629g0 = true;
        if (z2) {
            this.r2.setScaleX(0.67f);
            this.r2.setScaleY(0.67f);
        }
        this.r2.animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().setDuration(C0286o.f5604X).withLayer();
        if (C0286o.f5620d0) {
            G7();
            this.v5.postDelayed(new Runnable() { // from class: p0.A3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6168a.N9();
                }
            }, 100L);
            i2 = 250;
        }
        this.v5.postDelayed(new Runnable() { // from class: p0.B3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6178a.O9(point);
            }
        }, i2);
    }

    private void he(boolean z2) {
        final boolean z3 = this.t3.getVisibility() == 8;
        if (z3) {
            this.t3.setVisibility(4);
        }
        int i2 = this.C5;
        if (i2 == 0 || i2 == 8) {
            int iMax = Math.max(0, (int) (((this.P3.getHeight() / 5.0f) - this.n2.getHeight()) / 4.0f));
            this.P3.setPadding(0, iMax, 0, iMax);
            if (z2) {
                this.v5.post(new Runnable() { // from class: p0.N4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6285a.Nb(z3);
                    }
                });
                return;
            }
            return;
        }
        int iMax2 = Math.max(0, (int) (((this.P3.getWidth() / 5.0f) - this.n2.getWidth()) / 4.0f));
        this.P3.setPadding(iMax2, 0, iMax2, 0);
        if (z2) {
            this.v5.post(new Runnable() { // from class: p0.O4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6293a.Ob(z3);
                }
            });
        }
    }

    private void i7() {
        if (this.C5 != 1) {
            this.W5 = q0.T.Q0(this.f6754i0).x - (ae() ? this.f6758m0.getWidth() : this.f6758m0.getHeight());
            this.X5 = 0;
        } else {
            this.W5 = 0;
            this.X5 = q0.T.Q0(this.f6754i0).y - (ae() ? this.f6758m0.getHeight() : this.f6758m0.getWidth());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x009e, code lost:
    
        n0.C0286o.y1 = r2.f6949b;
        r6.l7.W0();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void i8(int r7) {
        /*
            r6 = this;
            r0 = 0
            r6.y7(r0)
            boolean r1 = r6.N7
            if (r1 == 0) goto Lbf
            n0.T r1 = n0.C0286o.f5642m
            java.lang.String r2 = "USER_PREFS_IMAGE_FORMAT_MODE"
            int r1 = r1.e(r2)
            r3 = 1
            if (r1 != r7) goto L18
            r6.kd(r3)
            goto Lc2
        L18:
            n0.T r1 = n0.C0286o.f5642m
            int r1 = r1.e(r2)
            boolean r4 = n0.C0286o.f()
            n0.T r5 = n0.C0286o.f5642m
            r5.l(r2, r7)
            r2 = 2
            if (r1 < r2) goto L40
            if (r7 > r3) goto L40
            boolean r7 = n0.C0286o.f()
            if (r7 == 0) goto La7
            q0.f r7 = q0.T.f6907a
            boolean r7 = r7.f7046V
            if (r7 == 0) goto La7
            r7 = -1
            n0.C0286o.f5594S = r7
            java.lang.String r7 = ""
            n0.C0286o.y1 = r7
            goto La7
        L40:
            if (r1 > r3) goto La7
            if (r7 < r2) goto La7
            q0.f r7 = q0.T.f6907a
            boolean r7 = r7.f7046V
            if (r7 == 0) goto La7
            if (r4 == 0) goto La7
            int r7 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r7 < r1) goto La7
            androidx.fragment.app.u r7 = r6.K()     // Catch: java.lang.Exception -> La7
            if (r7 == 0) goto La7
            androidx.fragment.app.u r7 = r6.K()     // Catch: java.lang.Exception -> La7
            java.lang.String r1 = "camera"
            java.lang.Object r7 = r7.getSystemService(r1)     // Catch: java.lang.Exception -> La7
            android.hardware.camera2.CameraManager r7 = (android.hardware.camera2.CameraManager) r7     // Catch: java.lang.Exception -> La7
            java.util.ArrayList r1 = q0.T.X(r7, r0)     // Catch: java.lang.Exception -> La7
            java.lang.String r7 = q0.T.E0(r7)     // Catch: java.lang.Exception -> La7
            if (r7 == 0) goto La7
            q0.f r2 = q0.T.f6907a     // Catch: java.lang.Exception -> La7
            int r2 = r2.f7007B0     // Catch: java.lang.Exception -> La7
            q0.T$j r7 = q0.T.C0(r7, r2)     // Catch: java.lang.Exception -> La7
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Exception -> La7
        L7a:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Exception -> La7
            if (r2 == 0) goto La7
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Exception -> La7
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> La7
            q0.f r3 = q0.T.f6907a     // Catch: java.lang.Exception -> La7
            int r3 = r3.f7007B0     // Catch: java.lang.Exception -> La7
            q0.T$j r2 = q0.T.C0(r2, r3)     // Catch: java.lang.Exception -> La7
            int r3 = r2.f6952e     // Catch: java.lang.Exception -> La7
            int r4 = r7.f6952e     // Catch: java.lang.Exception -> La7
            if (r3 != r4) goto L7a
            java.lang.String r3 = r2.f6949b     // Catch: java.lang.Exception -> La7
            java.lang.String r4 = r7.f6949b     // Catch: java.lang.Exception -> La7
            boolean r3 = r3.equals(r4)     // Catch: java.lang.Exception -> La7
            if (r3 != 0) goto L7a
            java.lang.String r7 = r2.f6949b     // Catch: java.lang.Exception -> La7
            n0.C0286o.y1 = r7     // Catch: java.lang.Exception -> La7
            p0.x5$J r7 = r6.l7     // Catch: java.lang.Exception -> La7
            r7.W0()     // Catch: java.lang.Exception -> La7
        La7:
            n0.T r7 = n0.C0286o.f5642m
            java.lang.String r1 = "LENS_MODE"
            int r7 = r7.e(r1)
            n0.o$f r1 = n0.C0286o.f.MANUAL_ZOOM_SAFE_MODE
            int r1 = r1.d()
            if (r7 != r1) goto Lbb
            r6.Oc(r0, r0)
            goto Lc2
        Lbb:
            r6.Pc()
            goto Lc2
        Lbf:
            r6.Ec()
        Lc2:
            android.view.View r7 = r6.l4
            android.content.Context r1 = r6.f6754i0
            boolean r6 = r6.a()
            q0.T.e2(r7, r1, r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.i8(int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i9(View view, ValueAnimator valueAnimator) {
        view.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void ia(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ib(View view) {
        m8(C0286o.h.REC709);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ic(boolean z2) {
        Ce(false);
        if (z2) {
            this.L4.setVisibility(8);
        }
    }

    private void ie() {
        String str;
        int iD = q0.T.t0(q0.T.k0().f5520a).d();
        StringBuilder sb = new StringBuilder();
        sb.append(q0(R.string.flash_abbrev).toUpperCase());
        sb.append(iD > 0 ? "    " : "   ");
        String string = sb.toString();
        boolean z2 = iD > 0;
        if (string.equals(this.E7)) {
            return;
        }
        if (z2) {
            str = "  " + string;
        } else {
            str = string;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        int i2 = z2 ? 2 : 0;
        if (z2) {
            spannableStringBuilder.setSpan(this.J6, 0, 1, 33);
        }
        spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.q1), i2, spannableStringBuilder.length(), 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(C0286o.t1), i2, q0(R.string.flash_abbrev).length() + i2, 33);
        spannableStringBuilder.setSpan(new ScaleXSpan(0.5f), q0(R.string.flash_abbrev).length() + i2, i2 + q0(R.string.flash_abbrev).length() + 2, 33);
        ((TextView) this.G3.getChildAt(0)).setText(spannableStringBuilder);
        this.E7 = string;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x021a A[PHI: r10 r13
  0x021a: PHI (r10v10 float) = (r10v7 float), (r10v15 float) binds: [B:96:0x024e, B:83:0x0218] A[DONT_GENERATE, DONT_INLINE]
  0x021a: PHI (r13v10 float) = (r13v9 float), (r13v11 float) binds: [B:96:0x024e, B:83:0x0218] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x023b A[PHI: r1 r10
  0x023b: PHI (r1v20 float) = (r1v18 float), (r1v22 float) binds: [B:99:0x0256, B:89:0x0239] A[DONT_GENERATE, DONT_INLINE]
  0x023b: PHI (r10v8 float) = (r10v6 float), (r10v13 float) binds: [B:99:0x0256, B:89:0x0239] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x023d A[PHI: r1
  0x023d: PHI (r1v33 float) = (r1v18 float), (r1v22 float), (r1v37 float), (r1v42 float), (r1v45 float), (r1v63 float) binds: [B:99:0x0256, B:89:0x0239, B:62:0x018b, B:64:0x01a2, B:66:0x01bd, B:57:0x0163] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void j7() {
        /*
            Method dump skipped, instructions count: 655
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.j7():void");
    }

    private void j8(int i2) {
        y7(false);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        if (C0286o.f5642m.e("USER_PREFS_IMAGE_RESOLUTION_REDUCED_MODE") == i2) {
            kd(true);
        } else {
            C0286o.f5642m.l("USER_PREFS_IMAGE_RESOLUTION_REDUCED_MODE", i2);
            v8();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void j9(View view, ValueAnimator valueAnimator) {
        view.setBackgroundColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ja(View view) {
        if (this.s6) {
            this.s6 = false;
        } else {
            k7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jb(View view) {
        m8(C0286o.h.FLAT);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void jc() {
        this.b4.setLayoutTransition(this.v6);
    }

    private void jd() {
    }

    private void je(boolean z2) {
        final boolean z3 = this.M1.getVisibility() == 8;
        if (z3) {
            this.M1.setVisibility(4);
        }
        int i2 = this.C5;
        if (i2 == 0 || i2 == 8) {
            int iMax = Math.max(0, ((FrameLayout) this.Q3.getParent()).getHeight() - this.Q3.getHeight());
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.M3.getLayoutParams();
            int i3 = (-iMax) / 2;
            layoutParams.setMargins(0, i3, 0, i3);
            this.M3.setLayoutParams(layoutParams);
            if (z2) {
                this.v5.post(new Runnable() { // from class: p0.U4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6339a.Pb(z3);
                    }
                });
                return;
            }
            return;
        }
        int iMax2 = Math.max(0, ((FrameLayout) this.Q3.getParent()).getWidth() - this.Q3.getWidth());
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.M3.getLayoutParams();
        int i4 = (-iMax2) / 2;
        layoutParams2.setMargins(i4, 0, i4, 0);
        this.M3.setLayoutParams(layoutParams2);
        if (z2) {
            this.v5.post(new Runnable() { // from class: p0.V4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6346a.Qb(z3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k7() {
        boolean zU;
        int i2;
        if (!this.f6755j0 || this.f6756k0) {
            return;
        }
        int i3 = C0286o.f5574I;
        if (i3 == 1 || i3 == 2) {
            Context context = this.f6754i0;
            String[] strArr = C0286o.f5622e;
            if (context.checkSelfPermission(strArr[0]) != 0) {
                N1(strArr, 1);
                return;
            }
        }
        if (new Date().getTime() - this.Y5.getTime() < this.Z5) {
            return;
        }
        int i4 = C0286o.f5574I;
        if ((i4 == 1 || i4 == 2) && a() && new Date().getTime() - this.Y5.getTime() < this.a6) {
            return;
        }
        this.Y5 = new Date();
        int i5 = C0286o.f5574I;
        if ((i5 != 0 && i5 != 3) || this.N6 <= 0 || A8()) {
            int i6 = C0286o.f5574I;
            if (i6 == 4) {
                if (q0.T.n1() && !E8() && q0.T.v1() && !C0286o.f5642m.b("HAS_SHOWN_TIMELAPSE_LONG_EXPOSURE_WARNING")) {
                    int i7 = q0.T.f6914h[C0286o.f5642m.e("USER_PREFS_TIMELAPSE_INTERVAL_INDEX")];
                    double dS0 = q0.T.S0(q0.T.k0().f5522c) / 1.0E9d;
                    if (dS0 > 0.0d && dS0 * 3.0d > i7) {
                        C0286o.f5642m.i("HAS_SHOWN_TIMELAPSE_LONG_EXPOSURE_WARNING", true);
                        T.m.A2(k0().getString(R.string.note), k0().getString(R.string.timelapse_long_shutter_interval_warning), false).x2(K().G1(), "dialog");
                        return;
                    }
                }
                if (E8()) {
                    Xd();
                }
            } else if (i6 == 1 || i6 == 2) {
                if ((a() && this.l7.Q() < 1048576) || !this.l7.t()) {
                    return;
                } else {
                    Vd();
                }
            }
            if (!a() || this.J5 < 0) {
                zU = this.l7.U();
            }
            this.N6 = q0.T.V0();
            i2 = C0286o.f5574I;
            if (i2 == 1 && i2 != 2 && zU) {
                Z6(this.L1);
                return;
            }
            return;
        }
        if (this.O6) {
            s7();
        } else {
            Uc();
        }
        zU = true;
        this.N6 = q0.T.V0();
        i2 = C0286o.f5574I;
        if (i2 == 1) {
        }
    }

    private void k8(int i2) {
        y7(false);
        if (a()) {
            return;
        }
        if (!this.O7) {
            Fc();
        } else if (C0286o.f5642m.e("VIDEO_FORMAT") == i2) {
            v7();
        } else {
            C0286o.f5642m.l("VIDEO_FORMAT", i2);
            v7();
            J j2 = this.l7;
            if (j2 != null) {
                j2.E0(false, true);
            }
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k9() {
        Nc("CUSTOM_ASPECT_RATIO_TEMP_VIEW_TAG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ka(View view) {
        if (this.l7 != null) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 180.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setInterpolator(new DecelerateInterpolator(1.25f));
            rotateAnimation.setDuration(1000L);
            this.f6749f1.startAnimation(rotateAnimation);
            Oc(true, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kb(View view) {
        m8(C0286o.h.LOG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void kc(boolean z2) {
        if (q0.T.C0(C0286o.y1, q0.T.f6907a.f7007B0) != null) {
            if (q0.T.c1(C0286o.f5639k0, r0.f6952e / q0.T.C0(r0.f6950c, q0.T.f6907a.f7007B0).f6952e)) {
                if (!z2) {
                    this.b4.setLayoutTransition(null);
                    this.v5.post(new Runnable() { // from class: p0.R2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6313a.jc();
                        }
                    });
                }
                this.X1.setVisibility(8);
            }
        }
    }

    private void kd(boolean z2) {
        String str;
        String strI0;
        if (this.N7) {
            sd();
        }
        this.N7 = false;
        TextView[] textViewArr = {this.P2, this.Q2, this.S2, this.T2, this.U2};
        int i2 = C0286o.f5574I;
        if (i2 != 0 && (i2 != 4 || C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") != 0)) {
            for (int i3 = 0; i3 < 5; i3++) {
                textViewArr[i3].setVisibility(8);
            }
            return;
        }
        for (int i4 = 0; i4 < 5; i4++) {
            TextView textView = textViewArr[i4];
            q0.T.L1(textView, this.f6754i0, T.f.UNSET, false);
            GradientDrawable gradientDrawable = (GradientDrawable) k0().getDrawable(R.drawable.onscreenbutton_neutral, null).getConstantState().newDrawable().mutate();
            gradientDrawable.setStroke((int) (C0286o.f5578K * C0286o.f5665x0), C0286o.f5646o);
            textView.setBackground(gradientDrawable);
            if (textView.getClass() == TextView.class) {
                textView.setTypeface(Typeface.MONOSPACE);
            }
        }
        this.P2.setTypeface(Typeface.MONOSPACE);
        TextView textView2 = this.P2;
        if (q0.T.f6907a.f7103v) {
            StringBuilder sb = new StringBuilder();
            String strI02 = "";
            sb.append("");
            sb.append("");
            new SpannableString(sb.toString());
            Size size = q0.T.f6907a.b().f6956i;
            int iE = C0286o.f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE");
            if (iE == 0) {
                textView2 = this.P2;
                strI02 = q0.T.I0(q0.T.l0(false));
                str = "MP JPEG";
            } else if (iE == 1) {
                textView2 = this.Q2;
                strI02 = q0.T.I0(q0.T.l0(false));
                str = "MP HEIC";
            } else if (iE != 2) {
                if (iE == 3) {
                    textView2 = this.T2;
                    strI0 = q0.T.W0(size) != q0.T.W0(q0.T.f6907a.f7036Q) ? q0.T.I0(q0.T.l0(true)) + "+" + q0.T.I0(q0.T.z0(size)) : q0.T.I0(q0.T.l0(true));
                } else if (iE != 4) {
                    str = "";
                } else {
                    textView2 = this.U2;
                    strI0 = q0.T.W0(size) != q0.T.W0(q0.T.f6907a.f7036Q) ? q0.T.I0(q0.T.l0(true)) + "+" + q0.T.I0(q0.T.z0(size)) : q0.T.I0(q0.T.l0(true));
                }
                strI02 = strI0;
                str = "MP RAW+";
            } else {
                textView2 = this.S2;
                strI02 = q0.T.I0(q0.T.l0(true));
                str = "MP RAW";
            }
            SpannableString spannableString = new SpannableString(strI02 + str);
            spannableString.setSpan(new RelativeSizeSpan(0.8f), strI02.length(), strI02.length() + 2, 0);
            textView2.setText(spannableString);
            if (z2) {
                textView2.setAlpha(0.0f);
                textView2.animate().alpha(1.0f).setDuration(C0286o.f5602W);
            }
        } else if (C0286o.f5574I == 0) {
            textView2.setVisibility(0);
            textView2.setText(q0.T.I0(q0.T.l0(false)) + " MP");
            if (z2) {
                textView2.setAlpha(0.0f);
                textView2.animate().alpha(1.0f).setDuration(C0286o.f5602W);
            }
        }
        for (int i5 = 0; i5 < 5; i5++) {
            TextView textView3 = textViewArr[i5];
            if (textView3 == textView2) {
                textView3.setVisibility(0);
            } else {
                textView3.setVisibility(8);
            }
        }
        this.d4.setVisibility(8);
        this.P2.invalidate();
        this.Q2.invalidate();
        this.S2.invalidate();
        this.T2.invalidate();
        this.U2.invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ke() {
        /*
            r6 = this;
            p0.x5$J r0 = r6.l7
            java.lang.Integer r0 = r0.K0()
            java.lang.String r1 = "PF"
            java.lang.String r2 = "AF"
            r3 = 0
            if (r0 == 0) goto L51
            q0.f r4 = q0.T.f6907a
            boolean r4 = r4.f7087n
            if (r4 != 0) goto L14
            goto L51
        L14:
            android.widget.FrameLayout r4 = r6.T1
            int r4 = r4.getVisibility()
            if (r4 != 0) goto L1e
        L1c:
            r2 = r3
            goto L32
        L1e:
            boolean r1 = n0.C0286o.f5620d0
            if (r1 == 0) goto L30
            r0 = 1120403456(0x42c80000, float:100.0)
            float r1 = n0.C0286o.f5626f0
            float r1 = r1 * r0
            int r0 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = "MF"
            r2 = 1
            goto L32
        L30:
            r1 = r2
            goto L1c
        L32:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            if (r2 == 0) goto L3c
            java.lang.String r5 = "  "
            goto L3e
        L3c:
            java.lang.String r5 = ""
        L3e:
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = " "
            r4.append(r1)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            goto L5d
        L51:
            android.widget.FrameLayout r0 = r6.T1
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L5a
            goto L5b
        L5a:
            r1 = r2
        L5b:
            r0 = r1
            r2 = r3
        L5d:
            java.lang.String r1 = r6.I7
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L7a
            android.text.SpannableStringBuilder r1 = new android.text.SpannableStringBuilder
            r1.<init>(r0)
            r6.e7(r1, r2)
            android.widget.FrameLayout r2 = r6.K3
            android.view.View r2 = r2.getChildAt(r3)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r2.setText(r1)
            r6.I7 = r0
        L7a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.ke():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void la(View view) {
        if (this.l7 == null || a() || E8() || A8()) {
            return;
        }
        this.l7.a1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lb(View view) {
        j8(C0286o.e.HIGH.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lc() {
        this.b4.setLayoutTransition(this.v6);
    }

    private void ld(boolean z2) {
        String str;
        for (Button button : this.x6) {
            q0.T.L1(button, this.f6754i0, T.f.UNSET, false);
            String string = button.getText().toString();
            if (!z2) {
                string = string.replace("\nmm", "");
            }
            button.setText(string);
            if ((!z2 && !q0.T.f6907a.f7046V) || (q0.T.f6907a.f7046V && !C0286o.f())) {
                String str2 = q0.T.f6907a.f7056a;
                if (!C0286o.y1.equals("")) {
                    str2 = C0286o.y1;
                }
                T.j jVarC0 = q0.T.C0(str2, q0.T.f6907a.f7007B0);
                if (jVarC0 != null && (str = jVarC0.f6950c) != null) {
                    T.j jVarC02 = q0.T.C0(str, q0.T.f6907a.f7007B0);
                    if (!str.equals(str2) && jVarC0.f6952e == jVarC02.f6952e) {
                        str2 = str;
                    }
                }
                String str3 = (String) button.getTag();
                if (str2.equals(str3)) {
                    this.Q7 = str3;
                    q0.T.L1(button, this.f6754i0, T.f.SET, true);
                    if (!button.getText().toString().contains("mm")) {
                        button.setText(Html.fromHtml(((Object) button.getText()) + "<small><br>mm</small>"));
                    }
                }
            }
            button.setLineSpacing(-9.0f, 1.0f);
            button.setTypeface(Typeface.MONOSPACE);
        }
    }

    private void le(boolean z2) {
        if (q0.T.m1(this.C5)) {
            this.w2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).translationX(this.t7).setDuration(z2 ? C0286o.f5602W : 0L);
            this.w2.setTranslationY(0.0f);
        } else {
            this.w2.setTranslationX(0.0f);
            this.w2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).translationY(this.t7).setDuration(z2 ? C0286o.f5602W : 0L);
        }
        int i2 = q0.T.Q0(this.f6754i0).x;
        int i3 = q0.T.Q0(this.f6754i0).y;
        if (q0.T.m1(this.C5)) {
            i2 -= this.W5;
        } else {
            i3 -= this.X5;
        }
        Rect rectF = q0.T.F(i2, i3, this.C5, false, D8());
        q0.T.l(this.w2, rectF.width(), rectF.height(), z2 ? C0286o.f5602W : 0L);
    }

    private void m8(C0286o.h hVar) {
        y7(false);
        if (this.P7) {
            C0286o.f5642m.l("VIDEO_TONE_CURVE", hVar.d());
            w7();
            J j2 = this.l7;
            if (j2 != null) {
                j2.d();
            }
        } else {
            Gc();
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m9() {
        this.A5 = false;
        this.f6758m0.removeView(this.x7);
        this.x7 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ma(View view) throws Resources.NotFoundException {
        if (this.y5) {
            l9();
        } else {
            Ib();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mb(View view) {
        j8(C0286o.e.MID.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void mc(boolean z2) {
        if (C0286o.f5639k0 == 1.0f) {
            if (!z2) {
                this.b4.setLayoutTransition(null);
                this.v5.post(new Runnable() { // from class: p0.b5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6480a.lc();
                    }
                });
            }
            this.X1.setVisibility(8);
        }
    }

    private void me(boolean z2) {
        final boolean z3 = this.T4.getVisibility() == 8;
        if (z3) {
            this.T4.setVisibility(4);
        }
        int i2 = this.C5;
        if (i2 != 0 && i2 != 8) {
            int iMax = Math.max(0, (int) ((((this.V4.getWidth() / 5.0f) - this.m1.getWidth()) / 2.0f) + 0.5f));
            int iMax2 = Math.max(0, (((this.V4.getHeight() - (this.m1.getWidth() * 2)) - this.l1.getVerticalSpacing()) / 2) - 1);
            this.V4.setPadding(iMax, iMax2, iMax, iMax2);
            this.V4.forceLayout();
            this.l1.setNumColumns(5);
            int iMax3 = (int) Math.max(0.0f, ((this.V4.getWidth() - (iMax * 2)) - (this.m1.getWidth() * 6)) / 5);
            this.l1.setHorizontalSpacing(iMax3);
            this.l1.setVerticalSpacing((int) q0.T.y(8.0f));
            this.l1.setPadding(iMax3, 0, 0, 0);
            if (z2) {
                this.v5.post(new Runnable() { // from class: p0.D4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6201a.Sb(z3);
                    }
                });
                return;
            }
            return;
        }
        int iMax4 = Math.max(0, (((this.V4.getWidth() - (this.m1.getHeight() * 2)) - ((int) q0.T.y(8.0f))) / 2) - 1);
        int iMax5 = Math.max(0, (int) ((((this.V4.getHeight() / 5.0f) - this.m1.getHeight()) / 2.0f) + 0.5f));
        this.V4.setPadding(iMax4, iMax5, iMax4, iMax5);
        this.V4.forceLayout();
        this.l1.setNumColumns(2);
        float fMax = Math.max(0.0f, ((this.V4.getHeight() - (iMax5 * 2)) - (this.m1.getHeight() * 6)) / 5.0f);
        this.l1.setHorizontalSpacing((int) q0.T.y(8.0f));
        int i3 = (int) fMax;
        this.l1.setVerticalSpacing(i3);
        this.l1.setPadding(0, 0, 0, i3);
        if (z2) {
            this.v5.post(new Runnable() { // from class: p0.C4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6191a.Rb(z3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n8(boolean z2) throws Resources.NotFoundException {
        if (this.Q6 == null || this.A5) {
            return;
        }
        Point point = new Point(this.Q6);
        Rect rect = new Rect();
        this.f6725H0.getGlobalVisibleRect(rect);
        point.x += rect.left;
        point.y += rect.top;
        if (this.w5) {
            if (this.Q6 != null) {
                if (q0.T.r1(this.f6765t0, this.f6761p0, new Point(point.x, point.y))) {
                    this.f6765t0.performClick();
                    return;
                } else {
                    w9(false);
                    return;
                }
            }
            return;
        }
        if (this.x5) {
            if (this.Q6 != null) {
                if (q0.T.r1(this.f6766u0, this.f6763r0, new Point(point.x, point.y))) {
                    this.f6766u0.performClick();
                    return;
                } else {
                    C9(false);
                    return;
                }
            }
            return;
        }
        if (this.c6) {
            x7(I.FOCUS, true, false);
            return;
        }
        if (this.d6) {
            x7(I.FLASH, true, false);
            return;
        }
        if (this.e6) {
            x7(I.WHITE_BALANCE, true, false);
            return;
        }
        if (this.f6) {
            x7(I.ISO, true, false);
            return;
        }
        if (this.g6) {
            x7(I.SHUTTER, true, false);
            return;
        }
        if (this.h6) {
            x7(I.VX, true, false);
            return;
        }
        if (this.r6) {
            r8();
            return;
        }
        if (this.N7) {
            kd(true);
            return;
        }
        if (this.O7) {
            v7();
            return;
        }
        if (this.P7) {
            w7();
            return;
        }
        if (this.y5) {
            return;
        }
        if (z2) {
            int iE = C0286o.f5642m.e("LONG_PRESS_SCREEN_MODE");
            if (iE != 1) {
                if (iE == 2) {
                    Xc(false);
                    return;
                }
                if (iE == 3) {
                    k7();
                    return;
                } else {
                    if (iE != 4) {
                        return;
                    }
                    Zd();
                    q0.T.e2(this.l4, this.f6754i0, a(), true);
                    return;
                }
            }
            if (C0286o.f5620d0) {
                final View childAt = this.f6747d1.getChildAt(4);
                if (this.C5 == 0) {
                    childAt = this.f6747d1.getChildAt(0);
                }
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(C0286o.f5650q), 0);
                valueAnimatorOfObject.setDuration(C0286o.f5602W);
                valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p0.a3
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        x5.i9(childAt, valueAnimator);
                    }
                });
                valueAnimatorOfObject.start();
            } else {
                Point point2 = this.Q6;
                if (point2 != null && !C0286o.f5657t0) {
                    hd(u7(point2.x, point2.y, this.T1), true);
                }
            }
            q0.T.e2(this.l4, this.f6754i0, a(), true);
            return;
        }
        int iE2 = C0286o.f5642m.e("TAP_SCREEN_MODE");
        if (iE2 != 1) {
            if (iE2 == 2) {
                Xc(false);
                return;
            } else if (iE2 == 3) {
                k7();
                return;
            } else {
                if (iE2 != 4) {
                    return;
                }
                Zd();
                return;
            }
        }
        if (!C0286o.f5620d0) {
            Point point3 = this.Q6;
            if (point3 == null || C0286o.f5657t0) {
                return;
            }
            hd(u7(point3.x, point3.y, this.T1), true);
            return;
        }
        final View childAt2 = this.f6747d1.getChildAt(4);
        if (this.C5 == 0) {
            childAt2 = this.f6747d1.getChildAt(0);
        }
        ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(C0286o.f5650q), 0);
        valueAnimatorOfObject2.setDuration(C0286o.f5602W);
        valueAnimatorOfObject2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p0.b3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                x5.j9(childAt2, valueAnimator);
            }
        });
        valueAnimatorOfObject2.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n9() {
        Nc("SETTINGS_PANEL_TEMP_VIEW_TAG");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void na(View view) {
        a8(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nb(View view) {
        j8(C0286o.e.ULTRA_LOW.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void nc() {
        this.V3.setLayoutTransition(this.v6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nd() {
        if (q0.T.k0().f5523d != 6500) {
            this.t1.setText("M");
            this.t1.setTextSize(q0.T.C(this.f6754i0.getResources().getDimension(R.dimen.defaultFontSize), this.f6754i0));
            return;
        }
        this.t1.setText(q0.T.k0().f5524e + "K");
        this.t1.setTextSize(q0.T.C(this.f6754i0.getResources().getDimension(R.dimen.defaultButtonFontSizeMedium), this.f6754i0));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void ne(android.hardware.camera2.TotalCaptureResult r10, android.hardware.camera2.CameraCharacteristics r11) {
        /*
            r9 = this;
            n0.a r0 = q0.T.k0()
            android.hardware.camera2.CaptureResult$Key r1 = android.hardware.camera2.CaptureResult.SENSOR_SENSITIVITY
            java.lang.Object r2 = r10.get(r1)
            java.lang.String r3 = "  "
            r4 = 1
            if (r2 == 0) goto La5
            android.hardware.camera2.CaptureResult$Key r2 = android.hardware.camera2.CaptureResult.SENSOR_EXPOSURE_TIME
            java.lang.Object r5 = r10.get(r2)
            if (r5 != 0) goto L19
            goto La5
        L19:
            int r5 = n0.C0286o.f5572H
            if (r5 < r4) goto L37
            int r6 = r0.f5521b
            if (r6 <= 0) goto L37
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r3)
            int r11 = r0.f5521b
            int r11 = q0.T.A0(r11)
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            goto La7
        L37:
            if (r5 <= r4) goto L8f
            int r5 = r0.f5521b
            if (r5 != 0) goto L8f
            int r0 = r0.f5522c
            if (r0 <= 0) goto L8f
            long r5 = q0.T.S0(r0)
            double r5 = (double) r5
            java.lang.Object r0 = r10.get(r2)
            java.lang.Long r0 = (java.lang.Long) r0
            long r7 = r0.longValue()
            double r7 = (double) r7
            double r5 = r5 / r7
            android.hardware.camera2.CameraCharacteristics$Key r0 = android.hardware.camera2.CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE
            java.lang.Object r2 = r11.get(r0)
            android.util.Range r2 = (android.util.Range) r2
            java.lang.Comparable r2 = r2.getLower()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            double r7 = (double) r2
            java.lang.Object r10 = r10.get(r1)
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            double r1 = (double) r10
            double r1 = r1 / r5
            double r1 = java.lang.Math.max(r7, r1)
            java.lang.Object r10 = r11.get(r0)
            android.util.Range r10 = (android.util.Range) r10
            java.lang.Comparable r10 = r10.getUpper()
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            double r10 = (double) r10
            double r10 = java.lang.Math.min(r1, r10)
            java.lang.String r10 = q0.T.x(r10)
            goto La7
        L8f:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r0 = ""
            r11.append(r0)
            java.lang.Object r10 = r10.get(r1)
            r11.append(r10)
            java.lang.String r10 = r11.toString()
            goto La7
        La5:
            java.lang.String r10 = "ISO"
        La7:
            java.lang.String r11 = r9.G7
            boolean r11 = r10.equals(r11)
            if (r11 != 0) goto Lf3
            android.text.SpannableStringBuilder r11 = new android.text.SpannableStringBuilder
            r11.<init>(r10)
            boolean r0 = r10.startsWith(r3)
            r1 = 33
            r2 = 0
            if (r0 == 0) goto Ld8
            android.text.style.ImageSpan r0 = r9.J6
            r11.setSpan(r0, r2, r4, r1)
            android.text.style.ForegroundColorSpan r0 = new android.text.style.ForegroundColorSpan
            int r3 = n0.C0286o.f5650q
            r0.<init>(r3)
            r11.setSpan(r0, r2, r4, r1)
            android.text.style.ScaleXSpan r0 = new android.text.style.ScaleXSpan
            r3 = 1053609165(0x3ecccccd, float:0.4)
            r0.<init>(r3)
            r3 = 2
            r11.setSpan(r0, r4, r3, r1)
        Ld8:
            android.text.style.TypefaceSpan r0 = new android.text.style.TypefaceSpan
            android.graphics.Typeface r3 = n0.C0286o.r1
            r0.<init>(r3)
            int r3 = r11.length()
            r11.setSpan(r0, r2, r3, r1)
            android.widget.FrameLayout r0 = r9.I3
            android.view.View r0 = r0.getChildAt(r2)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setText(r11)
            r9.G7 = r10
        Lf3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.ne(android.hardware.camera2.TotalCaptureResult, android.hardware.camera2.CameraCharacteristics):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o9() {
        this.b4.setLayoutTransition(this.v6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void oa(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void ob(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oc() {
        this.f6758m0.findViewById(R.id.photosButtonPlaceholder).setVisibility(8);
        this.f6758m0.findViewById(R.id.settingsButtonPlaceholder).setVisibility(8);
        this.f6758m0.findViewById(R.id.placeholder1WhenVideoStarts).setVisibility(0);
        this.f6758m0.findViewById(R.id.placeholder2WhenVideoStarts).setVisibility(0);
        ((View) this.f6728K0.getParent()).setVisibility(8);
        ((View) this.l2.getParent()).setVisibility(8);
        this.v5.postDelayed(new Runnable() { // from class: p0.I3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6246a.nc();
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: oe, reason: merged with bridge method [inline-methods] */
    public void Xb() {
        Point pointB1 = q0.T.b1(this.f6744a1, this.f6758m0);
        FrameLayout[] frameLayoutArr = {this.M1, this.t3, this.L4, this.B4};
        FrameLayout[] frameLayoutArr2 = {this.T4, this.W4};
        int i2 = this.C5;
        int i3 = 0;
        if (i2 == 0) {
            for (int i4 = 0; i4 < 4; i4++) {
                FrameLayout frameLayout = frameLayoutArr[i4];
                frameLayout.setTranslationX(pointB1.y - q0.T.y(60.0f));
                frameLayout.setTranslationY(0.0f);
            }
            while (i3 < 2) {
                FrameLayout frameLayout2 = frameLayoutArr2[i3];
                frameLayout2.setTranslationX(pointB1.y - q0.T.y(113.0f));
                frameLayout2.setTranslationY(0.0f);
                i3++;
            }
            return;
        }
        if (i2 == 8) {
            for (int i5 = 0; i5 < 4; i5++) {
                FrameLayout frameLayout3 = frameLayoutArr[i5];
                frameLayout3.setTranslationX(q0.T.y(O7()) + C0286o.f5598U);
                frameLayout3.setTranslationY(0.0f);
            }
            while (i3 < 2) {
                FrameLayout frameLayout4 = frameLayoutArr2[i3];
                frameLayout4.setTranslationX(q0.T.y(O7()) + C0286o.f5598U);
                frameLayout4.setTranslationY(0.0f);
                i3++;
            }
            return;
        }
        for (int i6 = 0; i6 < 4; i6++) {
            FrameLayout frameLayout5 = frameLayoutArr[i6];
            frameLayout5.setTranslationX(0.0f);
            frameLayout5.setTranslationY(pointB1.x - q0.T.y(60.0f));
        }
        while (i3 < 2) {
            FrameLayout frameLayout6 = frameLayoutArr2[i3];
            frameLayout6.setTranslationX(0.0f);
            frameLayout6.setTranslationY(pointB1.x - q0.T.y(113.0f));
            i3++;
        }
    }

    private Boolean p7() {
        return (!q0.T.f6907a.e() || q0.T.f6907a.f7084l0.size() <= 1) ? Boolean.FALSE : (q0.T.f6907a.f7046V && C0286o.f() && !q0.T.f6907a.f7108x0) ? Boolean.FALSE : Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void p9(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pa(View view) {
        if (!this.r6) {
            Md();
        } else if (C0286o.f5642m.e("SELECTED_ASPECT_RATIO") != 0) {
            C0286o.f5642m.l("SELECTED_ASPECT_RATIO", 0);
            qd();
        } else {
            r8();
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pb(View view) {
        Bd(1.0f, true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pc() {
        this.V3.setLayoutTransition(this.v6);
    }

    private void pe(boolean z2) {
        if (q0.T.m1(this.C5)) {
            this.d2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).translationX(this.t7).setDuration(z2 ? C0286o.f5602W : 0L);
            this.d2.setTranslationY(0.0f);
        } else {
            this.d2.setTranslationX(0.0f);
            this.d2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).translationY(this.t7).setDuration(z2 ? C0286o.f5602W : 0L);
        }
        int i2 = q0.T.Q0(this.f6754i0).x;
        int i3 = q0.T.Q0(this.f6754i0).y;
        if (q0.T.m1(this.C5)) {
            i2 -= this.W5;
        } else {
            i3 -= this.X5;
        }
        Rect rectF = q0.T.F(i2, i3, this.C5, false, D8());
        q0.T.l(this.d2, rectF.width() / 3, rectF.height() / 3, z2 ? C0286o.f5602W : 0L);
    }

    private void q8() {
        View[] viewArr = {this.Z1, this.a2, this.b2, this.c2};
        for (int i2 = 0; i2 < 4; i2++) {
            viewArr[i2].setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q9() {
        this.k7.getLayoutParams().width = -1;
        this.k7.getLayoutParams().height = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qa(View view) {
        if (this.r6) {
            Nd();
        } else {
            Md();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qb(View view) {
        dd(0.5f, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void qc() {
        this.f6758m0.findViewById(R.id.photosButtonPlaceholder).setVisibility(0);
        this.f6758m0.findViewById(R.id.settingsButtonPlaceholder).setVisibility(0);
        this.f6758m0.findViewById(R.id.placeholder1WhenVideoStarts).setVisibility(8);
        this.f6758m0.findViewById(R.id.placeholder2WhenVideoStarts).setVisibility(8);
        ((View) this.f6728K0.getParent()).setVisibility(0);
        ((View) this.l2.getParent()).setVisibility(0);
        this.v5.postDelayed(new Runnable() { // from class: p0.a4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6383a.pc();
            }
        }, 500L);
    }

    private void qd() {
        if (this.l7 != null) {
            Pc();
        }
    }

    private void qe(final boolean z2) {
        Point pointQ0 = q0.T.Q0(this.f6754i0);
        float fM7 = M7();
        float f2 = (this.d6 || this.c6 || this.e6 || this.h6) ? 60.0f : (this.f6 || this.g6) ? 113.0f : 0.0f;
        if (this.L6) {
            f2 += 48.0f;
        }
        Point pointB1 = q0.T.b1(this.f6728K0, this.f6758m0);
        Point pointB12 = q0.T.b1(this.l2, this.f6758m0);
        this.B2.setOrientation(this.C5);
        float fJ0 = q0.T.j0(D8());
        if (Z7() == null) {
            return;
        }
        int i2 = this.C5;
        if (i2 == 0) {
            int i3 = pointB12.x;
            final int height = (pointQ0.y - pointB1.x) - this.f6728K0.getHeight();
            float height2 = (((this.t7 + this.E6) + (pointQ0.x / 2.0f)) - (((ae() ? r9.getHeight() : r9.getWidth()) * fJ0) / 2.0f)) - (this.W5 / 2);
            float width = this.f6728K0.getWidth() + this.E6;
            final float fY = (((-((int) q0.T.y(O7()))) - ((int) C0286o.f5598U)) - ((int) this.E6)) - q0.T.y(f2);
            this.B2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX((height2 > width ? height2 : width) + fM7);
            this.B2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY(-height);
            this.v5.post(new Runnable() { // from class: p0.j4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6540a.Tb(z2, fY, height);
                }
            });
            this.u1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX((((this.u1.getPaddingRight() + fY) + (this.u1.getWidth() / 2)) - (this.u1.getHeight() / 2)) + ((FrameLayout.LayoutParams) this.v1.getLayoutParams()).rightMargin);
            this.u1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY((-((this.u1.getHeight() / 2) - (this.u1.getWidth() / 2))) + ((((FrameLayout) this.s1.getParent()).getHeight() - this.u1.getWidth()) / 2));
            float paddingRight = (((this.w1.getPaddingRight() + fY) + (this.y1.getWidth() / 2)) - (this.y1.getHeight() / 2)) + ((FrameLayout.LayoutParams) this.x1.getLayoutParams()).rightMargin;
            this.w1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX((((this.w1.getPaddingRight() + fY) + (this.w1.getWidth() / 2)) - (this.w1.getHeight() / 2)) + ((FrameLayout.LayoutParams) this.x1.getLayoutParams()).rightMargin);
            this.w1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY((-((this.w1.getHeight() / 2) - (this.w1.getWidth() / 2))) + ((((FrameLayout) this.R3.getParent()).getHeight() - this.w1.getWidth()) / 2));
            this.y1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(paddingRight);
            this.y1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY(r4 + this.y1.getWidth());
            this.v5.post(new Runnable() { // from class: p0.k4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6549a.Ub(z2, fY);
                }
            });
            this.C2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(((fY + (this.C2.getWidth() / 2)) - (this.C2.getHeight() / 2)) - C0286o.f5578K);
            this.C2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY(0.0f);
            ViewPropertyAnimator duration = this.c4.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L);
            if (height2 <= width) {
                height2 = width;
            }
            duration.translationX(height2 + fM7);
            this.c4.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY(i3);
            return;
        }
        if (i2 != 8) {
            int i4 = pointB1.y;
            float width2 = (((this.t7 + this.E6) + (pointQ0.y / 2.0f)) - (((ae() ? r9.getWidth() : r9.getHeight()) * fJ0) / 2.0f)) - (this.X5 / 2);
            float height3 = this.f6728K0.getHeight() + this.E6;
            float fY2 = (((-((int) q0.T.y(O7()))) - ((int) C0286o.f5598U)) - ((int) this.E6)) - q0.T.y(f2);
            float f3 = i4;
            this.B2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(f3).translationY(fY2);
            this.m3.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX((-((q0.T.Q0(this.f6754i0).x - pointB12.y) - this.l2.getWidth())) + this.m3.getPaddingBottom()).translationY(this.m3.getPaddingBottom() + fY2);
            this.u1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(-((((FrameLayout) this.s1.getParent()).getWidth() - this.u1.getWidth()) / 2)).translationY(this.u1.getPaddingBottom() + fY2 + ((FrameLayout.LayoutParams) this.v1.getLayoutParams()).bottomMargin);
            this.w1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(-((((FrameLayout) this.R3.getParent()).getWidth() - this.w1.getWidth()) / 2)).translationY(this.w1.getPaddingBottom() + fY2 + ((FrameLayout.LayoutParams) this.x1.getLayoutParams()).bottomMargin);
            this.y1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX((r4 - this.w1.getWidth()) + ((FrameLayout.LayoutParams) this.z1.getLayoutParams()).rightMargin).translationY(this.w1.getPaddingBottom() + fY2 + ((FrameLayout.LayoutParams) this.x1.getLayoutParams()).bottomMargin);
            this.x4.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(0.0f).translationY(this.x4.getPaddingBottom() + fY2 + ((FrameLayout.LayoutParams) this.y4.getLayoutParams()).bottomMargin);
            this.C2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(0.0f).translationY(fY2 - C0286o.f5578K);
            ViewPropertyAnimator viewPropertyAnimatorTranslationX = this.c4.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(f3);
            if (width2 <= height3) {
                width2 = height3;
            }
            viewPropertyAnimatorTranslationX.translationY(width2 + fM7);
            return;
        }
        int i5 = pointB1.x;
        final int height4 = (pointQ0.y - pointB12.x) - this.l2.getHeight();
        float height5 = ((((this.t7 - this.E6) + (pointQ0.x / 2.0f)) + (((ae() ? r9.getHeight() : r9.getWidth()) * fJ0) / 2.0f)) + (this.W5 / 2)) - pointQ0.x;
        float f4 = (-this.f6728K0.getWidth()) - this.E6;
        final float f5 = -(q0.T.Q0(this.f6754i0).x - ((((((int) q0.T.y(O7())) + ((int) C0286o.f5598U)) + ((int) this.E6)) + q0.T.y(f2)) + this.W5));
        this.B2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX((height5 < f4 ? height5 : f4) - fM7);
        this.B2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY(-height4);
        this.v5.post(new Runnable() { // from class: p0.l4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6555a.Vb(z2, f5, height4);
            }
        });
        this.u1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(((((this.u1.getWidth() + f5) - this.u1.getPaddingBottom()) - (this.u1.getWidth() / 2)) + (this.u1.getHeight() / 2)) - ((FrameLayout.LayoutParams) this.v1.getLayoutParams()).leftMargin);
        this.u1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY(((this.u1.getHeight() / 2) - (this.u1.getWidth() / 2)) - ((((FrameLayout) this.s1.getParent()).getHeight() - this.u1.getWidth()) / 2));
        float width3 = ((((this.y1.getWidth() + f5) - this.w1.getPaddingBottom()) - (this.y1.getWidth() / 2)) + (this.y1.getHeight() / 2)) - ((FrameLayout.LayoutParams) this.x1.getLayoutParams()).leftMargin;
        this.w1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(((((this.w1.getWidth() + f5) - this.w1.getPaddingBottom()) - (this.w1.getWidth() / 2)) + (this.w1.getHeight() / 2)) - ((FrameLayout.LayoutParams) this.x1.getLayoutParams()).leftMargin);
        this.w1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY(((this.w1.getHeight() / 2) - (this.w1.getWidth() / 2)) - ((((FrameLayout) this.R3.getParent()).getHeight() - this.w1.getWidth()) / 2));
        this.y1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(width3);
        this.y1.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationY(r8 - this.y1.getWidth());
        this.v5.post(new Runnable() { // from class: p0.m4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6564a.Wb(z2, f5);
            }
        });
        this.C2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L).translationX(f5 + (this.C2.getWidth() / 2) + (this.C2.getHeight() / 2) + C0286o.f5578K).translationY(0.0f);
        ViewPropertyAnimator duration2 = this.c4.animate().setInterpolator(new DecelerateInterpolator(1.25f)).setDuration(z2 ? C0286o.f5602W : 0L);
        if (height5 >= f4) {
            height5 = f4;
        }
        duration2.translationX(height5 - fM7).translationY(i5);
    }

    private void r7() {
        this.S7 = true;
    }

    private void r8() {
        View[] viewArr = {this.Z1, this.a2, this.b2, this.c2};
        if (!this.r6 && viewArr[C0286o.f5642m.e("SELECTED_ASPECT_RATIO")].getVisibility() == 0) {
            ((FrameLayout) viewArr[C0286o.f5642m.e("SELECTED_ASPECT_RATIO")]).getChildAt(0).setBackground(null);
            return;
        }
        this.r6 = false;
        this.u2.setVisibility(0);
        this.X3.setVisibility(0);
        for (int i2 = 0; i2 < 4; i2++) {
            viewArr[i2].setVisibility(8);
        }
        viewArr[C0286o.f5642m.e("SELECTED_ASPECT_RATIO")].setVisibility(0);
        ((FrameLayout) viewArr[C0286o.f5642m.e("SELECTED_ASPECT_RATIO")]).getChildAt(0).setBackground(null);
        for (int i3 = 0; i3 < 4; i3++) {
            viewArr[i3].invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r9() {
        androidx.fragment.app.J jP = P();
        if (jP.m0("ViewfinderFragmentTag") == null) {
            jP.r().c(R.id.viewfinder, new C0389b0(), "ViewfinderFragmentTag").g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ra(View view) {
        if (!this.r6) {
            Md();
        } else if (C0286o.f5642m.e("SELECTED_ASPECT_RATIO") != 1) {
            C0286o.f5642m.l("SELECTED_ASPECT_RATIO", 1);
            qd();
        } else {
            r8();
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void rb(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void rc(boolean z2) throws Resources.NotFoundException {
        this.E2.setText("00:00:00");
        this.e5.setProgress(0.0f);
        this.g5.setProgress(0.0f);
        int i2 = this.J5;
        if (i2 < 0 || z2) {
            return;
        }
        o(i2);
        this.J5 = -1;
        if (C0286o.f5574I == 3) {
            tc();
        } else {
            sc();
        }
    }

    private void rd(int i2, int i3, boolean z2) throws Resources.NotFoundException {
        boolean z3;
        C0272a c0272aG0 = q0.T.g0(C0286o.f5572H);
        c0272aG0.f5523d = i2;
        int iP7 = P7(c0272aG0);
        if (C0286o.f5572H == iP7 || this.w7 || this.w5) {
            z3 = false;
        } else {
            C0286o.f5572H = iP7;
            z3 = true;
        }
        q0.T.P1(C0286o.f5572H, c0272aG0);
        this.l7.d();
        if (z3 && !this.w5 && i3 != -9999) {
            Zc(iP7, z2);
        }
        if (i3 != -9999) {
            Ad();
        }
        if (C0286o.f5591Q0 == null || q0.T.f6907a.f7059b == null) {
            return;
        }
        ue(C0286o.f5591Q0, q0.T.f6907a.f7059b, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s7() {
        Timer timer = this.P6;
        if (timer != null) {
            timer.cancel();
        }
        this.P6 = new Timer();
        Handler handler = this.v5;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: p0.f3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6507a.V8();
                }
            }, 500L);
        }
        AbstractActivityC0157u abstractActivityC0157uK = K();
        if (abstractActivityC0157uK != null) {
            abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.h3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6520a.W8();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void s8() throws NumberFormatException {
        this.z5 = false;
        this.i3.setVisibility(8);
        this.h3.setVisibility(8);
        InputMethodManager inputMethodManager = (InputMethodManager) this.f6754i0.getSystemService("input_method");
        inputMethodManager.hideSoftInputFromWindow(this.j3.getWindowToken(), 0);
        inputMethodManager.hideSoftInputFromWindow(this.k3.getWindowToken(), 0);
        View viewFindViewWithTag = this.f6758m0.findViewWithTag("CUSTOM_ASPECT_RATIO_TEMP_VIEW_TAG");
        if (viewFindViewWithTag != null) {
            viewFindViewWithTag.clearAnimation();
            viewFindViewWithTag.animate().alpha(0.0f).setDuration(C0286o.f5606Y).withLayer().withEndAction(new Runnable() { // from class: p0.R3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6314a.k9();
                }
            });
        }
        d8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sa(View view) {
        if (!this.r6) {
            Md();
        } else if (C0286o.f5642m.e("SELECTED_ASPECT_RATIO") != 2) {
            C0286o.f5642m.l("SELECTED_ASPECT_RATIO", 2);
            qd();
        } else {
            r8();
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void sb(View view) {
        q7();
    }

    private void sd() {
        View[] viewArr = {this.X1, this.Y1};
        boolean z2 = false;
        for (int i2 = 0; i2 < 2; i2++) {
            View view = viewArr[i2];
            if (view.getVisibility() != 0 && view.getAlpha() > 0.0f) {
                z2 = true;
            }
        }
        if (z2) {
            this.b4.setLayoutTransition(null);
            for (int i3 = 0; i3 < 2; i3++) {
                View view2 = viewArr[i3];
                if (view2.getVisibility() != 0) {
                    view2.setVisibility(0);
                }
            }
            this.v5.post(new Runnable() { // from class: p0.d4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6493a.Q9();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0e33 A[PHI: r4
  0x0e33: PHI (r4v180 int) = (r4v179 int), (r4v182 int) binds: [B:229:0x0e31, B:223:0x0e21] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0e8e  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0eca  */
    /* JADX WARN: Removed duplicated region for block: B:331:? A[RETURN, SYNTHETIC] */
    /* renamed from: se, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V9() {
        /*
            Method dump skipped, instructions count: 3845
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.V9():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t9(q0.D d2, int i2, AdapterView adapterView) {
        d2.f6883d = i2;
        d2.notifyDataSetChanged();
        if (adapterView.getParent() == null || adapterView.getParent().getParent() == null) {
            return;
        }
        ((View) adapterView.getParent().getParent()).requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ta(View view) {
        if (!this.r6) {
            Md();
        } else if (C0286o.f5642m.e("SELECTED_ASPECT_RATIO") != 3) {
            C0286o.f5642m.l("SELECTED_ASPECT_RATIO", 3);
            qd();
        } else {
            r8();
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void tb(View view) {
        this.l7.V();
        if (C0286o.f5589P0) {
            q0.T.L1(this.Z4, this.f6754i0, T.f.SET, false);
        } else {
            q0.T.L1(this.Z4, this.f6754i0, T.f.UNSET, false);
        }
    }

    private void td() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: te, reason: merged with bridge method [inline-methods] */
    public void xb() {
        int iY = (int) q0.T.y(10.0f);
        Point pointB1 = q0.T.b1(this.Z1, this.f6758m0);
        int i2 = this.C5;
        if (i2 == 0) {
            this.i3.setTranslationX(q0.T.y(46.0f) + iY);
            this.h3.setTranslationX((pointB1.y + (this.Z1.getWidth() / 2)) - (this.h3.getWidth() / 2));
            this.i3.setTranslationY((pointB1.x + (this.Z1.getHeight() / 2)) - (this.i3.getHeight() / 2));
            this.h3.setTranslationY((pointB1.x + (this.Z1.getHeight() / 2)) - (this.h3.getHeight() / 2));
            return;
        }
        if (i2 == 8) {
            this.i3.setTranslationX((pointB1.y - iY) - r2.getWidth());
            this.h3.setTranslationX((pointB1.y + (this.Z1.getWidth() / 2)) - (this.h3.getWidth() / 2));
            this.i3.setTranslationY((pointB1.x + (this.Z1.getHeight() / 2)) - (this.i3.getHeight() / 2));
            this.h3.setTranslationY((pointB1.x + (this.Z1.getHeight() / 2)) - (this.h3.getHeight() / 2));
            return;
        }
        this.i3.setTranslationY(q0.T.y(46.0f) + iY);
        this.h3.setTranslationY((pointB1.x + (this.Z1.getHeight() / 2)) - (this.h3.getHeight() / 2));
        Point pointB12 = q0.T.b1(this.Z1.getChildAt(0), this.f6758m0);
        this.i3.setTranslationX((pointB12.y + (this.Z1.getChildAt(0).getWidth() / 2)) - (this.i3.getWidth() / 2));
        this.h3.setTranslationX((pointB12.y + (this.Z1.getChildAt(0).getWidth() / 2)) - (this.h3.getWidth() / 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Point u7(int i2, int i3, View view) {
        int[] iArr = new int[2];
        this.f6725H0.getLocationInWindow(iArr);
        C0631b c0631bF = B.L.q(this.f6758m0).f(Z.m.d() | Z.m.a());
        int i4 = this.C5;
        if (i4 == 0) {
            iArr[0] = iArr[0] - c0631bF.f7426a;
        } else if (i4 == 8) {
            int i5 = c0631bF.f7428c;
            if (i5 <= 0 || c0631bF.f7426a != 0) {
                iArr[0] = iArr[0] - i5;
            }
        } else {
            iArr[1] = iArr[1] - c0631bF.f7427b;
        }
        if (iArr[0] > i2 - (view.getWidth() / 2)) {
            i2 = iArr[0] + (view.getWidth() / 2);
        }
        if (iArr[0] + this.f6725H0.getWidth() < (view.getWidth() / 2) + i2) {
            i2 = (iArr[0] + this.f6725H0.getWidth()) - (view.getWidth() / 2);
        }
        if (iArr[1] > i3 - (view.getHeight() / 2)) {
            i3 = iArr[1] + (view.getHeight() / 2);
        }
        if (iArr[1] + this.f6725H0.getHeight() < (view.getHeight() / 2) + i3) {
            i3 = (iArr[1] + this.f6725H0.getHeight()) - (view.getHeight() / 2);
        }
        return new Point(i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void u9(q0.C c2, int i2, AdapterView adapterView) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ua(View view) {
        C0272a c0272aG0 = q0.T.g0(C0286o.f5572H);
        c0272aG0.f5520a = T.h.FLASH_OFF.d();
        q0.T.P1(C0286o.f5572H, c0272aG0);
        e8();
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ub(View view) {
        K().onBackPressed();
    }

    private void ud() {
        this.M2.setVisibility(0);
        this.N2.setVisibility(0);
        View[] viewArr = {this.f6729L0, this.f6730M0, this.f6731N0, this.f6732O0, this.f6733P0};
        for (int i2 = 0; i2 < 5; i2++) {
            View view = viewArr[i2];
            q0.T.L1(view, this.f6754i0, T.f.UNSET, false);
            Drawable background = view.getBackground();
            if (background != null && background.getClass() == GradientDrawable.class) {
                ((GradientDrawable) background).setColor(C0286o.f5654s);
            }
        }
        int i3 = C0286o.f5574I;
        if (i3 != 0 && i3 != 3) {
            this.M2.setVisibility(8);
            this.N2.setVisibility(8);
            return;
        }
        this.N2.setText("" + q0.T.V0());
        int iE = C0286o.f5642m.e("USER_PREFS_TIMER_INDEX");
        if (iE == 0) {
            q0.T.L1(this.f6729L0, this.f6754i0, T.f.SET, false);
            this.M2.setVisibility(8);
            this.N2.setVisibility(8);
        } else {
            if (iE == 1) {
                q0.T.L1(this.f6730M0, this.f6754i0, T.f.SET, false);
                return;
            }
            if (iE == 2) {
                q0.T.L1(this.f6731N0, this.f6754i0, T.f.SET, false);
            } else if (iE == 3) {
                q0.T.L1(this.f6732O0, this.f6754i0, T.f.SET, false);
            } else {
                if (iE != 4) {
                    return;
                }
                q0.T.L1(this.f6733P0, this.f6754i0, T.f.SET, false);
            }
        }
    }

    private void v7() {
        if (this.O7) {
            sd();
        }
        this.O7 = false;
        TextView[] textViewArr = {this.V2, this.W2};
        for (int i2 = 0; i2 < 2; i2++) {
            TextView textView = textViewArr[i2];
            q0.T.L1(textView, this.f6754i0, T.f.UNSET, false);
            GradientDrawable gradientDrawable = (GradientDrawable) k0().getDrawable(R.drawable.onscreenbutton_neutral, null).getConstantState().newDrawable().mutate();
            gradientDrawable.setStroke((int) (C0286o.f5578K * C0286o.f5665x0), C0286o.f5646o);
            textView.setBackground(gradientDrawable);
            if (textView.getClass() == TextView.class) {
                textView.setTypeface(Typeface.MONOSPACE);
            }
        }
        int i3 = C0286o.f5574I;
        if (i3 == 1 || i3 == 2 || (i3 == 4 && C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1)) {
            int iE = C0286o.f5642m.e("VIDEO_FORMAT");
            if (iE == 0) {
                this.V2.setVisibility(0);
                this.W2.setVisibility(8);
            } else if (iE == 1) {
                this.V2.setVisibility(8);
                this.W2.setVisibility(0);
            }
        } else {
            this.V2.setVisibility(8);
            this.W2.setVisibility(8);
        }
        this.V2.invalidate();
        this.W2.invalidate();
    }

    private void v8() {
        Pc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v9() {
        if (this.e6) {
            this.C2.setSelected(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void va(View view) {
        C0272a c0272aG0 = q0.T.g0(C0286o.f5572H);
        c0272aG0.f5520a = T.h.FLASH_ON.d();
        q0.T.P1(C0286o.f5572H, c0272aG0);
        e8();
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: vd, reason: merged with bridge method [inline-methods] */
    public void R9() {
        Context context = this.f6754i0;
        if (context == null) {
            this.v5.postDelayed(new Runnable() { // from class: p0.W4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6353a.R9();
                }
            }, 250L);
            return;
        }
        boolean z2 = context.getResources().getConfiguration().orientation == 1;
        if (C0286o.f5596T) {
            return;
        }
        if (z2) {
            C0286o.f5596T = true;
        }
        float fC = q0.T.C(q0.T.H0(this.f6754i0), this.f6754i0);
        if (fC > 0.0f) {
            U7 = Math.max(3, 48 - ((int) fC));
        } else {
            Point pointA0 = q0.T.a0(this.f6754i0);
            int i2 = pointA0.x;
            int i3 = pointA0.y;
            if (i2 > i3 && i2 / i3 > 1.88f) {
                U7 = 48;
            } else if (i3 > i2 && i3 / i2 > 1.88f) {
                U7 = 48;
            }
        }
        C0286o.f5598U = q0.T.y(U7 + fC);
        C0286o.f5600V = q0.T.y(fC);
    }

    private void ve() {
        q0.T.L1(this.e4, this.f6754i0, T.f.SET_INVERSE, false);
        int iE = C0286o.f5642m.e("RESUME_SETTINGS");
        if (iE == 0) {
            this.g4.setText(q0(R.string.auto).toUpperCase());
        } else if (iE == 1) {
            this.g4.setText(q0(R.string.on).toUpperCase());
        } else if (iE != 2) {
            this.g4.setText(q0(R.string.auto).toUpperCase());
        } else {
            this.g4.setText(q0(R.string.off).toUpperCase());
            q0.T.L1(this.e4, this.f6754i0, T.f.UNSET_INVERSE, false);
        }
        TextView textView = this.g4;
        Typeface typeface = Typeface.MONOSPACE;
        textView.setTypeface(typeface);
        this.f4.setTypeface(typeface);
    }

    private void w7() {
        int i2;
        if (this.P7) {
            sd();
        } else {
            this.k5.setLayoutTransition(null);
            this.v5.post(new Runnable() { // from class: p0.z4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6837a.X8();
                }
            });
        }
        this.P7 = false;
        LinearLayout[] linearLayoutArr = {this.l5, this.m5, this.n5, this.o5};
        for (int i3 = 0; i3 < 4; i3++) {
            LinearLayout linearLayout = linearLayoutArr[i3];
            q0.T.L1(linearLayout, this.f6754i0, T.f.UNSET, false);
            GradientDrawable gradientDrawable = (GradientDrawable) k0().getDrawable(R.drawable.onscreenbutton_neutral, null).getConstantState().newDrawable().mutate();
            gradientDrawable.setStroke((int) (C0286o.f5578K * C0286o.f5665x0), C0286o.f5646o);
            linearLayout.setBackground(gradientDrawable);
            ((TextView) linearLayout.getChildAt(1)).setTypeface(Typeface.MONOSPACE);
        }
        for (int i4 = 0; i4 < 4; i4++) {
            LinearLayout linearLayout2 = linearLayoutArr[i4];
            if (linearLayout2 != linearLayoutArr[C0286o.f5642m.e("VIDEO_TONE_CURVE")] || ((i2 = C0286o.f5574I) != 1 && i2 != 2 && !q0.T.w1())) {
                linearLayout2.setVisibility(8);
            } else if (linearLayoutArr[C0286o.f5642m.e("VIDEO_TONE_CURVE")].getVisibility() != 0) {
                linearLayoutArr[C0286o.f5642m.e("VIDEO_TONE_CURVE")].setVisibility(0);
            }
        }
        for (int i5 = 0; i5 < 4; i5++) {
            linearLayoutArr[i5].invalidate();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wa(View view) {
        C0272a c0272aG0 = q0.T.g0(C0286o.f5572H);
        c0272aG0.f5520a = T.h.FLASH_AUTO.d();
        q0.T.P1(C0286o.f5572H, c0272aG0);
        e8();
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void wb() {
        this.c4.setLayoutTransition(this.v6);
        this.b4.setLayoutTransition(this.v6);
        this.d4.setLayoutTransition(this.v6);
        this.V3.setLayoutTransition(this.v6);
        this.k5.setLayoutTransition(this.v6);
    }

    private void we(boolean z2) {
        final boolean z3 = this.W4.getVisibility() == 8;
        if (z3) {
            this.W4.setVisibility(4);
        }
        int i2 = this.C5;
        if (i2 != 0 && i2 != 8) {
            int iMax = Math.max(0, (int) ((((this.Y4.getWidth() / 5.0f) - this.C1.getWidth()) / 2.0f) + 0.5f));
            int iMax2 = Math.max(0, (((this.Y4.getHeight() - (this.C1.getWidth() * 2)) - this.B1.getVerticalSpacing()) / 2) - 1);
            this.Y4.setPadding(iMax, iMax2, iMax, iMax2);
            this.Y4.forceLayout();
            this.B1.setNumColumns(5);
            int iMax3 = (int) Math.max(0.0f, ((this.Y4.getWidth() - (iMax * 2)) - (this.C1.getWidth() * 6)) / 5);
            this.B1.setHorizontalSpacing(iMax3);
            this.B1.setVerticalSpacing((int) q0.T.y(8.0f));
            this.B1.setPadding(iMax3, 0, 0, 0);
            if (z2) {
                this.v5.post(new Runnable() { // from class: p0.B4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6180a.bc(z3);
                    }
                });
                return;
            }
            return;
        }
        int iMax4 = Math.max(0, (((this.Y4.getWidth() - (this.C1.getHeight() * 2)) - ((int) q0.T.y(8.0f))) / 2) - 1);
        int iMax5 = Math.max(0, (int) ((((this.Y4.getHeight() / 5.0f) - this.C1.getHeight()) / 2.0f) + 0.5f));
        this.Y4.setPadding(iMax4, iMax5, iMax4, iMax5);
        this.Y4.forceLayout();
        this.B1.setNumColumns(2);
        float fMax = Math.max(0.0f, ((this.Y4.getHeight() - (iMax5 * 2)) - (this.C1.getHeight() * 6)) / 5.0f);
        this.B1.setHorizontalSpacing((int) q0.T.y(8.0f));
        int i3 = (int) fMax;
        this.B1.setVerticalSpacing(i3);
        this.B1.setPadding(0, 0, 0, i3);
        if (z2) {
            this.v5.post(new Runnable() { // from class: p0.A4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6169a.ac(z3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x7(final p0.x5.I r8, boolean r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.x7(p0.x5$I, boolean, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean x8() {
        try {
            Iterator<MicrophoneInfo> it = ((AudioManager) K().getSystemService("audio")).getMicrophones().iterator();
            while (it.hasNext()) {
                int type = it.next().getType();
                if (type == 7 || type == 26) {
                    return true;
                }
            }
            return false;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x9() {
        this.f6765t0.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void xa(View view) {
        C0272a c0272aG0 = q0.T.g0(C0286o.f5572H);
        c0272aG0.f5520a = T.h.FLASH_TORCH.d();
        q0.T.P1(C0286o.f5572H, c0272aG0);
        e8();
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void xe(android.hardware.camera2.TotalCaptureResult r10, android.hardware.camera2.CameraCharacteristics r11) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.xe(android.hardware.camera2.TotalCaptureResult, android.hardware.camera2.CameraCharacteristics):void");
    }

    private boolean y7(boolean z2) {
        if (this.c6) {
            x7(I.FOCUS, z2, false);
            return true;
        }
        if (this.d6) {
            x7(I.FLASH, z2, false);
            return true;
        }
        if (this.e6) {
            x7(I.WHITE_BALANCE, z2, false);
            return true;
        }
        if (this.f6) {
            x7(I.ISO, z2, false);
            return true;
        }
        if (this.g6) {
            x7(I.SHUTTER, z2, false);
            return true;
        }
        if (!this.h6) {
            return false;
        }
        x7(I.VX, z2, false);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean y8() {
        String str;
        try {
            String str2 = "";
            boolean z2 = false;
            for (MicrophoneInfo microphoneInfo : ((AudioManager) K().getSystemService("audio")).getMicrophones()) {
                int type = microphoneInfo.getType();
                if (type != 3 && type != 4 && type != 5 && type != 6) {
                    if (type != 11 && type != 12) {
                        if (type == 15) {
                            str = str2 + "BUILT IN";
                        } else if (type != 19) {
                            if (type != 22) {
                                if (type != 25) {
                                    str = str2 + "UNKNOWN";
                                }
                            }
                        }
                        str2 = str + ": " + microphoneInfo.getType() + "\n" + microphoneInfo.getDescription() + "\n------\n";
                    }
                    str = str2 + "USB";
                    z2 = true;
                    str2 = str + ": " + microphoneInfo.getType() + "\n" + microphoneInfo.getDescription() + "\n------\n";
                }
                str = str2 + "LINE-IN";
                z2 = true;
                str2 = str + ": " + microphoneInfo.getType() + "\n" + microphoneInfo.getDescription() + "\n------\n";
            }
            return z2;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void ya(View view) {
        T.j jVarB;
        T.j jVar;
        String str;
        T.j jVarC0;
        if (C0286o.f5620d0 && !q0.T.f6907a.f7046V) {
            G7();
        }
        int i2 = 0;
        q0.T.e2(this.l4, this.f6754i0, a(), false);
        String string = view.getTag().toString();
        if (string == null || (jVarB = q0.T.f6907a.b()) == null) {
            return;
        }
        Iterator it = q0.T.Y(q0.T.f6907a.f7007B0).iterator();
        while (true) {
            if (!it.hasNext()) {
                jVar = null;
                break;
            } else {
                jVar = (T.j) it.next();
                if (jVar.f6949b.equals(string)) {
                    break;
                }
            }
        }
        if (jVar == null) {
            return;
        }
        if (C0286o.y1.equals(jVar.f6949b) && C0286o.f5639k0 == 1.0f) {
            return;
        }
        boolean z2 = true;
        if ((jVarB.f6952e == jVar.f6952e) && (C0286o.f5639k0 == 1.0f)) {
            return;
        }
        boolean z3 = (C0286o.y1.equals("") && jVarB.f6949b.equals(jVar.f6949b) && C0286o.f5639k0 != 1.0f) || (C0286o.y1.equals(jVar.f6949b) && C0286o.f5639k0 != 1.0f) || ((!C0286o.y1.equals("") && jVarB.f6952e == jVar.f6952e && q0.T.f6907a.f7046V && C0286o.f5639k0 != 1.0f) || ((str = jVarB.f6950c) != "" && str == jVar.f6950c && q0.T.f6907a.f7046V && C0286o.f()));
        if (q0.T.e1() && jVar.f6957j && C0286o.f()) {
            String[] strArrSplit = C0286o.f5642m.g("VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST").split(",");
            while (true) {
                if (i2 >= strArrSplit.length) {
                    break;
                }
                if (!jVar.f6949b.equals(strArrSplit[i2])) {
                    i2++;
                } else if (jVar.f6952e < jVarB.f6952e) {
                    break;
                }
            }
            z2 = z3;
        } else {
            z2 = z3;
        }
        if (!z2) {
            this.l7.Q0(q0.T.C0(view.getTag().toString(), q0.T.f6907a.f7007B0));
            return;
        }
        Float fValueOf = (Float) this.n7.get("" + jVar.f6952e);
        if (fValueOf == null) {
            fValueOf = Float.valueOf(1.0f);
        }
        if (q0.T.f6907a.f7046V && !C0286o.f() && C0286o.f5642m.b("USE_PHYSICAL_ID_ZOOM_HACK") && !C0286o.y1.equals("") && (jVarC0 = q0.T.C0(C0286o.y1, q0.T.f6907a.f7007B0)) != null) {
            fValueOf = Float.valueOf(fValueOf.floatValue() / (jVarC0.f6952e / q0.T.C0(jVarC0.f6950c, q0.T.f6907a.f7007B0).f6952e));
        }
        this.v5.post(new RunnableC0543g(new Date(), C0286o.f5639k0, fValueOf.floatValue(), 1.0f, 16L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void yb(View view) {
        view.clearAnimation();
        view.setAlpha(0.0f);
        view.animate().alphaBy(0.7f).setDuration(C0286o.f5606Y).withLayer();
    }

    private View yc(String str) {
        if (this.f6758m0.findViewWithTag(str) != null) {
            return null;
        }
        View view = new View(this.f6754i0);
        view.setBackgroundColor(0);
        view.setTag(str);
        view.setOnTouchListener(new r());
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yd() {
        FrameLayout[] frameLayoutArr = {this.E4, this.F4, this.G4, this.H4, this.I4};
        for (int i2 = 0; i2 < 5; i2++) {
            q0.T.L1(frameLayoutArr[i2], this.f6754i0, T.f.UNSET, false);
        }
        if (!q0.T.f6907a.f7078i0.contains(1)) {
            q0.T.J(new View[]{this.F4});
        }
        if (!q0.T.f6907a.f7078i0.contains(2)) {
            q0.T.J(new View[]{this.G4});
        }
        if (!q0.T.f6907a.f7078i0.contains(3)) {
            q0.T.J(new View[]{this.H4});
        }
        if (!q0.T.f6907a.f7078i0.contains(4)) {
            q0.T.J(new View[]{this.I4});
        }
        this.z4.setVisibility(8);
        this.A4.setVisibility(0);
        q0.T.L1(this.y4, this.f6754i0, T.f.UNSET, false);
        if (C0286o.f5657t0) {
            FrameLayout frameLayout = this.y4;
            Context context = this.f6754i0;
            T.f fVar = T.f.SET;
            q0.T.L1(frameLayout, context, fVar, false);
            int iIntValue = C0286o.f5661v0.intValue();
            if (iIntValue == 1) {
                q0.T.L1(this.F4, this.f6754i0, fVar, false);
            } else if (iIntValue == 2) {
                q0.T.L1(this.G4, this.f6754i0, fVar, false);
            } else if (iIntValue == 3) {
                q0.T.L1(this.H4, this.f6754i0, fVar, false);
            } else if (iIntValue == 4) {
                q0.T.L1(this.I4, this.f6754i0, fVar, false);
            }
        } else {
            q0.T.L1(this.E4, this.f6754i0, T.f.SET, false);
            this.z4.setText("X-MODE");
        }
        this.z4.setVisibility(0);
        this.A4.setVisibility(8);
        if (C0286o.f5657t0 || q0.T.f6907a.f7078i0.size() == 1) {
            int iIntValue2 = C0286o.f5661v0.intValue();
            if (iIntValue2 == 1) {
                this.z4.setVisibility(8);
                this.A4.setVisibility(0);
                this.A4.setImageDrawable(this.f6754i0.getDrawable(R.drawable.beauty));
            } else if (iIntValue2 == 2) {
                this.z4.setVisibility(8);
                this.A4.setVisibility(0);
                this.A4.setImageDrawable(this.f6754i0.getDrawable(R.drawable.aperture));
            } else if (iIntValue2 == 3) {
                this.z4.setText("HDR");
            } else if (iIntValue2 == 4) {
                this.z4.setVisibility(8);
                this.A4.setVisibility(0);
                this.A4.setImageDrawable(this.f6754i0.getDrawable(R.drawable.night_mode));
            }
        }
        this.z4.setTypeface(Typeface.MONOSPACE);
    }

    private void z7() {
        if (this.T1.getVisibility() == 0) {
            C0286o.f5629g0 = false;
            this.r2.animate().scaleX(0.1f).scaleY(0.1f).alpha(0.0f).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().setDuration(C0286o.f5602W).withLayer().withEndAction(new Runnable() { // from class: p0.S1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6319a.Z8();
                }
            });
            this.r2.invalidate();
        }
    }

    private boolean z8() {
        return C0286o.f5572H >= 2 && q0.T.k0().f5521b > 0 && q0.T.k0().f5522c > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void za(View view) throws Resources.NotFoundException {
        s9(this.l1, -1, -10000L, false);
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void zb(ValueAnimator valueAnimator) {
        if (valueAnimator.getAnimatedFraction() < 0.2f || this.B5) {
            return;
        }
        this.B5 = true;
    }

    private void ze() {
        int i2;
        q0.T.Q(new FrameLayout[]{this.n2, this.o2, this.p2, this.q2});
        C0569f c0569f = q0.T.f6907a;
        if (c0569f.f7075h) {
            c0569f.f7072f0.clear();
            if (q0.T.c2() || (i2 = C0286o.f5574I) == 3 || i2 == 1 || i2 == 2 || q0.T.w1()) {
                q0.T.f6907a.f7072f0.add(T.h.FLASH_OFF);
                q0.T.f6907a.f7072f0.add(T.h.FLASH_TORCH);
                q0.T.J(new View[]{this.o2});
                q0.T.J(new View[]{this.p2});
            } else {
                q0.T.f6907a.f7072f0.add(T.h.FLASH_OFF);
                q0.T.f6907a.f7072f0.add(T.h.FLASH_ON);
                q0.T.f6907a.f7072f0.add(T.h.FLASH_AUTO);
                q0.T.f6907a.f7072f0.add(T.h.FLASH_TORCH);
            }
        } else {
            c0569f.f7072f0.clear();
            q0.T.f6907a.f7072f0.add(T.h.FLASH_OFF);
            q0.T.J(new View[]{this.o2});
            q0.T.J(new View[]{this.p2});
            q0.T.J(new View[]{this.q2});
        }
        C0272a c0272aG0 = q0.T.g0(C0286o.f5572H);
        int i3 = c0272aG0.f5520a;
        Iterator it = q0.T.f6907a.f7072f0.iterator();
        while (it.hasNext()) {
            if (((T.h) it.next()).d() == i3) {
                return;
            }
        }
        c0272aG0.f5520a = T.h.FLASH_OFF.d();
        q0.T.P1(C0286o.f5572H, c0272aG0);
        e8();
    }

    @Override // s0.r.b
    public void A(CharSequence charSequence) {
        this.Z3.setText(charSequence);
        this.a4.setText(charSequence);
    }

    public void A7(boolean z2) {
        if (C0286o.f5574I != 4 || z2) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Z7());
            arrayList.add(this.f6758m0.findViewWithTag(C0286o.f5581L0));
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                View view = (View) arrayList.get(i2);
                if (view != null) {
                    view.setAlpha(q0.T.n1() ? 0.0f : 0.25f);
                }
            }
        } else if (E8()) {
            final Drawable background = this.m2.getBackground();
            GradientDrawable gradientDrawable = (GradientDrawable) this.f6754i0.getDrawable(R.drawable.onscreenbutton_nobackground).getConstantState().newDrawable().mutate();
            gradientDrawable.setColor(C0286o.f5650q);
            gradientDrawable.setStroke((int) (C0286o.f5578K * 2.0f), AbstractC0630a.j(C0286o.f5562C, 50));
            this.m2.setBackground(gradientDrawable);
            this.v5.postDelayed(new Runnable() { // from class: p0.O3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6291a.a9(background);
                }
            }, C0286o.f5604X);
        }
        if (z2 || C0286o.f5642m.e("USER_PREFS_PLAY_SHUTTER_NOISE") != 2 || C0286o.f5574I == 4 || this.G6) {
            return;
        }
        q0.T.e2(this.l4, Q(), a(), true);
    }

    public boolean A8() {
        J j2 = this.l7;
        if (j2 == null) {
            return false;
        }
        return j2.A();
    }

    @Override // s0.e0.a
    public void B() {
        T.m.A2(this.f6754i0.getResources().getString(R.string.note), this.f6754i0.getResources().getString(R.string.video_max_res_warning), false).x2(K().G1(), "dialog");
    }

    public void B7() throws Resources.NotFoundException {
        C0286o.f5595S0 = false;
        C0286o.f5605X0 = 0;
        C0286o.f5607Y0 = -1;
        C0286o.y1 = "";
        C0286o.f5594S = -1;
        C0286o.f5639k0 = 1.0f;
        C0286o.j1 = false;
        C0286o.f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", 0);
        C0286o.f5642m.l("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA", C0286o.f5609Z0);
        C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA", C0286o.f5612a1);
        C0286o.f5642m.l("USER_PREFS_SLOMO_RESOLUTION_INDEX_BACK_CAMERA", C0286o.f5615b1);
        C0286o.f5642m.l("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA", C0286o.f5618c1);
        C0286o.f5642m.l("LENS_MODE", C0286o.f5621d1);
        C0286o.f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", C0286o.f5624e1);
        this.l7.P();
        ObjectAnimator objectAnimator = this.A6;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        o(0);
        this.p7 = true;
        if (C0286o.f5630g1) {
            this.q5.setText("☒  " + k0().getString(R.string.canceled) + "!");
            C0286o.f5630g1 = false;
        } else {
            this.q5.setText("☑  " + k0().getString(R.string.done) + "!");
        }
        if (!C0286o.f5633h1) {
            this.r5.setVisibility(8);
            Oc(false, true);
            if (C0286o.f5627f1) {
                Log.e("CONFIGURATOR", "YAY! DISCOVERED NEW MODES!");
                return;
            }
            return;
        }
        C0286o.f5633h1 = false;
        if (!C0286o.i1) {
            K().onBackPressed();
            return;
        }
        this.l7.o();
        this.v5.postDelayed(new Runnable() { // from class: p0.j3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6539a.b9();
            }
        }, 1250L);
        this.v5.postDelayed(new Runnable() { // from class: p0.k3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6548a.c9();
            }
        }, 2500L);
    }

    public boolean B8() {
        return this.T7;
    }

    public void Be(Size size, boolean z2, boolean z3) {
        AutoFitTextureView autoFitTextureViewZ7;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 1;
        if (size == null || K() == null || (autoFitTextureViewZ7 = Z7()) == null) {
            return;
        }
        j7();
        AutoFitTextureView autoFitTextureView = (AutoFitTextureView) this.f6758m0.findViewWithTag(C0286o.f5581L0);
        AutoFitTextureView[] autoFitTextureViewArr = {autoFitTextureViewZ7};
        if (autoFitTextureView != null) {
            autoFitTextureViewArr = new AutoFitTextureView[]{autoFitTextureViewZ7, autoFitTextureView};
        }
        this.v5.post(new Runnable() { // from class: p0.q4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6596a.dc();
            }
        });
        int length = autoFitTextureViewArr.length;
        int i6 = 0;
        while (i6 < length) {
            final AutoFitTextureView autoFitTextureView2 = autoFitTextureViewArr[i6];
            if (autoFitTextureView2 == null) {
                i2 = i4;
                i3 = i5;
            } else {
                int width = autoFitTextureViewZ7.getWidth();
                int height = autoFitTextureViewZ7.getHeight();
                int i7 = autoFitTextureView2 == autoFitTextureViewZ7 ? i5 : i4;
                if (!z3) {
                    this.q7 = size;
                    this.r7 = autoFitTextureViewZ7.getScaleX();
                    this.s7 = autoFitTextureViewZ7.getScaleY();
                    autoFitTextureView2.setScaleX(this.r7);
                    autoFitTextureView2.setScaleY(this.s7);
                }
                if (q0.T.m1(this.C5)) {
                    autoFitTextureView2.a(this.q7.getWidth(), this.q7.getHeight());
                } else {
                    autoFitTextureView2.a(this.q7.getHeight(), this.q7.getWidth());
                }
                float fJ0 = q0.T.j0(D8());
                float width2 = this.q7.getWidth() / this.q7.getHeight();
                float f2 = ((q0.T.Q0(this.f6754i0).y - this.X5) / q0.T.Q0(this.f6754i0).x) / fJ0;
                if (q0.T.m1(this.C5)) {
                    f2 = ((q0.T.Q0(this.f6754i0).x - this.W5) / q0.T.Q0(this.f6754i0).y) / fJ0;
                }
                float fMax = Math.max((fJ0 / width2) * Math.min(f2, 1.0f), 1.0f);
                float f3 = height;
                float f4 = width;
                float f5 = (f3 / f4) / fJ0;
                if (q0.T.m1(this.C5)) {
                    f5 = (f4 / f3) / fJ0;
                }
                if (!z2 || f5 < 1.0f) {
                    autoFitTextureView2.setScaleX(fMax);
                    autoFitTextureView2.setScaleY(fMax);
                } else {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f5, fMax);
                    valueAnimatorOfFloat.setDuration(C0286o.f5602W);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.25f));
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p0.r4
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            x5.ec(autoFitTextureView2, valueAnimator);
                        }
                    });
                    valueAnimatorOfFloat.start();
                }
                if (q0.T.m1(this.C5)) {
                    if (!z2 || i7 == 0) {
                        autoFitTextureView2.setTranslationX(this.t7);
                        autoFitTextureView2.setTranslationY(0.0f);
                    } else {
                        autoFitTextureView2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).translationY(0.0f).setDuration(C0286o.f5602W);
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(autoFitTextureView2.getTranslationX(), this.t7);
                        valueAnimatorOfFloat2.setDuration(C0286o.f5602W);
                        valueAnimatorOfFloat2.setInterpolator(new DecelerateInterpolator(1.25f));
                        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p0.s4
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                x5.fc(autoFitTextureView2, valueAnimator);
                            }
                        });
                        valueAnimatorOfFloat2.start();
                    }
                    i3 = 1;
                    i2 = 0;
                } else {
                    if (!z2 || f5 < 1.0f || i7 == 0) {
                        i2 = 0;
                        autoFitTextureView2.setTranslationX(0.0f);
                        autoFitTextureView2.setTranslationY(this.t7);
                    } else {
                        autoFitTextureView2.animate().setInterpolator(new DecelerateInterpolator(1.25f)).translationX(0.0f).setDuration(C0286o.f5602W);
                        i2 = 0;
                        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(autoFitTextureView2.getTranslationY(), this.t7);
                        valueAnimatorOfFloat3.setDuration(C0286o.f5602W);
                        valueAnimatorOfFloat3.setInterpolator(new DecelerateInterpolator(1.25f));
                        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: p0.u4
                            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                                x5.gc(autoFitTextureView2, valueAnimator);
                            }
                        });
                        valueAnimatorOfFloat3.start();
                    }
                    i3 = 1;
                }
            }
            i6 += i3;
            i5 = i3;
            i4 = i2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0478  */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v71 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C7() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1692
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.C7():void");
    }

    public boolean C8() {
        return this.K6;
    }

    public void Cd() {
        if (C0286o.f5642m.b("HAS_RUN_CONFIGURATOR") && !C0286o.f5642m.b("HAS_RUN_CONFIGURATORv2_1")) {
            C0286o.f5605X0 = 17;
        }
        C0286o.f5609Z0 = C0286o.f5642m.e("USER_PREFS_VIDEO_RESOLUTION_INDEX_BACK_CAMERA");
        C0286o.f5612a1 = C0286o.f5642m.e("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA");
        C0286o.f5615b1 = C0286o.f5642m.e("USER_PREFS_SLOMO_RESOLUTION_INDEX_BACK_CAMERA");
        C0286o.f5618c1 = C0286o.f5642m.e("USER_PREFS_SLOMO_FRAME_RATE_BACK_CAMERA");
        C0286o.f5621d1 = C0286o.f5642m.e("LENS_MODE");
        C0286o.f5624e1 = C0286o.f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE");
        C0286o.f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", 0);
        this.p5.setVisibility(0);
        this.A6 = q0.T.M(this.f6758m0.findViewById(R.id.configuratorProShotIcon));
    }

    @Override // s0.r.b
    public void D(boolean z2) {
        if (z2) {
            int i2 = C0286o.f5572H;
            if (i2 == 0) {
                this.f6741X0.setText(q0(R.string.auto));
                return;
            }
            if (i2 == 1) {
                this.f6741X0.setText(q0(R.string.program_mode));
                return;
            }
            if (i2 == 2) {
                this.f6741X0.setText(q0(R.string.manual_mode));
                return;
            } else if (i2 == 3) {
                this.f6741X0.setText(q0(R.string.custom1_mode));
                return;
            } else {
                if (i2 != 4) {
                    return;
                }
                this.f6741X0.setText(q0(R.string.custom2_mode));
                return;
            }
        }
        int i3 = C0286o.f5574I;
        if (i3 == 0) {
            this.f6741X0.setText(q0(R.string.photo_mode));
            return;
        }
        if (i3 == 1) {
            this.f6741X0.setText(q0(R.string.video_mode));
            return;
        }
        if (i3 == 2) {
            this.f6741X0.setText(q0(R.string.slomo));
        } else if (i3 == 3) {
            this.f6741X0.setText(q0(R.string.light_painting));
        } else {
            if (i3 != 4) {
                return;
            }
            this.f6741X0.setText(q0(R.string.timelapse_mode));
        }
    }

    public void E7() {
        if (this.f6756k0 || !this.f6755j0 || this.w5 || this.x5 || this.y5) {
            return;
        }
        C0569f c0569f = q0.T.f6907a;
        if (c0569f.f7077i) {
            Rational rational = c0569f.f7098s0;
            if (rational == null || rational.isZero() || rational.isNaN()) {
                rational = Rational.ZERO;
            }
            if (rational.isZero()) {
                return;
            }
            float fD = C0286o.f5642m.d("EC_PERCENT_FLOAT_VALUE");
            int i2 = C0286o.f5572H;
            if (i2 == 3 || i2 == 4) {
                fD = q0.T.k0().f5526g;
            }
            C0569f c0569f2 = q0.T.f6907a;
            float fAbs = Math.abs(c0569f2.f7102u0 - c0569f2.f7100t0);
            int iRound = Math.round(fD * fAbs) - 1;
            if (iRound < 0) {
                iRound = 0;
            }
            dd(iRound / fAbs, false);
        }
    }

    public boolean E8() {
        J j2 = this.l7;
        if (j2 == null) {
            return false;
        }
        return j2.N();
    }

    public void Fe(long j2) {
        if (j2 == 0) {
            this.a3.setText("0 MB");
        } else {
            this.a3.setText(q0.T.S(j2));
        }
    }

    public boolean H7() {
        return (!this.f6755j0 || this.f6756k0 || this.w5 || this.x5) ? false : true;
    }

    public void Hc() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Z7());
        arrayList.add(this.f6758m0.findViewWithTag(C0286o.f5581L0));
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            View view = (View) arrayList.get(i2);
            if (view != null) {
                view.animate().alpha(1.0f).setDuration(C0286o.f5604X);
            }
        }
    }

    public void Hd() {
        int i2 = this.C5;
        this.f6751g1.setCarrotLocation(PopupBackground.f4339m);
        c8(i2, this.C5);
        float f2 = 1;
        this.m3.setScaleX(f2);
        FrameLayout frameLayout = (FrameLayout) this.m3.getChildAt(0);
        for (int i3 = 0; i3 < frameLayout.getChildCount(); i3++) {
            frameLayout.getChildAt(i3).setScaleX(f2);
        }
        this.x4.setRotation(-90.0f);
        this.A4.setRotation(90.0f);
        this.J4.setRotation(-90.0f);
        this.K4.setRotation(90.0f);
        this.C2.setRotation(-90.0f);
        this.f6765t0.setRotation(-90.0f);
        this.f6766u0.setRotation(0.0f);
        this.E1.setRotation(90.0f);
        this.H1.setRotation(0.0f);
        this.a4.setRotation(0.0f);
        FrameLayout frameLayout2 = this.f6753h1;
        frameLayout2.setPadding(frameLayout2.getPaddingLeft(), this.f6753h1.getPaddingTop(), this.f6753h1.getPaddingRight(), 0);
        this.u1.setRotation(-90.0f);
        this.w1.setRotation(-90.0f);
        this.f6746c1.setTranslationX(q0.T.y(-10.0f));
        this.f6746c1.setTranslationY(0.0f);
        View[] viewArr = {this.u3, this.C4, this.N1, this.M4, this.U4, this.X4};
        for (int i4 = 0; i4 < 6; i4++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i4].getLayoutParams();
            layoutParams.gravity = 5;
            layoutParams.width = (int) C0286o.f5578K;
            layoutParams.height = -1;
        }
    }

    public void Id() {
        int i2 = this.C5;
        this.f6751g1.setCarrotLocation(PopupBackground.f4339m);
        c8(i2, this.C5);
        this.m3.setScaleX(1.0f);
        FrameLayout frameLayout = (FrameLayout) this.m3.getChildAt(0);
        for (int i3 = 0; i3 < frameLayout.getChildCount(); i3++) {
            frameLayout.getChildAt(i3).setScaleX(1.0f);
        }
        this.x4.setRotation(0.0f);
        this.A4.setRotation(0.0f);
        this.J4.setRotation(0.0f);
        this.K4.setRotation(0.0f);
        this.C2.setRotation(0.0f);
        this.f6765t0.setRotation(0.0f);
        this.f6766u0.setRotation(90.0f);
        this.E1.setRotation(0.0f);
        this.H1.setRotation(-90.0f);
        this.a4.setRotation(-90.0f);
        FrameLayout frameLayout2 = this.f6753h1;
        frameLayout2.setPadding(frameLayout2.getPaddingLeft(), this.f6753h1.getPaddingTop(), this.f6753h1.getPaddingRight(), 0);
        this.u1.setRotation(0.0f);
        this.w1.setRotation(0.0f);
        this.y1.setRotation(0.0f);
        this.f6746c1.setTranslationX(0.0f);
        this.f6746c1.setTranslationY(q0.T.y(-10.0f));
        this.W1.setRotation(0.0f);
        this.V1.setRotation(0.0f);
        View[] viewArr = {this.u3, this.C4, this.N1, this.M4, this.U4, this.X4};
        for (int i4 = 0; i4 < 6; i4++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i4].getLayoutParams();
            layoutParams.gravity = 80;
            layoutParams.width = -1;
            layoutParams.height = (int) C0286o.f5578K;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void J0(Context context) {
        super.J0(context);
        if (context instanceof J) {
            this.l7 = (J) context;
            this.f6754i0 = context;
        } else {
            throw new RuntimeException(context.toString() + " must implement UIMainActivityInterface");
        }
    }

    public void J7(boolean z2) {
    }

    /* renamed from: Jd, reason: merged with bridge method [inline-methods] */
    public void vb() {
        if (q0.T.f6907a == null) {
            this.v5.postDelayed(new Runnable() { // from class: p0.e4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6500a.vb();
                }
            }, 100L);
            return;
        }
        int i2 = this.C5;
        this.f6751g1.setCarrotLocation(PopupBackground.f4339m);
        c8(i2, this.C5);
        if (q0.T.f6907a.f7084l0.size() != 2) {
            float f2 = -1;
            this.m3.setScaleX(f2);
            FrameLayout frameLayout = (FrameLayout) this.m3.getChildAt(0);
            for (int i3 = 0; i3 < frameLayout.getChildCount(); i3++) {
                frameLayout.getChildAt(i3).setScaleX(f2);
            }
        }
        this.x4.setRotation(90.0f);
        this.A4.setRotation(-90.0f);
        this.J4.setRotation(90.0f);
        this.K4.setRotation(-90.0f);
        this.C2.setRotation(90.0f);
        this.f6765t0.setRotation(90.0f);
        this.f6766u0.setRotation(180.0f);
        this.E1.setRotation(-90.0f);
        this.H1.setRotation(-180.0f);
        this.a4.setRotation(-180.0f);
        FrameLayout frameLayout2 = this.f6753h1;
        frameLayout2.setPadding(frameLayout2.getPaddingLeft(), this.f6753h1.getPaddingTop(), this.f6753h1.getPaddingRight(), 0);
        this.u1.setRotation(90.0f);
        this.w1.setRotation(90.0f);
        this.y1.setRotation(90.0f);
        this.f6746c1.setTranslationX(q0.T.y(10.0f));
        this.f6746c1.setTranslationY(0.0f);
        View[] viewArr = {this.u3, this.C4, this.N1, this.M4, this.U4, this.X4};
        for (int i4 = 0; i4 < 6; i4++) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewArr[i4].getLayoutParams();
            layoutParams.gravity = 3;
            layoutParams.width = (int) C0286o.f5578K;
            layoutParams.height = -1;
        }
    }

    public void Kd(int i2, int i3, int i4) {
        if (!this.v7) {
            this.f6726I0.setVisibility(0);
            this.f6744a1.setVisibility(0);
            this.T3.setVisibility(0);
            this.f6761p0.setVisibility(0);
            this.f6763r0.setVisibility(0);
        }
        this.v7 = true;
        int i5 = this.C5;
        boolean z2 = i5 != i4;
        this.D5 = i5;
        this.C5 = i4;
        i7();
        S6();
        R9();
        float fMin = Math.min(i2, i3) - q0.T.y(20.0f);
        this.f6752h0 = Math.min(q0.T.y(360.0f), fMin);
        if (q0.T.m1(i4)) {
            this.f6752h0 = fMin;
        }
        this.f6751g1.getLayoutParams().width = (int) q0.T.y(122.0f);
        this.f6751g1.getLayoutParams().height = (int) this.f6752h0;
        if (z2 && (this.T1.getVisibility() == 0 || this.s2.getVisibility() == 0)) {
            Qc();
            Rc();
        }
        this.c4.setLayoutTransition(null);
        this.b4.setLayoutTransition(null);
        this.d4.setLayoutTransition(null);
        this.V3.setLayoutTransition(null);
        this.k5.setLayoutTransition(null);
        this.v5.post(new Runnable() { // from class: p0.f4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6508a.wb();
            }
        });
        ed();
    }

    public boolean L7() {
        return this.R7;
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        super.M0(bundle);
        c2(true);
        this.f6756k0 = true;
        this.T6 = RenderScript.create(this.f6754i0);
        if (Build.VERSION.SDK_INT >= 33) {
            C0564a c0564a = new C0564a(this.f6754i0, this);
            this.t5 = c0564a;
            c0564a.i();
        }
    }

    public void Oc(final boolean z2, boolean z3) {
        if (z3) {
            this.v5.post(new Runnable() { // from class: p0.v4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6631a.E9(z2);
                }
            });
            return;
        }
        C0286o.f5629g0 = false;
        if (this.f6756k0 || this.l7 == null) {
            return;
        }
        View viewYc = yc("TEMP_VIEW_TAG");
        if (viewYc != null) {
            this.f6758m0.addView(viewYc);
        }
        this.v5.post(new Runnable() { // from class: p0.w4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6639a.F9(z2);
            }
        });
    }

    public void Od() {
        T.m.A2("", q0(R.string.error_writing_to_dir), false).x2(K().G1(), "dialog");
    }

    @Override // androidx.fragment.app.Fragment
    public View Q0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_camera_ui, viewGroup, false);
        this.v5 = new Handler(Looper.getMainLooper());
        Ld(viewInflate);
        this.x6 = new Button[]{this.n3, this.o3, this.p3, this.q3, this.r3, this.s3};
        Gd();
        Point pointQ0 = q0.T.Q0(this.f6754i0);
        float f2 = pointQ0.x / pointQ0.y;
        if (this.C5 == 1) {
            f2 = 1.0f / f2;
        }
        if (f2 > 2.22d) {
            this.y6 = true;
        }
        FrameLayout frameLayout = new FrameLayout(this.f6754i0);
        this.k7 = frameLayout;
        frameLayout.setBackgroundColor(AbstractC0630a.j(-16777216, 1));
        this.k7.setOnClickListener(new View.OnClickListener() { // from class: p0.n4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x5.p9(view);
            }
        });
        this.f6758m0.addView(this.k7);
        this.v5.post(new Runnable() { // from class: p0.o4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6581a.q9();
            }
        });
        this.f6755j0 = false;
        this.f6757l0 = true;
        if (C0286o.f5633h1) {
            this.q5.setText(q0(R.string.scanning_your_hw));
        }
        this.f6730M0.setText("1" + q0(R.string.seconds_abbrev));
        this.f6731N0.setText("3" + q0(R.string.seconds_abbrev));
        this.f6732O0.setText("7" + q0(R.string.seconds_abbrev));
        this.f6733P0.setText("10" + q0(R.string.seconds_abbrev));
        this.R4.setText("1500");
        this.S4.setText("9900");
        this.F5 = q0.T.D(this.D1.getTextSize(), this.f6754i0);
        this.f6750g0 = viewInflate.findViewById(R.id.photosButtonImageView).getPaddingBottom();
        this.f6741X0.setTypeface(C0286o.r1);
        TextView textView = this.P2;
        Typeface typeface = Typeface.MONOSPACE;
        textView.setTypeface(typeface);
        this.Q2.setTypeface(typeface);
        this.S2.setTypeface(typeface);
        this.T2.setTypeface(typeface);
        this.U2.setTypeface(typeface);
        this.X2.setTypeface(typeface);
        this.Y2.setTypeface(typeface);
        this.Z2.setTypeface(typeface);
        this.X1.setTypeface(typeface);
        this.Y1.setTypeface(typeface);
        this.E2.setTypeface(typeface);
        this.M2.setColorFilter(-16777216);
        this.N2.setTypeface(typeface);
        this.V2.setTypeface(typeface);
        this.W2.setTypeface(typeface);
        this.a3.setTypeface(typeface);
        this.d3.setTypeface(typeface);
        this.g4.setTypeface(typeface);
        this.i1.setTypeface(typeface, 1);
        this.j1.setTypeface(typeface, 1);
        this.n3.setTypeface(typeface);
        this.o3.setTypeface(typeface);
        this.p3.setTypeface(typeface);
        this.q3.setTypeface(typeface);
        this.r3.setTypeface(typeface);
        this.g2.setTypeface(typeface);
        this.a5.setTypeface(typeface);
        this.A3.setTypeface(C0286o.r1);
        this.z3.setTypeface(C0286o.r1);
        this.n4.setTypeface(C0286o.r1);
        this.o4.setTypeface(C0286o.r1);
        this.p4.setTypeface(C0286o.r1);
        this.q4.setTypeface(C0286o.r1);
        this.r4.setTypeface(C0286o.r1);
        this.s4.setTypeface(C0286o.q1);
        this.t4.setTypeface(C0286o.q1);
        this.u4.setTypeface(C0286o.q1);
        this.v4.setTypeface(C0286o.q1);
        this.w4.setTypeface(C0286o.q1);
        this.v6.setDuration(C0286o.f5602W);
        this.v6.setInterpolator(2, new DecelerateInterpolator(1.25f));
        this.v6.setInterpolator(3, new DecelerateInterpolator(1.25f));
        this.v6.setInterpolator(0, new DecelerateInterpolator(1.25f));
        this.v6.setInterpolator(1, new DecelerateInterpolator(1.25f));
        this.v6.setInterpolator(4, new DecelerateInterpolator(1.25f));
        this.m2.getLayoutParams().width = (int) q0.T.y(110.0f);
        this.m2.getLayoutParams().height = (int) q0.T.y(40.0f);
        R9();
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.33f);
        alphaAnimation.setDuration(333L);
        alphaAnimation.setStartOffset(1500L);
        alphaAnimation.setRepeatCount(-1);
        this.j1.startAnimation(alphaAnimation);
        this.i3.setBGColor(Color.parseColor("#111111"));
        this.i3.setCarrotLocation(PopupBackground.f4339m);
        this.f6726I0.setVisibility(4);
        this.f6744a1.setVisibility(4);
        this.T3.setVisibility(4);
        this.m2.setVisibility(8);
        this.f6761p0.setVisibility(4);
        this.f6763r0.setVisibility(4);
        this.t2.f4365g = true;
        this.l7.D();
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: p0.p4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6590a.r9();
            }
        });
        Point pointA0 = q0.T.a0(this.f6754i0);
        int i2 = pointA0.x;
        int i3 = pointA0.y;
        float f3 = i2 / i3;
        if (i2 < i3) {
            f3 = i3 / i2;
        }
        double d2 = f3;
        int i4 = d2 < 1.7d ? 265 : d2 < 1.8d ? 270 : d2 < 1.9d ? 280 : 285;
        this.N6 = q0.T.V0();
        float f4 = i4;
        this.f6742Y0.getLayoutParams().width = (int) q0.T.y(f4);
        this.f6743Z0.getLayoutParams().width = (int) q0.T.y(f4);
        this.f6734Q0.getLayoutParams().width = (int) Math.ceil(q0.T.y((f4 - 6.0f) / 5.0f));
        this.t6 = new k();
        this.f6754i0.registerReceiver(this.t6, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        this.u6 = new v();
        this.f6754i0.registerReceiver(this.u6, new IntentFilter("android.intent.action.HEADSET_PLUG"));
        this.v5.postDelayed(new B(), 60000L);
        ye();
        if (!C0286o.f5642m.b("HAS_RUN_CONFIGURATOR") || !C0286o.f5642m.b("HAS_RUN_CONFIGURATORv2_1")) {
            this.l7.G();
            Cd();
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.getPaint().setColor(C0286o.f5650q);
        int textSize = (int) (((TextView) this.G3.getChildAt(0)).getTextSize() * 0.78f);
        shapeDrawable.setBounds(0, 0, textSize, textSize);
        this.J6 = new ImageSpan(shapeDrawable, 1);
        int i5 = C0286o.f5574I;
        if (i5 == 1 || i5 == 2) {
            this.F2.setVisibility(8);
            this.G2.setVisibility(0);
        }
        q0.T.J(new View[]{this.F2, this.G2});
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void R0() {
        super.R0();
        if (Build.VERSION.SDK_INT >= 33) {
            this.t5.k();
        }
    }

    public void Rd() {
        this.R2.setVisibility(0);
        this.K1.setEnabled(false);
        this.f6749f1.setEnabled(false);
        this.F2.setEnabled(false);
    }

    public void Sd(int i2) {
        this.k4.setVisibility(0);
        this.k4.a();
        this.k4.setCountdownPercent(0.0f);
        new Timer().scheduleAtFixedRate(new z(new Date(), i2), 0L, 33L);
    }

    public boolean T6() {
        return this.f6756k0;
    }

    public void Td(int i2) {
        this.K1.setEnabled(false);
        this.f6749f1.setEnabled(false);
        this.F2.setEnabled(false);
        this.K1.a();
        this.K1.setCountdownPercent(0.0f);
        this.S7 = false;
        this.T7 = true;
        new Timer().scheduleAtFixedRate(new y(new Date(), i2), 0L, 33L);
    }

    @Override // androidx.fragment.app.Fragment
    public void U0() {
        C0286o.f5642m.m("TIME_USER_LEFT_APP", new Date().getTime());
        Context context = this.f6754i0;
        if (context != null) {
            context.unregisterReceiver(this.t6);
            this.f6754i0.unregisterReceiver(this.u6);
        }
        this.f6757l0 = false;
        this.v5.removeCallbacksAndMessages(null);
        super.U0();
    }

    public boolean U6() {
        return this.f6757l0;
    }

    public ViewHistogram U7() {
        ViewHistogram viewHistogram = this.B2;
        if (viewHistogram != null) {
            return viewHistogram;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        if (A8()) {
            xc();
        }
        if (E8()) {
            Xd();
        }
        if (a()) {
            Vd();
        }
        this.l7 = null;
        this.f6755j0 = false;
        this.f6754i0 = null;
    }

    public void V6(float f2, float f3, float f4) {
        float fMax;
        int i2 = this.C5;
        if (i2 == 1) {
            if (C0286o.f5642m.e("USER_PREFS_LEVEL") > 1) {
                this.g2.setText(String.format("%.1f°, %.1f°", Float.valueOf(f3), Float.valueOf(f2)));
            }
        } else if (i2 == 8) {
            if (C0286o.f5642m.e("USER_PREFS_LEVEL") > 1) {
                this.g2.setText(String.format("%.1f°, %.1f°", Float.valueOf((f3 + 90.0f) * (-1.0f)), Float.valueOf(f2)));
            }
        } else if (C0286o.f5642m.e("USER_PREFS_LEVEL") > 1) {
            this.g2.setText(String.format("%.1f°, %.1f°", Float.valueOf((f3 - 90.0f) * (-1.0f)), Float.valueOf(f2)));
        }
        AbstractC0630a.d(C0286o.f5650q, new float[3]);
        if (this.C5 == 1) {
            fMax = Math.max(-20.0f, Math.min(20.0f, f3));
        } else {
            fMax = Math.max(-20.0f, Math.min(20.0f, Math.abs(f3) - 90.0f));
            if (this.C5 == 8) {
                fMax *= -1.0f;
            }
        }
        float f5 = (fMax + 20.0f) / 40.0f;
        this.f2.setRotation((f5 - 0.5f) * 45.0f);
        if (Math.abs(f5 - 0.5d) > 0.025d) {
            this.f2.setBackgroundColor(C0286o.f5560B);
        } else if (r12[2] >= 0.9d) {
            this.f2.setBackgroundColor(-16711936);
        } else {
            this.f2.setBackgroundColor(C0286o.f5650q);
        }
        if (C0286o.f5642m.e("USER_PREFS_LEVEL") > 1) {
            float fMax2 = (Math.max(-30.0f, Math.min(30.0f, f2)) + 30.0f) / 60.0f;
            this.h2.setTranslationY((((fMax2 - 0.5f) * (-this.d2.getHeight())) * 2.0f) / 3.0f);
            double d2 = fMax2;
            if (d2 <= 0.4875d || d2 >= 0.5125d) {
                this.h2.getChildAt(0).setBackgroundColor(C0286o.f5560B);
                this.h2.getChildAt(1).setBackgroundColor(C0286o.f5560B);
            } else if (r12[2] >= 0.9d) {
                this.h2.getChildAt(0).setBackgroundColor(-16711936);
                this.h2.getChildAt(1).setBackgroundColor(-16711936);
            } else {
                this.h2.getChildAt(0).setBackgroundColor(C0286o.f5650q);
                this.h2.getChildAt(1).setBackgroundColor(C0286o.f5650q);
            }
        }
    }

    public boolean V7() {
        return this.G5 || this.H5;
    }

    public void Yd() throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        l7();
        o7();
        this.Q7 = "";
    }

    public AutoFitTextureView Z7() {
        return (AutoFitTextureView) this.f6758m0.findViewById(R.id.texture);
    }

    public void Zd() {
        boolean z2 = this.z6;
        this.z6 = !z2;
        if (z2) {
            this.s5.setVisibility(4);
        } else {
            this.s5.setVisibility(0);
        }
    }

    @Override // s0.r.b, s0.e0.a, s0.C0601E.a, s0.L.c
    public boolean a() {
        J j2 = this.l7;
        if (j2 == null) {
            return false;
        }
        return j2.a();
    }

    public void a8(boolean z2) {
        if (C0286o.f5635i0 == C0286o.b.AUTO) {
            Wc();
        } else if (C0286o.f5635i0 != C0286o.b.LOCK || z2) {
            Qc();
        } else {
            Xc(true);
        }
        q0.T.e2(this.l4, this.f6754i0, a(), false);
    }

    @Override // s0.e0.a, s0.C0601E.a, s0.L.c
    public void b() {
        int i2 = C0286o.f5574I;
        if (i2 == 1 || i2 == 2) {
            q0.T.Z0();
            int iY0 = q0.T.Y0();
            this.L2.setText(Y7());
            this.K2.setText(iY0 + "");
            return;
        }
        if (i2 != 4) {
            return;
        }
        q0.T.U0();
        q0.T.T0();
        int iE = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_DURATION_INDEX");
        int[] iArr = q0.T.f6915i;
        if (iE < iArr.length - 1) {
            this.L2.setText(q0.T.X1(iArr[C0286o.f5642m.e("USER_PREFS_TIMELAPSE_DURATION_INDEX")] * 60));
        } else {
            this.L2.setText(q0.T.X1(-1));
        }
        this.K2.setText("[0]");
    }

    @Override // s0.e0.a, s0.C0601E.a, s0.L.c
    public void c() {
        int i2;
        String strQ0;
        int i3 = C0286o.f5574I;
        int i4 = -1;
        if (i3 != 1 && i3 != 2) {
            if (i3 == 4) {
                int iE = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_VIDEO_FPS_INDEX");
                if (iE == 0) {
                    i2 = 24;
                } else if (iE != 1) {
                    i2 = 30;
                    if (iE != 2 && iE == 3) {
                        i2 = 60;
                    }
                } else {
                    i2 = 25;
                }
                q0.T.L1(this.H2, this.f6754i0, T.f.UNSET, false);
                if (C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 0) {
                    this.H2.setAlpha(0.33f);
                    this.H2.setEnabled(false);
                } else {
                    this.H2.setAlpha(1.0f);
                    this.H2.setEnabled(true);
                    this.H2.setText(C0286o.f5642m.e(q0.T.f6907a.f7068e ? "USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_FRONT" : "USER_PREFS_TIMELAPSE_VIDEO_RESOLUTION_REAR") == 2 ? "4K" : "1080P");
                }
                int iE2 = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_DURATION_INDEX");
                int[] iArr = q0.T.f6915i;
                if (iE2 < iArr.length - 1) {
                    i4 = (iArr[C0286o.f5642m.e("USER_PREFS_TIMELAPSE_DURATION_INDEX")] * 60) / q0.T.f6914h[C0286o.f5642m.e("USER_PREFS_TIMELAPSE_INTERVAL_INDEX")];
                    strQ0 = "" + i4;
                } else {
                    strQ0 = q0(R.string.no_limit);
                }
                String str = strQ0 + " frames";
                String strX1 = q0.T.X1(i4 / i2);
                if (i4 < 0) {
                    strX1 = q0.T.X1(i4);
                }
                this.h4.setText(str + "      •      " + i2 + "FPS      •      " + strX1);
                return;
            }
            return;
        }
        Button button = this.I2;
        Context context = this.f6754i0;
        T.f fVar = T.f.UNSET;
        q0.T.L1(button, context, fVar, false);
        int iE3 = C0286o.f5642m.e("USER_PREFS_VIDEO_QUALITY_INDEX");
        if (iE3 == -1) {
            this.I2.setText("LQ");
        } else if (iE3 == 0) {
            this.I2.setText("SQ");
        } else if (iE3 == 1) {
            this.I2.setText("HQ");
        } else if (iE3 == 2) {
            this.I2.setText("HQ+");
        }
        q0.T.L1(this.I1, this.f6754i0, fVar, false);
        q0.T.J(new View[]{this.I1});
        if (q0.T.f6907a.f7020I) {
            q0.T.Q(new View[]{this.I1});
            if (C0286o.f5642m.e("VIDEO_STABILIZATION") == 1) {
                q0.T.L1(this.I1, this.f6754i0, T.f.SET, false);
            }
        }
        int iX0 = q0.T.X0() / 1000000;
        StringBuilder sb = new StringBuilder();
        sb.append(iX0);
        sb.append("Mb/");
        sb.append(q0(R.string.seconds_abbrev));
        sb.append("\n");
        int i5 = (60 * iX0) / 8;
        sb.append(i5);
        sb.append("MB/");
        sb.append(q0(R.string.minutes_short));
        this.e7 = sb.toString();
        int i6 = (iX0 * 3600) / 8;
        int i7 = i6 / 1000;
        String str2 = "" + i7;
        if (i7 < 1) {
            str2 = String.format("%.1f", Float.valueOf(i6 / 1000.0f));
        }
        this.h4.setText(iX0 + "Mb/" + q0(R.string.seconds_abbrev) + "      •      " + i5 + "MB/" + q0(R.string.minutes_short) + "      •      " + str2 + "GB/" + q0(R.string.hours_abbrev));
        if (C0286o.f5574I == 2) {
            C0569f c0569f = q0.T.f6907a;
            if (c0569f.f7033O0 > 0 || c0569f.f7035P0 > 0 || c0569f.f7037Q0 > 0) {
                return;
            }
            this.h4.setText("");
        }
    }

    @Override // s0.r.b
    public void d() {
        this.l7.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void d1() throws Resources.NotFoundException, NumberFormatException {
        int i2;
        super.d1();
        if (this.w5) {
            w9(false);
        } else if (this.x5) {
            C9(false);
        } else if (this.y5) {
            l9();
        } else if (this.z5) {
            s8();
        }
        y7(false);
        if (this.r6) {
            r8();
        }
        r7();
        if (C0286o.f5574I == 2 && (i2 = this.y7) >= 0) {
            if (q0.T.f6907a.f7086m0.f6958k) {
                C0286o.f5642m.l("LENS_MODE", i2);
            }
            this.y7 = -1;
        }
        A7(true);
    }

    public void dd(float f2, boolean z2) {
        float fRound;
        J j2;
        C0569f c0569f = q0.T.f6907a;
        if (c0569f.f7077i) {
            Rational rational = c0569f.f7098s0;
            if (rational == null || rational.isZero() || rational.isNaN()) {
                rational = Rational.ZERO;
            }
            if (rational.isZero()) {
                f2 = 0.0f;
            }
            C0569f c0569f2 = q0.T.f6907a;
            fRound = Math.round(f2 * r0) / Math.abs(c0569f2.f7102u0 - c0569f2.f7100t0);
            float fD = C0286o.f5642m.d("EC_PERCENT_FLOAT_VALUE");
            int i2 = C0286o.f5572H;
            if (i2 == 3 || i2 == 4) {
                fD = q0.T.k0().f5526g;
            }
            if (this.f6756k0) {
                this.f6759n0.setPercent(fRound);
                ge(T7(fRound), false);
            } else if (fRound != fD || z2) {
                ge(T7(fRound), true);
                this.f6759n0.setPercent(fRound);
                int i3 = C0286o.f5572H;
                if (i3 != 3 && i3 != 4) {
                    C0286o.f5642m.k("EC_PERCENT_FLOAT_VALUE", fRound);
                }
                if (this.f6755j0 && (j2 = this.l7) != null) {
                    j2.d();
                }
            }
        } else {
            this.f6759n0.setPercent(0.5f);
            C0286o.f5642m.k("EC_PERCENT_FLOAT_VALUE", 0.5f);
            ge(T7(0.5f), false);
            fRound = 0.5f;
        }
        int i4 = C0286o.f5572H;
        if (i4 == 3 || i4 == 4) {
            C0272a c0272aK0 = q0.T.k0();
            c0272aK0.f5526g = fRound;
            q0.T.P1(C0286o.f5572H, c0272aK0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void e2(boolean z2) {
        super.e2(z2);
        this.m7 = z2;
        if (z2 && this.f6755j0) {
            cc();
        }
    }

    public void ee(T.i iVar) {
        if (new Date().getTime() - this.b6.getTime() < 250) {
            return;
        }
        this.b6 = new Date();
        this.g3.setVisibility(8);
        int i2 = A.f6773b[iVar.ordinal()];
        if (i2 == 1) {
            this.g3.setVisibility(0);
            return;
        }
        if (i2 == 2) {
            this.g3.setVisibility(8);
            return;
        }
        if (i2 != 3) {
            if (i2 == 4) {
                this.g3.setVisibility(0);
            } else if (i2 != 5) {
                this.g3.setVisibility(8);
            } else {
                this.g3.setVisibility(8);
            }
        }
    }

    public void f() {
        v7();
        w7();
        cc();
        F7();
        this.V3.setLayoutTransition(null);
        this.v5.post(new Runnable() { // from class: p0.D3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6200a.oc();
            }
        });
        this.L1.setIsRecordingVideo(true);
        this.L1.invalidate();
        q0.T.Q(new View[]{this.G2});
        this.a3.setText("0.0 MB");
        this.a3.setVisibility(0);
        q0.T.L1(this.a3, this.f6754i0, T.f.UNSET, false);
        this.a3.setTypeface(Typeface.MONOSPACE);
        this.c7 = new Date();
        this.f7 = new Date();
        this.d7 = new Timer();
        this.E2.setText("00:00:00");
        this.d7.scheduleAtFixedRate(new w(), 200L, 100L);
    }

    public void fe() {
        if (C0286o.f5642m.e("USER_PREFS_PHOTO_MODE") != T.k.BRACKET.d()) {
            return;
        }
        try {
            A("±" + String.format("%.1f", q0.T.f6907a.f7082k0.get(C0286o.f5642m.e("USER_PREFS_BRACKET_INDEX"))));
        } catch (IndexOutOfBoundsException e2) {
            e2.printStackTrace();
        }
    }

    @Override // s0.e0.a, s0.C0601E.a
    public void g() {
        if (this.w6 || C0286o.f5651q0 || C0286o.f5653r0) {
            return;
        }
        this.w6 = true;
        s0.e0 e0Var = this.A7;
        if (e0Var != null) {
            e0Var.setMicLabel(k0().getString(R.string.scanning));
        } else {
            C0601E c0601e = this.B7;
            if (c0601e != null) {
                c0601e.setMicLabel(k0().getString(R.string.scanning));
            }
        }
        this.v5.postDelayed(new Runnable() { // from class: p0.d5
            @Override // java.lang.Runnable
            public final void run() {
                this.f6494a.K9();
            }
        }, 1000L);
    }

    public void h(float f2) {
        if (this.f6756k0) {
            return;
        }
        this.e5.setProgress(f2);
        this.g5.setProgress(f2);
    }

    @Override // androidx.fragment.app.Fragment
    public void h1(int i2, String[] strArr, int[] iArr) {
        super.h1(i2, strArr, iArr);
        if (i2 != this.u5 || Build.VERSION.SDK_INT < 33) {
            return;
        }
        for (int i3 : iArr) {
            if (i3 != 0) {
                return;
            }
        }
        this.t5.g();
    }

    public boolean h7() throws Resources.NotFoundException, NumberFormatException {
        if (this.w5) {
            w9(false);
            return true;
        }
        if (this.x5) {
            C9(false);
            return true;
        }
        if (this.y5) {
            l9();
            return true;
        }
        if (this.c6) {
            x7(I.FOCUS, true, false);
            return true;
        }
        if (this.d6) {
            x7(I.FLASH, true, false);
            return true;
        }
        if (this.e6) {
            x7(I.WHITE_BALANCE, true, false);
            return true;
        }
        if (this.f6) {
            x7(I.ISO, true, false);
            return true;
        }
        if (this.g6) {
            x7(I.SHUTTER, true, false);
            return true;
        }
        if (this.h6) {
            x7(I.FLASH, true, false);
            return true;
        }
        if (this.z5) {
            s8();
            return true;
        }
        if (this.N7) {
            kd(true);
            return true;
        }
        if (!this.O7) {
            return false;
        }
        v7();
        return true;
    }

    @Override // s0.r.b, s0.C0613i.b
    public void i() {
        this.G1.setVisibility(0);
        this.H1.setVisibility(0);
        this.Z3.setVisibility(4);
        this.a4.setVisibility(4);
        int i2 = C0286o.f5574I;
        if (i2 != 0) {
            if (i2 == 1) {
                this.G1.setImageDrawable(this.f6754i0.getDrawable(R.drawable.camcorder));
            } else if (i2 == 2) {
                this.G1.setImageDrawable(this.f6754i0.getDrawable(R.drawable.slo));
            } else if (i2 == 3) {
                int iE = C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_MODE");
                if (iE == 0) {
                    this.G1.setImageDrawable(this.f6754i0.getDrawable(R.drawable.lightpainting));
                } else if (iE == 1) {
                    this.G1.setImageDrawable(this.f6754i0.getDrawable(R.drawable.water_icon));
                } else if (iE == 2) {
                    this.G1.setImageDrawable(this.f6754i0.getDrawable(R.drawable.light_painting_stars));
                } else if (iE == 3) {
                    this.G1.setImageDrawable(this.f6754i0.getDrawable(R.drawable.light_painting_add_light));
                }
                this.c3.setImageDrawable(this.G1.getDrawable());
            } else if (i2 == 4) {
                this.G1.setImageDrawable(this.f6754i0.getDrawable(R.drawable.timelapsemodeicon));
            }
        } else if (C0286o.f5642m.e("USER_PREFS_PHOTO_MODE") == T.k.BRACKET.d()) {
            fe();
            this.G1.setVisibility(4);
            this.Z3.setVisibility(0);
            this.H1.setVisibility(4);
            this.a4.setVisibility(0);
        } else if (C0286o.f5642m.e("USER_PREFS_PHOTO_MODE") == T.k.HDR.d()) {
            this.G1.setImageDrawable(this.f6754i0.getDrawable(R.drawable.hdr));
        } else {
            this.G1.setImageDrawable(this.f6754i0.getDrawable(R.drawable.normalshootingmodeicon));
        }
        this.H1.setImageDrawable(this.G1.getDrawable());
    }

    @Override // androidx.fragment.app.Fragment
    public void i1() throws Resources.NotFoundException {
        super.i1();
        int iE = C0286o.f5642m.e("RESUME_SETTINGS");
        if (iE != 0) {
            if (iE == 2 && (C0286o.f5617c0 || C0286o.f5614b0)) {
                C0286o.f5617c0 = false;
                C0286o.f5614b0 = false;
                Zc(0, false);
                if (C0286o.f5574I == 3) {
                    vc();
                }
                q0.T.R1();
                C0286o.f5642m.l("USER_PREFS_PHOTO_MODE", T.k.PHOTO.d());
                if (C0286o.f5620d0) {
                    G7();
                }
                C0286o.f5657t0 = false;
                C0286o.f5639k0 = 1.0f;
                C0286o.f5642m.k("EC_PERCENT_FLOAT_VALUE", 0.5f);
                C0272a c0272aG0 = q0.T.g0(C0286o.f5572H);
                c0272aG0.f5520a = T.h.FLASH_OFF.d();
                q0.T.P1(C0286o.f5572H, c0272aG0);
                C0286o.y1 = "";
                C0286o.f5594S = -1;
                C0286o.f5642m.l("USER_PREFS_TIMER_INDEX", 0);
                if (!this.z6) {
                    Zd();
                }
            }
        } else if (new Date().getTime() - C0286o.f5642m.f("TIME_USER_LEFT_APP") > C0286o.f5611a0) {
            Zc(0, false);
            if (C0286o.f5574I == 3) {
                vc();
            }
            q0.T.R1();
            C0286o.f5642m.l("USER_PREFS_PHOTO_MODE", T.k.PHOTO.d());
            if (C0286o.f5620d0) {
                G7();
            }
            C0286o.f5657t0 = false;
            C0286o.f5639k0 = 1.0f;
            C0286o.f5642m.k("EC_PERCENT_FLOAT_VALUE", 0.5f);
            C0272a c0272aG02 = q0.T.g0(C0286o.f5572H);
            c0272aG02.f5520a = T.h.FLASH_OFF.d();
            q0.T.P1(C0286o.f5572H, c0272aG02);
            C0286o.y1 = "";
            C0286o.f5594S = -1;
            C0286o.f5642m.l("USER_PREFS_TIMER_INDEX", 0);
            if (!this.z6) {
                Zd();
            }
        }
        if (C0286o.f5588P) {
            this.i2.setImageBitmap(null);
        } else {
            re(C0280i.l().n(), "", false);
        }
        if (C0286o.f5574I == 2 && q0.T.f6907a.f7086m0.f6958k && this.y7 < 0) {
            this.y7 = C0286o.f5642m.e("LENS_MODE");
            C0286o.f5642m.l("LENS_MODE", C0286o.f.LEGACY.d());
        }
    }

    public void id() {
        boolean z2 = this.l7.Y0() || C0286o.f5657t0 || C0286o.f5574I == 3 || !q0.T.f6907a.f7093q || !this.l7.g();
        if (!q0.T.f6907a.f7093q || z2) {
            this.B2.setVisibility(8);
        } else if (C0286o.f5642m.e("HISTOGRAM_TYPE") > 0) {
            this.B2.setVisibility(0);
        } else {
            this.B2.b();
            this.B2.setVisibility(8);
        }
        this.B2.setAlpha(1.0f);
        if (this.l7.Y0() || C0286o.f5657t0 || C0286o.f5574I == 3 || !q0.T.f6907a.f7093q || !this.l7.g()) {
            this.B2.setAlpha(0.33f);
        }
    }

    public void j(final boolean z2) {
        v7();
        w7();
        cc();
        if (this.l7.i1() && q0.T.e1()) {
            Mc();
        }
        this.V3.setLayoutTransition(null);
        this.v5.post(new Runnable() { // from class: p0.L3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6269a.qc();
            }
        });
        this.L1.setIsRecordingVideo(false);
        this.L1.invalidate();
        q0.T.J(new View[]{this.G2});
        this.G2.getChildAt(0).setVisibility(8);
        this.G2.getChildAt(1).setScaleX(1.0f);
        this.G2.getChildAt(1).setScaleY(1.0f);
        this.m2.setAlpha(1.0f);
        this.a3.setVisibility(8);
        this.h7 = false;
        this.g7 = 0L;
        Timer timer = this.d7;
        if (timer != null) {
            timer.cancel();
        }
        this.v5.postDelayed(new Runnable() { // from class: p0.N3
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                this.f6283a.rc(z2);
            }
        }, 100L);
    }

    public void l7() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int i2;
        boolean z2;
        int i3;
        if (K() == null) {
            return;
        }
        this.f6756k0 = true;
        this.t3.setVisibility(8);
        this.L4.setVisibility(8);
        this.B4.setVisibility(8);
        this.T4.setVisibility(8);
        this.W4.setVisibility(8);
        this.c4.setLayoutTransition(this.v6);
        this.b4.setLayoutTransition(this.v6);
        this.d4.setLayoutTransition(this.v6);
        this.V3.setLayoutTransition(this.v6);
        this.k5.setLayoutTransition(this.v6);
        this.n7.clear();
        for (Button button : this.x6) {
            button.setVisibility(4);
        }
        this.f6758m0.findViewById(R.id.lensButtonsTouchAbsorberDualLens).setOnClickListener(null);
        this.f6758m0.findViewById(R.id.lensButtonsTouchAbsorberDualLens).setVisibility(8);
        this.f6758m0.findViewById(R.id.lensButtonsTouchAbsorberThreeOrFourButtons).setOnClickListener(null);
        this.f6758m0.findViewById(R.id.lensButtonsTouchAbsorberThreeOrFourButtons).setVisibility(8);
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: p0.K3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x5.L8(view);
            }
        };
        LinkedHashMap linkedHashMap = q0.T.f6907a.f7084l0;
        this.m3.setVisibility(8);
        if (p7().booleanValue()) {
            this.m3.setVisibility(0);
        }
        if (q0.T.f6907a.e() && linkedHashMap.size() > 1) {
            boolean z3 = linkedHashMap.size() == 2;
            Pair pair = (Pair) linkedHashMap.values().toArray()[0];
            Pair pair2 = (Pair) linkedHashMap.values().toArray()[1];
            String str = (String) pair.first;
            String str2 = (String) pair2.first;
            int iIntValue = ((Integer) linkedHashMap.keySet().toArray()[0]).intValue();
            int iIntValue2 = ((Integer) linkedHashMap.keySet().toArray()[1]).intValue();
            if (iIntValue2 < 22 || iIntValue2 > 35 || (iIntValue >= 22 && iIntValue <= 35)) {
                z2 = false;
                i3 = iIntValue;
            } else {
                z2 = true;
                i3 = iIntValue2;
            }
            if (z3) {
                this.n3.setVisibility(0);
                this.o3.setVisibility(0);
                this.f6758m0.findViewById(R.id.lensButtonsTouchAbsorberDualLens).setOnClickListener(onClickListener);
                this.f6758m0.findViewById(R.id.lensButtonsTouchAbsorberDualLens).setVisibility(0);
                if (z2) {
                    if (q0.T.C0(str2, q0.T.f6907a.f7007B0).f6957j && C0286o.f()) {
                        this.n3.setText(q0.T.W(iIntValue / i3));
                        this.o3.setText("1x");
                    } else {
                        this.n3.setText("" + iIntValue);
                        this.o3.setText(Html.fromHtml(i3 + "<small><br>mm</small>"));
                        this.o3.setLineSpacing(-9.0f, 1.0f);
                    }
                    this.n3.setTag("" + str);
                    this.o3.setTag("" + str2);
                    this.n7.put("" + iIntValue, Float.valueOf(iIntValue / i3));
                    this.n7.put("" + i3, Float.valueOf(1.0f));
                } else {
                    if (q0.T.C0(str, q0.T.f6907a.f7007B0).f6957j && C0286o.f()) {
                        this.n3.setText("1x");
                        this.o3.setText(q0.T.W(iIntValue2 / i3));
                    } else {
                        this.n3.setText(Html.fromHtml(i3 + "<small><br>mm</small>"));
                        this.n3.setLineSpacing(-9.0f, 1.0f);
                        this.o3.setText("" + iIntValue2);
                    }
                    this.n3.setTag("" + str);
                    this.o3.setTag("" + str2);
                    this.n7.put("" + i3, Float.valueOf(1.0f));
                    this.n7.put("" + iIntValue2, Float.valueOf(iIntValue2 / i3));
                }
            } else {
                if (linkedHashMap.size() < 5) {
                    this.f6758m0.findViewById(R.id.lensButtonsTouchAbsorberThreeOrFourButtons).setOnClickListener(onClickListener);
                    this.f6758m0.findViewById(R.id.lensButtonsTouchAbsorberThreeOrFourButtons).setVisibility(0);
                } else {
                    this.m3.getChildAt(0).setOnClickListener(onClickListener);
                }
                Size size = new Size(0, 0);
                T.j jVar = (T.j) q0.T.Y(q0.T.f6907a.f7007B0).get(0);
                Iterator it = q0.T.Y(q0.T.f6907a.f7007B0).iterator();
                while (it.hasNext()) {
                    T.j jVar2 = (T.j) it.next();
                    int i4 = jVar2.f6952e;
                    if (i4 >= 22 && i4 <= 35 && q0.T.W0(jVar2.f6956i) > q0.T.W0(size)) {
                        size = jVar2.f6956i;
                        jVar = jVar2;
                    }
                }
                int i5 = jVar.f6952e;
                for (int i6 = 0; i6 < linkedHashMap.size(); i6++) {
                    this.x6[i6].setVisibility(0);
                    Integer num = (Integer) linkedHashMap.keySet().toArray()[i6];
                    int iIntValue3 = num.intValue();
                    float f2 = iIntValue3 / i5;
                    float fRound = Math.round(f2);
                    T.j jVarC0 = q0.T.C0((String) ((Pair) linkedHashMap.get(num)).first, q0.T.f6907a.f7007B0);
                    boolean z4 = jVarC0.f6957j && C0286o.f();
                    if (z4 && f2 > 1.0f) {
                        float f3 = fRound - f2;
                        if (f3 < 0.0f && fRound < q0.T.f6907a.f7106w0) {
                            fRound = f2;
                        } else if (f3 < 0.1f && f3 > 0.0f) {
                            float f4 = q0.T.f6907a.f7106w0;
                        }
                    }
                    if (f2 == 1.0f) {
                        if (z4) {
                            this.x6[i6].setText("1x");
                        }
                        this.n7.put("" + iIntValue3, Float.valueOf(1.0f));
                    } else {
                        if (z4) {
                            this.x6[i6].setText(q0.T.W(f2 > 1.0f ? fRound : f2));
                        }
                        LinkedHashMap linkedHashMap2 = this.n7;
                        String str3 = "" + iIntValue3;
                        if (f2 > 1.0f) {
                            f2 = fRound;
                        }
                        linkedHashMap2.put(str3, Float.valueOf(f2));
                    }
                    if (!z4) {
                        this.x6[i6].setText("" + iIntValue3);
                    }
                    this.x6[i6].setTag("" + jVarC0.f6949b);
                }
            }
        }
        if (C0286o.f5574I != 0 || q0.T.f6907a.f7078i0.size() <= 0) {
            i2 = 8;
            this.x4.setVisibility(8);
        } else {
            this.x4.setVisibility(0);
            i2 = 8;
        }
        if (C0286o.f5657t0) {
            C0569f c0569f = q0.T.f6907a;
            if (!c0569f.f7108x0 && !c0569f.f7077i) {
                this.c4.setVisibility(i2);
            }
            this.f6761p0.setAlpha(0.33f);
            this.f6762q0.setEnabled(false);
        } else {
            this.c4.setVisibility(0);
            this.f6761p0.setAlpha(1.0f);
            this.f6762q0.setEnabled(true);
        }
        x7(I.FLASH, false, false);
        this.G3.setAlpha(1.0f);
        if (!q0.T.f6907a.f7075h) {
            this.G3.setAlpha(0.33f);
        }
        x7(I.ISO, false, false);
        ArrayList arrayList = new ArrayList();
        this.i7.clear();
        C0569f c0569f2 = q0.T.f6907a;
        if (c0569f2.f7079j && c0569f2.f7083l) {
            int iIntValue4 = ((Integer) c0569f2.f7060b0.getLower()).intValue();
            int i7 = 0;
            int i8 = iIntValue4;
            while (iIntValue4 < ((Integer) q0.T.f6907a.f7060b0.getUpper()).intValue()) {
                arrayList.add(i7, Integer.toString(iIntValue4));
                this.i7.add(Integer.valueOf(iIntValue4));
                int iA0 = q0.T.A0(i7 + 2);
                i7++;
                i8 = iIntValue4;
                iIntValue4 = iA0;
            }
            if (((Integer) q0.T.f6907a.f7060b0.getUpper()).intValue() > i8) {
                arrayList.add(i7, Integer.toString(((Integer) q0.T.f6907a.f7060b0.getUpper()).intValue()));
                ArrayList arrayList2 = this.i7;
                Integer num2 = (Integer) q0.T.f6907a.f7060b0.getUpper();
                num2.intValue();
                arrayList2.add(num2);
            }
        }
        this.l1.setAdapter((ListAdapter) new q0.D(this.f6754i0, R.layout.rightbarexpandedlist_item, arrayList));
        this.I3.setAlpha(1.0f);
        C0569f c0569f3 = q0.T.f6907a;
        if (!c0569f3.f7079j && !c0569f3.f7081k) {
            this.I3.setAlpha(0.33f);
        }
        x7(I.WHITE_BALANCE, false, false);
        if (!q0.T.f6907a.f7074g0.contains(Integer.valueOf(q0.T.k0().f5523d))) {
            C0272a c0272aK0 = q0.T.k0();
            c0272aK0.f5523d = 1;
            q0.T.P1(C0286o.f5572H, c0272aK0);
            C0286o.f5572H = P7(c0272aK0);
            C0286o.f5642m.l("CurrentCameraMode", C0286o.f5572H);
        }
        this.H3.setAlpha(1.0f);
        if (!q0.T.f6907a.f7026L) {
            this.H3.setAlpha(0.33f);
        }
        x7(I.SHUTTER, false, false);
        ArrayList arrayList3 = new ArrayList();
        this.j7.clear();
        C0569f c0569f4 = q0.T.f6907a;
        if (c0569f4.f7083l && c0569f4.f7079j) {
            long jLongValue = ((Long) c0569f4.d().getUpper()).longValue();
            int i9 = 0;
            while (jLongValue > ((Long) q0.T.f6907a.d().getLower()).longValue()) {
                String strX = q0.T.x(jLongValue / 1.0E9d);
                if (jLongValue > ((Long) q0.T.f6907a.c().getUpper()).longValue()) {
                    strX = strX + "⁺";
                }
                arrayList3.add(i9, strX);
                this.j7.add(Long.valueOf(jLongValue));
                long jS0 = q0.T.S0(i9 + 2);
                i9++;
                jLongValue = jS0;
            }
        }
        this.B1.setAdapter((ListAdapter) new q0.D(this.f6754i0, R.layout.rightbarexpandedlist_item, arrayList3));
        this.J3.setAlpha(1.0f);
        C0569f c0569f5 = q0.T.f6907a;
        if (!c0569f5.f7083l && !c0569f5.f7085m) {
            this.J3.setAlpha(0.33f);
        }
        if (q0.T.f6907a.f7065d) {
            q0.T.Q(new View[]{this.f6749f1});
        } else {
            q0.T.J(new View[]{this.f6749f1});
        }
        if (this.r6) {
            r8();
        }
        this.S1.setText("3X");
        if (!C0286o.f5620d0 || !q0.T.f6907a.f7087n) {
            this.M1.setVisibility(8);
            x7(I.FOCUS, false, false);
            this.K3.setAlpha(0.33f);
            if (q0.T.f6907a.f7087n) {
                this.K3.setAlpha(1.0f);
            }
        }
        fd();
        this.j3.setText("" + ((int) C0286o.f5642m.d("USER_PREFS_CUSTOM_ASPECT_RATIO_WIDTH")));
        this.k3.setText("" + ((int) C0286o.f5642m.d("USER_PREFS_CUSTOM_ASPECT_RATIO_HEIGHT")));
        this.j3.setBackgroundTintList(ColorStateList.valueOf(C0286o.f5650q));
        this.k3.setBackgroundTintList(ColorStateList.valueOf(C0286o.f5650q));
        q0.T.Q1(this.j3, C0286o.f5650q);
        q0.T.Q1(this.k3, C0286o.f5650q);
        Yc(false);
    }

    public void l8() throws Resources.NotFoundException {
        Context context = this.f6754i0;
        String[] strArr = C0286o.f5622e;
        if (context.checkSelfPermission(strArr[0]) != 0) {
            N1(strArr, 1);
        } else {
            if (a()) {
                p8();
                return;
            }
            this.J5 = C0286o.f5574I;
            o(1);
            this.l7.E0(true, false);
        }
    }

    public void m() {
        cc();
        F7();
        if (C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1) {
            v7();
            w7();
        }
        this.a7 = new Date();
        this.b7 = new Timer();
        this.K2.setText("[0]");
        this.E2.setText("00:00:00");
        q0.T.J(new View[]{this.F2});
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setDuration(10000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setRepeatMode(-1);
        this.K1.startAnimation(rotateAnimation);
        if (C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1) {
            this.a3.setText("0.0 MB");
            this.a3.setVisibility(0);
            q0.T.L1(this.a3, this.f6754i0, T.f.UNSET, false);
            this.a3.setTypeface(Typeface.MONOSPACE);
        }
        this.V2.setVisibility(8);
        this.W2.setVisibility(8);
        this.b7.scheduleAtFixedRate(new u(), 200L, 100L);
    }

    public void m7() {
        this.f6749f1.setEnabled(false);
        this.F2.setEnabled(false);
        for (Button button : this.x6) {
            button.setEnabled(false);
            button.setAlpha(0.33f);
        }
        y7(false);
    }

    public void md(boolean z2) {
        if (z2 || C0286o.f5642m.e("USER_PREFS_LEVEL") == 0) {
            this.d2.setVisibility(8);
            this.g2.setVisibility(8);
            J j2 = this.l7;
            if (j2 != null) {
                j2.l0(false);
            }
        } else {
            this.d2.setVisibility(0);
            this.g2.setVisibility(8);
            this.h2.setVisibility(8);
            q0(R.string.level).length();
            if (C0286o.f5642m.e("USER_PREFS_LEVEL") == 2) {
                this.h2.setVisibility(0);
            }
            J j3 = this.l7;
            if (j3 != null) {
                j3.l0(true);
            }
        }
        this.e2.invalidate();
        this.f2.invalidate();
    }

    public void n7() {
        this.f6756k0 = true;
        this.f6755j0 = false;
        if (K() == null) {
            return;
        }
        this.c4.setLayoutTransition(null);
        this.b4.setLayoutTransition(null);
        this.d4.setLayoutTransition(null);
        this.V3.setLayoutTransition(null);
        this.k5.setLayoutTransition(null);
        c7();
        b7();
    }

    @Override // s0.L.c
    public void o(int i2) throws Resources.NotFoundException {
        int i3;
        if (this.f6754i0 == null) {
            if (K() == null) {
                return;
            } else {
                this.f6754i0 = K();
            }
        }
        C0286o.f5574I = i2;
        this.f6723F0.setIndex(i2);
        s0.r rVar = this.z7;
        if (rVar == null || !this.x5 || i2 == 0) {
            s0.e0 e0Var = this.A7;
            if (e0Var == null || !this.x5 || i2 == 1) {
                C0601E c0601e = this.B7;
                if (c0601e == null || !this.x5 || i2 == 2) {
                    s0.L l2 = this.C7;
                    if (l2 == null || !this.x5 || i2 == 4) {
                        C0613i c0613i = this.D7;
                        if (c0613i != null && this.x5 && i2 != 3) {
                            this.f6740W0.removeView(c0613i);
                            this.D7 = null;
                        }
                    } else {
                        this.f6740W0.removeView(l2);
                        this.C7 = null;
                    }
                } else {
                    this.f6740W0.removeView(c0601e);
                    this.B7 = null;
                }
            } else {
                this.f6740W0.removeView(e0Var);
                this.A7 = null;
            }
        } else {
            this.f6740W0.removeView(rVar);
            this.z7 = null;
        }
        this.S3.setVisibility(8);
        this.f6743Z0.setAlpha(1.0f);
        this.I1.setVisibility(8);
        this.I2.setVisibility(8);
        this.l3.setVisibility(8);
        this.e4.setVisibility(8);
        q0.T.R(this.f6743Z0, true);
        this.F2.setVisibility(0);
        this.G2.setVisibility(8);
        q0.T.J(new View[]{this.G2});
        this.K1.invalidate();
        this.v3.setVisibility(8);
        this.y3.setVisibility(8);
        this.f6734Q0.setTranslationX(r15.getWidth() * C0286o.f5574I);
        this.h4.setVisibility(8);
        this.H2.setVisibility(8);
        this.b5.setVisibility(8);
        this.k5.setVisibility(8);
        boolean z2 = (this.w5 || this.x5) ? false : true;
        if (z2) {
            this.f6744a1.setBackgroundColor(C0286o.f5652r);
        }
        int i4 = C0286o.f5574I;
        if (i4 == 0) {
            if (this.x5 && this.z7 == null) {
                s0.r rVar2 = new s0.r(this.f6754i0, this);
                this.z7 = rVar2;
                this.f6740W0.addView(rVar2, 0);
                this.z7.getLayoutParams().width = -1;
                this.z7.getLayoutParams().height = -1;
            }
            r8();
            if (this.x5) {
                this.v3.setVisibility(8);
                this.y3.setVisibility(8);
                C0569f c0569f = q0.T.f6907a;
                if (c0569f.f7008C || c0569f.f7024K) {
                    this.v3.setVisibility(0);
                }
                this.l3.setVisibility(0);
            }
        } else if (i4 == 1) {
            if (this.x5 && this.A7 == null) {
                s0.e0 e0Var2 = new s0.e0(this.f6754i0, this);
                this.A7 = e0Var2;
                this.f6740W0.addView(e0Var2, 0);
                this.A7.getLayoutParams().width = -1;
                this.A7.getLayoutParams().height = -1;
            }
            q8();
            this.F2.setVisibility(8);
            this.G2.setVisibility(0);
            this.I1.setVisibility(0);
            q0.T.Q(new View[]{this.I1});
            if (!q0.T.f6907a.f7020I) {
                q0.T.J(new View[]{this.I1});
            }
            this.I2.setVisibility(0);
            if (C0286o.f5642m.b("MUTE_VIDEO")) {
                this.b5.setVisibility(0);
                q0.T.L1(this.b5, this.f6754i0, T.f.SET, false);
                this.c5.setTypeface(Typeface.MONOSPACE);
            }
            if (q0.T.f6907a.f7010D) {
                this.k5.setVisibility(0);
            }
            this.f6743Z0.setAlpha(0.0f);
            if (this.w5) {
                this.f6743Z0.setAlpha(0.33f);
            }
            q0.T.R(this.f6743Z0, false);
            if (z2) {
                this.f6744a1.setBackgroundColor(0);
            }
            if (this.x5) {
                this.v3.setVisibility(8);
                this.y3.setVisibility(8);
                this.l3.setVisibility(0);
                this.h4.setVisibility(0);
                c();
            }
            if (Pd()) {
                this.j5.setVisibility(0);
            } else {
                this.j5.setVisibility(8);
            }
        } else if (i4 == 2) {
            if (!q0.T.f6907a.i()) {
                this.S3.setVisibility(0);
            } else if (this.x5) {
                if (this.B7 == null) {
                    C0601E c0601e2 = new C0601E(this.f6754i0, this);
                    this.B7 = c0601e2;
                    this.f6740W0.addView(c0601e2, 0);
                    this.B7.getLayoutParams().width = -1;
                    this.B7.getLayoutParams().height = -1;
                }
                this.v3.setVisibility(8);
                this.y3.setVisibility(8);
                this.l3.setVisibility(0);
                if (q0.T.f6907a.f7086m0.f6958k && this.y7 < 0) {
                    this.y7 = C0286o.f5642m.e("LENS_MODE");
                    C0286o.f5642m.l("LENS_MODE", C0286o.f.LEGACY.d());
                }
            }
            if (this.x5) {
                this.h4.setVisibility(0);
                c();
            }
            q8();
            this.F2.setVisibility(8);
            this.G2.setVisibility(0);
            this.I1.setVisibility(0);
            q0.T.Q(new View[]{this.I1});
            if (!q0.T.f6907a.f7020I) {
                q0.T.J(new View[]{this.I1});
            }
            this.I2.setVisibility(0);
            if (C0286o.f5642m.b("MUTE_VIDEO")) {
                this.b5.setVisibility(0);
            }
            if (q0.T.f6907a.f7010D) {
                this.k5.setVisibility(0);
            }
            this.f6743Z0.setAlpha(0.0f);
            if (this.w5) {
                this.f6743Z0.setAlpha(0.33f);
            }
            q0.T.R(this.f6743Z0, false);
            if (z2) {
                this.f6744a1.setBackgroundColor(0);
            }
            if (Pd()) {
                this.j5.setVisibility(0);
            } else {
                this.j5.setVisibility(8);
            }
        } else if (i4 == 3) {
            if (this.x5 && this.D7 == null) {
                C0613i c0613i2 = new C0613i(this.f6754i0, this);
                this.D7 = c0613i2;
                this.f6740W0.addView(c0613i2, 0);
                this.D7.getLayoutParams().width = -1;
                this.D7.getLayoutParams().height = -1;
            }
            r8();
        } else if (i4 == 4) {
            if (this.x5) {
                if (this.C7 == null) {
                    s0.L l3 = new s0.L(this.f6754i0, this);
                    this.C7 = l3;
                    this.f6740W0.addView(l3, 0);
                    this.C7.getLayoutParams().width = -1;
                    this.C7.getLayoutParams().height = -1;
                }
                this.H2.setVisibility(0);
                this.h4.setVisibility(0);
                c();
            }
            this.l3.setVisibility(0);
            q8();
            if (C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1 && q0.T.f6907a.f7010D) {
                this.k5.setVisibility(0);
            }
            this.f6743Z0.setAlpha(0.0f);
            if (this.w5) {
                this.f6743Z0.setAlpha(0.33f);
            }
            q0.T.R(this.f6743Z0, false);
        }
        if (C0286o.f5574I != 2 && (i3 = this.y7) >= 0) {
            if (q0.T.f6907a.f7086m0.f6958k) {
                C0286o.f5642m.l("LENS_MODE", i3);
            }
            this.y7 = -1;
        }
        D(false);
        i();
        b();
        kd(false);
        v7();
        w7();
        ze();
        cc();
        ud();
        od();
        C0272a c0272aK0 = q0.T.k0();
        int i5 = c0272aK0.f5521b;
        if ((i5 != 0 || c0272aK0.f5522c == 0) && (i5 == 0 || c0272aK0.f5522c != 0)) {
            return;
        }
        int i6 = C0286o.f5574I;
        if (i6 == 1 || i6 == 2 || i6 == 3 || (i6 == 4 && C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1)) {
            y9();
        }
    }

    public void o7() throws Resources.NotFoundException {
        this.f6755j0 = true;
        Hc();
        FrameLayout frameLayout = this.k7;
        if (frameLayout != null) {
            this.f6758m0.removeView(frameLayout);
            this.k7 = null;
        }
        this.Y5 = new Date(System.currentTimeMillis() + 250);
        if (this.p7) {
            this.v5.postDelayed(new Runnable() { // from class: p0.n3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6571a.Q8();
                }
            }, 350L);
        }
        if (!C0286o.f5642m.b("HAS_RUN_CONFIGURATOR") || !C0286o.f5642m.b("HAS_RUN_CONFIGURATORv2_1")) {
            C7();
        }
        if (Z7() == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.f6724G0.findViewWithTag("BLUR_VIEW_PARENT_TAG");
        if (viewGroup == null) {
            FrameLayout frameLayout2 = new FrameLayout(this.f6754i0);
            frameLayout2.setBackgroundColor(0);
            frameLayout2.setTag("BLUR_VIEW_PARENT_TAG");
            this.f6724G0.addView(frameLayout2);
            dc();
        } else if (viewGroup.findViewWithTag("BLUR_VIEW_TAG") != null) {
            this.v5.postDelayed(new Runnable() { // from class: p0.o3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6580a.R8();
                }
            }, 350L);
        }
        this.v5.postDelayed(new Runnable() { // from class: p0.p3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6589a.S8();
            }
        }, 350L);
        this.f6726I0.setVisibility(0);
        this.f6744a1.setVisibility(0);
        this.T3.setVisibility(0);
        this.f6761p0.setVisibility(0);
        this.f6763r0.setVisibility(0);
        if (C0286o.f5639k0 == 1.0f && this.X1.getVisibility() != 8) {
            this.X1.setVisibility(8);
        }
        this.X1.setAlpha(0.0f);
        this.f6758m0.findViewById(R.id.texture).setVisibility(0);
        if (C0286o.f5583M0) {
            this.f6758m0.findViewById(R.id.texture).setVisibility(4);
        }
        C0569f c0569f = q0.T.f6907a;
        if (c0569f.f7077i) {
            Math.abs(c0569f.f7102u0 - c0569f.f7100t0);
            q0.T.f6907a.f7098s0.doubleValue();
        }
        C0286o.f5651q0 = false;
        if (y8()) {
            C0286o.f5651q0 = true;
        }
        Sc();
        qe(false);
        Ad();
        yd();
        zd();
        f8();
        le(false);
        md(false);
        pe(false);
        id();
        ud();
        be(null);
        this.v5.post(new Runnable() { // from class: p0.q3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6595a.T8();
            }
        });
        if (C0286o.f5655s0) {
            if (C0286o.f5642m.b("ROTATION_LOCK")) {
                this.l7.i(C0286o.f5642m.e("ROTATION_LOCK_ORIENTATON"));
            } else {
                this.l7.i(-1);
            }
        }
        gd();
        if (C0286o.f5642m.b("USER_PREFS_MAX_BRIGHTNESS") && !this.l7.v()) {
            C0286o.f5642m.i("USER_PREFS_MAX_BRIGHTNESS", false);
        }
        ve();
        q0.T.Q(new View[]{this.F2});
        if (!a() || (q0.T.f6907a.f7046V && C0286o.f())) {
            for (Button button : this.x6) {
                button.setEnabled(true);
                button.setAlpha(1.0f);
            }
        }
        this.Q7 = "";
        boolean z2 = q0.T.f6907a.f7046V;
        if (!z2 || (z2 && !C0286o.f())) {
            ld(false);
        } else {
            ld(true);
        }
        this.f6751g1.f4347g = q0.T.q0();
        GradientDrawable gradientDrawable = (GradientDrawable) k0().getDrawable(R.drawable.onscreenbutton_neutral, null).getConstantState().newDrawable().mutate();
        gradientDrawable.setStroke(0, (int) (C0286o.f5646o * C0286o.f5665x0));
        this.C2.setBackground(gradientDrawable);
        this.l7.x();
        this.f5.setProgress(1.0f);
        this.f5.setTickColor(AbstractC0630a.j(C0286o.f5646o, 52));
        this.e5.setProgress(0.0f);
        this.e5.setTickColor(C0286o.f5560B);
        this.f5.f4311k = true;
        this.h5.setProgress(1.0f);
        this.h5.setTickColor(AbstractC0630a.j(C0286o.f5646o, 52));
        this.g5.setProgress(0.0f);
        this.g5.setTickColor(C0286o.f5560B);
        this.h5.f4311k = true;
        Zc(C0286o.f5642m.e("CurrentCameraMode"), false);
        o(C0286o.f5574I);
        int i2 = C0286o.f5572H;
        if (i2 == 3 || i2 == 4) {
            dd(q0.T.k0().f5526g, false);
        } else {
            dd(C0286o.f5642m.d("EC_PERCENT_FLOAT_VALUE"), false);
        }
        boolean z3 = C0286o.f5642m.e("RESUME_SETTINGS") == 2 || (C0286o.f5642m.e("RESUME_SETTINGS") == 0 && new Date().getTime() - C0286o.f5642m.f("TIME_USER_LEFT_APP") > C0286o.f5611a0);
        if (C0286o.f5629g0 && !z3) {
            hd(C0286o.f5632h0, true);
        } else if (C0286o.f5620d0) {
            this.v5.postDelayed(new Runnable() { // from class: p0.s3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6611a.U8();
                }
            }, 350L);
            I7();
        } else {
            this.v5.postDelayed(new Runnable() { // from class: p0.t3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6616a.M8();
                }
            }, 350L);
            Rc();
        }
        if (C0286o.f5635i0 != C0286o.b.SPOT || z3) {
            Qc();
        } else {
            b8(C0286o.f5637j0);
        }
        if (!z3 || a() || A8() || E8() || this.K7 != null) {
            if (C0286o.f5639k0 > 1.0f) {
                this.v5.post(new Runnable() { // from class: p0.u3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6622a.N8();
                    }
                });
            }
            if (C0286o.f() || C0286o.f5639k0 > 1.0f) {
                o8(0.0f, true, false);
            } else {
                o8(-1.0f, true, false);
                this.v5.post(new Runnable() { // from class: p0.v3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6630a.O8();
                    }
                });
            }
        } else {
            C0286o.f5639k0 = 1.0f;
            o8(0.0f, true, false);
        }
        h8();
        J j2 = this.l7;
        if (j2 != null) {
            j2.d();
        }
        this.f6718A0.invalidate();
        this.f6721D0.invalidate();
        this.P2.invalidate();
        this.Q2.invalidate();
        this.R2.setIndeterminateTintList(ColorStateList.valueOf(C0286o.f5650q));
        this.R2.setProgressTintList(ColorStateList.valueOf(C0286o.f5650q));
        this.S2.invalidate();
        this.T2.invalidate();
        this.U2.invalidate();
        this.V2.invalidate();
        this.W2.invalidate();
        this.a3.invalidate();
        this.X2.invalidate();
        this.Y2.invalidate();
        this.Z2.invalidate();
        this.b3.invalidate();
        this.f6734Q0.setBackgroundColor(AbstractC0630a.j(C0286o.f5650q, 127));
        this.g3.setBackground(new C0605a());
        this.h2.getChildAt(0).setBackgroundColor(C0286o.f5560B);
        this.h2.getChildAt(1).setBackgroundColor(C0286o.f5560B);
        q0.T.L1(this.f6739V0, this.f6754i0, T.f.SET, false);
        this.F1.setTypeface(Typeface.MONOSPACE);
        this.f6737T0.setBackgroundColor(C0286o.f5562C);
        this.j2.setIndeterminateTintList(ColorStateList.valueOf(C0286o.f5650q));
        this.f6756k0 = false;
        if (!C0286o.f5595S0) {
            this.v5.postDelayed(new Runnable() { // from class: p0.w3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6638a.P8();
                }
            }, 500L);
        }
        C0286o.f5655s0 = false;
    }

    public void o8(float f2, boolean z2, boolean z3) {
        Bd(C0286o.f5639k0 + f2, z2, z3);
    }

    public void od() {
        this.i4.setVisibility(8);
        int i2 = C0286o.f5574I;
        if ((i2 == 1 || i2 == 2) && (C0286o.f5651q0 || C0286o.f5653r0)) {
            this.i4.setVisibility(0);
        }
        this.v5.postDelayed(new Runnable() { // from class: p0.T4
            @Override // java.lang.Runnable
            public final void run() {
                this.f6330a.P9();
            }
        }, 250L);
    }

    public void p8() {
        ViewCameraButton viewCameraButton;
        if (H7() && (viewCameraButton = this.K1) != null) {
            viewCameraButton.performClick();
        }
    }

    public void pd() {
        int iH0 = q0.T.H0(this.f6754i0);
        if (!q0.T.m1(this.C5)) {
            ViewGroup.LayoutParams layoutParams = this.e3.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = (int) Math.max((iH0 + ((int) q0.T.y(U7))) - ((int) q0.T.y(3.0f)), C0286o.f5598U);
            this.e3.setLayoutParams(layoutParams);
            this.e3.setVisibility(0);
            this.f3.setVisibility(8);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.f3.getLayoutParams();
        layoutParams2.width = (int) Math.max((iH0 + ((int) q0.T.y(U7))) - ((int) q0.T.y(3.0f)), C0286o.f5598U);
        layoutParams2.height = -1;
        layoutParams2.gravity = 5;
        if (this.C5 == 8) {
            layoutParams2.gravity = 3;
        }
        this.f3.setLayoutParams(layoutParams2);
        this.e3.setVisibility(8);
        this.f3.setVisibility(0);
    }

    public void q7() {
        C0286o.f5630g1 = true;
        C0286o.f5605X0 = ((int) C0286o.f5603W0.stream().count()) - 1;
    }

    @Override // q0.C0564a.c
    public void r() {
        C0286o.f5653r0 = false;
        int i2 = C0286o.f5574I;
        if (i2 == 1 || i2 == 2) {
            this.l7.E0(false, true);
            od();
            Toast.makeText(this.f6754i0, k0().getString(R.string.bluetooth_mic_disconnected), 0).show();
        }
    }

    public void re(Bitmap bitmap, String str, boolean z2) {
        if (!C0286o.f5588P || C0286o.f5587O0) {
            if ((!this.M7.equals(str) || str.equals("")) && this.l7 != null) {
                this.M7 = str;
                this.i2.setAlpha(1.0f);
                this.i2.clearAnimation();
                this.i2.setVisibility(0);
                if (this.l7.F0() == 0) {
                    this.k2.setAlpha(1.0f);
                    this.j2.setIndeterminate(false);
                    this.j2.setVisibility(8);
                }
                if (bitmap != null) {
                    this.i2.setPadding(0, 0, 0, 0);
                    this.i2.setImageBitmap(null);
                    this.i2.setImageBitmap(bitmap);
                    if (z2) {
                        a7(this.i2);
                    } else {
                        this.i2.animate().alpha(1.0f).setDuration(200L).withLayer();
                    }
                } else {
                    this.i2.animate().alpha(1.0f).setDuration(200L).withLayer();
                    ImageView imageView = this.i2;
                    int i2 = this.f6750g0;
                    imageView.setPadding(i2, i2, i2, i2);
                    if (C0280i.l().o() == 0) {
                        this.i2.setImageBitmap(null);
                    }
                }
                ye();
            }
        }
    }

    @Override // s0.r.b
    public void t() {
        q0.T.L1(this.v3, this.f6754i0, T.f.UNSET, false);
        this.w3.setText(q0(R.string.off).toUpperCase());
        if (C0286o.f5642m.e("IMAGE_PLUS") == 1) {
            q0.T.L1(this.v3, this.f6754i0, T.f.SET, false);
            this.w3.setText(q0(R.string.auto).toUpperCase());
        }
        this.x3.setTextSize(7.0f);
        if (this.x3.getText().length() == 9) {
            this.x3.setTextSize(6.0f);
        } else if (this.x3.getText().length() > 9) {
            this.x3.setTextSize(5.5f);
        }
        this.w3.setTypeface(Typeface.DEFAULT_BOLD);
        this.x3.setTypeface(Typeface.MONOSPACE);
    }

    public void t7(boolean z2) {
        r7();
    }

    public void t8() {
        this.R2.setVisibility(8);
        this.K1.setEnabled(true);
        this.F2.setEnabled(true);
        if (q0.T.f6907a.f7065d) {
            this.f6749f1.setEnabled(true);
        }
    }

    /* renamed from: u8, reason: merged with bridge method [inline-methods] */
    public void l9() {
        if (this.y5) {
            if (this.A5) {
                this.v5.postDelayed(new Runnable() { // from class: p0.S3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6323a.l9();
                    }
                }, 100L);
                return;
            }
            q0.T.e2(this.l4, this.f6754i0, a(), false);
            this.A5 = true;
            this.y5 = false;
            this.x7.clearAnimation();
            this.x7.setTranslationY(0.0f);
            this.x7.animate().translationY(-q0.T.y(312.0f)).setDuration(C0286o.f5606Y).setInterpolator(new DecelerateInterpolator(1.25f)).withLayer().withEndAction(new Runnable() { // from class: p0.T3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6329a.m9();
                }
            });
            View viewFindViewWithTag = this.f6758m0.findViewWithTag("SETTINGS_PANEL_TEMP_VIEW_TAG");
            if (viewFindViewWithTag != null) {
                viewFindViewWithTag.clearAnimation();
                viewFindViewWithTag.animate().alpha(0.0f).setDuration(C0286o.f5606Y).withLayer().withEndAction(new Runnable() { // from class: p0.U3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6338a.n9();
                    }
                });
            }
        }
    }

    public void uc() {
        x();
        this.b3.setVisibility(0);
    }

    public void ue(TotalCaptureResult totalCaptureResult, CameraCharacteristics cameraCharacteristics, long j2) throws Resources.NotFoundException {
        Float f2;
        int i2;
        String str;
        AbstractActivityC0157u abstractActivityC0157uK = K();
        if (abstractActivityC0157uK == null || this.K7 != null || !this.f6755j0 || this.f6756k0) {
            return;
        }
        int i3 = 1;
        if (totalCaptureResult == null || cameraCharacteristics == null) {
            cd(this.G3, q0(R.string.flash_abbrev).toUpperCase() + "   ", C0286o.q1, true);
            cd(this.I3, "ISO", C0286o.r1, false);
            cd(this.J3, "SHR", C0286o.r1, false);
            cd(this.K3, "AF", C0286o.r1, false);
            cd(this.H3, "WB", C0286o.r1, false);
            this.E7 = q0(R.string.flash_abbrev).toUpperCase() + "   ";
            this.F7 = "WB";
            this.G7 = "ISO";
            this.H7 = "SHR";
            this.I7 = "AF";
            return;
        }
        if (new Date().getTime() - this.J7.getTime() >= S7()) {
            this.J7 = new Date();
            n0.S s2 = this.x7;
            if (s2 != null && this.y5) {
                s2.g0();
            }
            if (this.I5) {
                try {
                    str = "" + k0().getString(R.string.app_name) + " " + abstractActivityC0157uK.getPackageManager().getPackageInfo(abstractActivityC0157uK.getPackageName(), 0).versionName;
                } catch (PackageManager.NameNotFoundException unused) {
                    str = "";
                }
                this.D2.setText((str + "\n" + Build.MANUFACTURER + " " + Build.MODEL + " (" + Build.DEVICE + ")") + "\nSDK " + Build.VERSION.SDK_INT);
            }
        }
        ie();
        De(totalCaptureResult);
        ne(totalCaptureResult, cameraCharacteristics);
        xe(totalCaptureResult, cameraCharacteristics);
        ke();
        if (!q0.T.f6907a.f7046V || Build.VERSION.SDK_INT < 30 || !C0286o.f() || (f2 = (Float) totalCaptureResult.get(CaptureResult.CONTROL_ZOOM_RATIO)) == null) {
            return;
        }
        Iterator it = q0.T.Y(q0.T.f6907a.f7007B0).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            T.j jVar = (T.j) it.next();
            if (jVar.c()) {
                i3 = jVar.f6952e;
                break;
            }
        }
        Float fValueOf = Float.valueOf(1.0E8f);
        Iterator it2 = q0.T.Y(q0.T.f6907a.f7007B0).iterator();
        String str2 = "";
        while (it2.hasNext()) {
            T.j jVar2 = (T.j) it2.next();
            if (jVar2.f6957j && C0286o.f() && jVar2.f6954g == C0286o.f5576J) {
                float fMin = Math.min(q0.T.f6907a.f7106w0, jVar2.f6952e / i3);
                if (fMin - 0.01f <= f2.floatValue()) {
                    if (f2.floatValue() - fMin < fValueOf.floatValue()) {
                        fValueOf = Float.valueOf(f2.floatValue() - fMin);
                        str2 = jVar2.f6949b;
                    } else {
                        T.j jVarB = q0.T.f6907a.b();
                        if (jVarB.c() && jVarB.f6949b.equals(jVar2.f6949b) && f2.floatValue() - fMin <= fValueOf.floatValue()) {
                            fValueOf = Float.valueOf(f2.floatValue() - fMin);
                            str2 = jVar2.f6949b;
                        }
                    }
                }
            }
        }
        if (q0.T.C0(str2, q0.T.f6907a.f7007B0) != null) {
            Float f3 = (Float) this.n7.get("" + q0.T.f6907a.f7110y0);
            if (f3 != null) {
                float fFloatValue = f3.floatValue();
                C0569f c0569f = q0.T.f6907a;
                if (fFloatValue < c0569f.f7104v0 && !c0569f.b().c()) {
                    str2 = q0.T.f6907a.f7056a;
                }
            }
        }
        if (str2.equals("")) {
            Iterator it3 = q0.T.Y(q0.T.f6907a.f7007B0).iterator();
            int i4 = 99999999;
            while (it3.hasNext()) {
                T.j jVar3 = (T.j) it3.next();
                if (jVar3.f6957j && C0286o.f() && (i2 = jVar3.f6952e) < i4) {
                    str2 = jVar3.f6949b;
                    i4 = i2;
                }
            }
        }
        if (str2.equals("") || str2.equals(this.Q7)) {
            return;
        }
        for (Button button : this.x6) {
            if (button.getTag() != null) {
                String string = button.getTag().toString();
                if (string != null && string.equals(str2)) {
                    q0.T.L1(button, this.f6754i0, T.f.SET, false);
                    button.setTypeface(Typeface.MONOSPACE);
                } else if (string != null && string.equals(this.Q7)) {
                    q0.T.L1(button, this.f6754i0, T.f.UNSET, false);
                    button.setTypeface(Typeface.MONOSPACE);
                }
            }
        }
        this.Q7 = str2;
    }

    public void vc() {
        this.b4.setLayoutTransition(null);
        if (this.b3.getVisibility() != 8) {
            this.b3.setVisibility(8);
        }
        this.v5.post(new Runnable() { // from class: p0.Q3
            @Override // java.lang.Runnable
            public final void run() {
                this.f6309a.o9();
            }
        });
    }

    public void w8() {
        if (this.f6756k0 || !this.f6755j0 || this.w5 || this.x5 || this.y5) {
            return;
        }
        C0569f c0569f = q0.T.f6907a;
        if (c0569f.f7077i) {
            Rational rational = c0569f.f7098s0;
            if (rational == null || rational.isZero() || rational.isNaN()) {
                rational = Rational.ZERO;
            }
            if (rational.isZero()) {
                return;
            }
            float fD = C0286o.f5642m.d("EC_PERCENT_FLOAT_VALUE");
            int i2 = C0286o.f5572H;
            if (i2 == 3 || i2 == 4) {
                fD = q0.T.k0().f5526g;
            }
            C0569f c0569f2 = q0.T.f6907a;
            float fAbs = Math.abs(c0569f2.f7102u0 - c0569f2.f7100t0);
            int iRound = Math.round(fD * fAbs) + 1;
            if (iRound > fAbs) {
                iRound = (int) fAbs;
            }
            dd(iRound / fAbs, false);
        }
    }

    public void wc() {
        F7();
        q0.T.J(new View[]{this.F2});
        if (q0.T.f6917k[C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_TIME_INDEX")] < 9999) {
            this.K1.a();
            this.K1.setCountdownPercent(0.0f);
        }
        if (r0[C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_TIME_INDEX")] * 1000 >= 9999000.0f) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setDuration(10000L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setFillAfter(true);
            rotateAnimation.setRepeatMode(-1);
            this.K1.startAnimation(rotateAnimation);
            this.M2.setAlpha(0.0f);
            this.N2.setAlpha(0.0f);
        }
        this.Z6 = new Date();
        Timer timer = new Timer();
        this.Y6 = timer;
        timer.scheduleAtFixedRate(new t(), 0L, 33L);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void wd(boolean r23) {
        /*
            Method dump skipped, instructions count: 902
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.x5.wd(boolean):void");
    }

    @Override // s0.C0613i.b
    public void x() {
        float f2 = q0.T.f6917k[C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_TIME_INDEX")];
        this.d3.setText("∞");
        if (f2 < 9999.0f) {
            TextView textView = this.d3;
            StringBuilder sb = new StringBuilder();
            sb.append(String.format(f2 < 10.0f ? "%.1f" : "%.0f", Float.valueOf(f2)));
            sb.append(" ");
            sb.append(q0(R.string.seconds_abbrev).toUpperCase());
            textView.setText(sb.toString());
        }
    }

    public void xc() {
        Timer timer = this.Y6;
        if (timer != null) {
            timer.cancel();
        }
        this.Y6 = null;
        this.K1.clearAnimation();
        this.M2.setAlpha(1.0f);
        this.N2.setAlpha(1.0f);
        this.K1.setCountdownPercent(0.0f);
        this.K1.b();
        x();
        Mc();
        q0.T.Q(new View[]{this.F2});
    }

    /* renamed from: xd, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void Y9() {
        if (!this.f6756k0) {
            if (this.f6758m0.getWidth() == this.f6758m0.getHeight()) {
                cc();
                qe(false);
            } else {
                int i2 = this.C5;
                if (i2 == 0 || i2 == 8) {
                    if (this.f6758m0.getWidth() < this.f6758m0.getHeight()) {
                        this.v5.post(new Runnable() { // from class: p0.Y4
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f6372a.X9();
                            }
                        });
                        return;
                    } else {
                        cc();
                        qe(false);
                    }
                } else if (this.f6758m0.getWidth() > this.f6758m0.getHeight()) {
                    this.v5.post(new Runnable() { // from class: p0.Z4
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6378a.Y9();
                        }
                    });
                    return;
                } else {
                    cc();
                    qe(false);
                }
            }
        }
        q0.T.a2((AbstractActivityC0157u) this.f6754i0);
    }

    @Override // q0.C0564a.c
    public void y() {
        C0286o.f5653r0 = true;
        int i2 = C0286o.f5574I;
        if (i2 == 1 || i2 == 2) {
            this.l7.E0(false, true);
            od();
            Toast.makeText(this.f6754i0, k0().getString(R.string.bluetooth_mic_conected), 0).show();
        }
    }

    public void ye() {
        long blockSizeLong;
        if (K() == null) {
            return;
        }
        try {
            StatFs statFs = new StatFs(AbstractC0578o.b(K()).getPath());
            blockSizeLong = statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        } catch (Exception unused) {
            blockSizeLong = -1;
        }
        if (blockSizeLong <= 0) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("-- GB");
            spannableStringBuilder.setSpan(new TypefaceSpan(C0286o.r1), 0, 5, 33);
            spannableStringBuilder.setSpan(new ScaleXSpan(0.5f), 2, 3, 33);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(AbstractC0630a.j(C0286o.t1, 64)), 0, 5, 33);
            this.A3.setText(spannableStringBuilder);
            return;
        }
        String[] strArr = {"B", "kB", "MB", "GB", "TB"};
        double d2 = blockSizeLong;
        int iLog10 = (int) (Math.log10(d2) / Math.log10(1024.0d));
        if (iLog10 >= 5) {
            iLog10 = 4;
        }
        StringBuilder sb = new StringBuilder();
        double d3 = iLog10;
        sb.append((int) (d2 / Math.pow(1024.0d, d3)));
        sb.append(" ");
        sb.append(strArr[iLog10]);
        String string = sb.toString();
        if (d2 / Math.pow(1024.0d, d3) < 100.0d) {
            string = String.format("%.1f", Double.valueOf(d2 / Math.pow(1024.0d, d3))) + " " + strArr[iLog10];
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string);
        spannableStringBuilder2.setSpan(new TypefaceSpan(C0286o.r1), 0, string.length(), 33);
        spannableStringBuilder2.setSpan(new ScaleXSpan(0.5f), (string.length() - strArr[iLog10].length()) - 1, string.length() - strArr[iLog10].length(), 33);
        this.A3.setText(spannableStringBuilder2);
    }

    public void zc() {
        Rc();
        Qc();
    }

    public void zd() {
        int i2 = q0.T.Q0(this.f6754i0).x;
        int i3 = q0.T.Q0(this.f6754i0).y;
        if (q0.T.m1(this.C5)) {
            i2 -= this.W5;
        } else {
            i3 -= this.X5;
        }
        Rect rectF = q0.T.F(i2, i3, this.C5, false, D8());
        ViewGroup.LayoutParams layoutParams = this.f6725H0.getLayoutParams();
        layoutParams.width = rectF.width();
        layoutParams.height = rectF.height();
        this.f6725H0.setLayoutParams(layoutParams);
        this.f6725H0.setTranslationX(0.0f);
        this.f6725H0.setTranslationY(0.0f);
        if (q0.T.m1(this.C5)) {
            this.f6725H0.setTranslationX(this.t7);
        } else {
            this.f6725H0.setTranslationY(this.t7);
        }
    }
}
