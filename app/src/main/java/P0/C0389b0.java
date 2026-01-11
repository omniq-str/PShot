package p0;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ColorMatrix;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraExtensionCharacteristics;
import android.hardware.camera2.CameraExtensionSession;
import android.hardware.camera2.CameraExtensionSession$ExtensionCaptureCallback;
import android.hardware.camera2.CameraExtensionSession$StateCallback;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureFailure;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.ColorSpaceTransform;
import android.hardware.camera2.params.DynamicRangeProfiles;
import android.hardware.camera2.params.MeteringRectangle;
import android.hardware.camera2.params.OutputConfiguration;
import android.hardware.camera2.params.RggbChannelVector;
import android.hardware.camera2.params.SessionConfiguration;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.location.Location;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractActivityC0157u;
import androidx.fragment.app.Fragment;
import com.riseupgames.proshot2.R;
import com.riseupgames.proshot2.ViewHistogram;
import com.riseupgames.proshot2.views.AutoFitTextureView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import n0.C0280i;
import n0.C0286o;
import q0.AbstractC0570g;
import q0.AbstractC0578o;
import q0.C0562A;
import q0.C0569f;
import q0.ExecutorC0579p;
import q0.RunnableC0581s;
import q0.T;
import r0.C0591b;
import r0.InterfaceC0594e;
import r0.InterfaceC0595f;
import r0.RunnableC0593d;

/* renamed from: p0.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0389b0 extends Fragment implements C0562A.d {
    private static int d2 = 2200;
    private static int e2 = 1440;
    private static final int f2;
    private static final int g2;

    /* renamed from: A0, reason: collision with root package name */
    private Handler f6387A0;

    /* renamed from: B0, reason: collision with root package name */
    private HandlerThread f6388B0;

    /* renamed from: C0, reason: collision with root package name */
    private Handler f6389C0;

    /* renamed from: D0, reason: collision with root package name */
    private ImageReader f6390D0;

    /* renamed from: E0, reason: collision with root package name */
    private ImageReader f6391E0;

    /* renamed from: F0, reason: collision with root package name */
    private CaptureRequest.Builder f6392F0;
    private int F1;

    /* renamed from: G0, reason: collision with root package name */
    private CaptureRequest f6393G0;

    /* renamed from: H0, reason: collision with root package name */
    private CameraCharacteristics f6394H0;

    /* renamed from: I0, reason: collision with root package name */
    private CameraExtensionCharacteristics f6395I0;

    /* renamed from: e1, reason: collision with root package name */
    private InterfaceC0595f f6417e1;

    /* renamed from: f0, reason: collision with root package name */
    private r f6418f0;

    /* renamed from: f1, reason: collision with root package name */
    private Surface f6419f1;

    /* renamed from: k0, reason: collision with root package name */
    private int f6426k0;

    /* renamed from: l0, reason: collision with root package name */
    private int f6427l0;

    /* renamed from: m0, reason: collision with root package name */
    private String f6428m0;

    /* renamed from: n0, reason: collision with root package name */
    private String f6429n0;

    /* renamed from: o0, reason: collision with root package name */
    private AutoFitTextureView f6430o0;

    /* renamed from: p0, reason: collision with root package name */
    private AutoFitTextureView f6431p0;
    private Surface p1;

    /* renamed from: q0, reason: collision with root package name */
    private CameraCaptureSession f6432q0;

    /* renamed from: r0, reason: collision with root package name */
    private CameraExtensionSession f6433r0;
    private Size r1;

    /* renamed from: s0, reason: collision with root package name */
    private CameraDevice f6434s0;

    /* renamed from: x0, reason: collision with root package name */
    private HandlerThread f6439x0;

    /* renamed from: y0, reason: collision with root package name */
    private Handler f6440y0;

    /* renamed from: z0, reason: collision with root package name */
    private HandlerThread f6441z0;

    /* renamed from: g0, reason: collision with root package name */
    private long f6420g0 = 0;

    /* renamed from: h0, reason: collision with root package name */
    private Rect f6422h0 = new Rect();

    /* renamed from: i0, reason: collision with root package name */
    private Date f6424i0 = new Date();

    /* renamed from: j0, reason: collision with root package name */
    private Date f6425j0 = new Date();

    /* renamed from: t0, reason: collision with root package name */
    int f6435t0 = 0;

    /* renamed from: u0, reason: collision with root package name */
    int f6436u0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    boolean f6437v0 = false;

    /* renamed from: w0, reason: collision with root package name */
    private Size f6438w0 = new Size(1920, 1080);

    /* renamed from: J0, reason: collision with root package name */
    private LinkedHashMap f6396J0 = new LinkedHashMap();

    /* renamed from: K0, reason: collision with root package name */
    private int f6397K0 = 0;

    /* renamed from: L0, reason: collision with root package name */
    private int f6398L0 = 0;

    /* renamed from: M0, reason: collision with root package name */
    private Date f6399M0 = new Date();

    /* renamed from: N0, reason: collision with root package name */
    boolean f6400N0 = false;

    /* renamed from: O0, reason: collision with root package name */
    boolean f6401O0 = false;

    /* renamed from: P0, reason: collision with root package name */
    int f6402P0 = 0;

    /* renamed from: Q0, reason: collision with root package name */
    int f6403Q0 = 256;

    /* renamed from: R0, reason: collision with root package name */
    int[] f6404R0 = {256, 35, 1212500294};

    /* renamed from: S0, reason: collision with root package name */
    T.i f6405S0 = T.i.NOT_FOCUSED;

    /* renamed from: T0, reason: collision with root package name */
    private int f6406T0 = 500;

    /* renamed from: U0, reason: collision with root package name */
    boolean f6407U0 = false;

    /* renamed from: V0, reason: collision with root package name */
    private float f6408V0 = 1.0f;

    /* renamed from: W0, reason: collision with root package name */
    boolean f6409W0 = false;

    /* renamed from: X0, reason: collision with root package name */
    boolean f6410X0 = false;

    /* renamed from: Y0, reason: collision with root package name */
    boolean f6411Y0 = false;

    /* renamed from: Z0, reason: collision with root package name */
    Size f6412Z0 = new Size(0, 0);

    /* renamed from: a1, reason: collision with root package name */
    Date f6413a1 = new Date();

    /* renamed from: b1, reason: collision with root package name */
    private boolean f6414b1 = false;

    /* renamed from: c1, reason: collision with root package name */
    private boolean f6415c1 = false;

    /* renamed from: d1, reason: collision with root package name */
    private long f6416d1 = 125000000;

    /* renamed from: g1, reason: collision with root package name */
    private boolean f6421g1 = false;

    /* renamed from: h1, reason: collision with root package name */
    private boolean f6423h1 = false;
    private Timer i1 = new Timer();
    Date j1 = new Date();
    private Timer k1 = new Timer();
    private Date l1 = new Date();
    private int m1 = 0;
    private Date n1 = new Date();
    private boolean o1 = false;
    private C0562A q1 = null;
    private boolean s1 = false;
    private Timer t1 = new Timer();
    private boolean u1 = false;
    ArrayList v1 = new ArrayList();
    final ArrayList w1 = new ArrayList();
    ArrayList x1 = new ArrayList();
    final ArrayList y1 = new ArrayList();
    final ArrayList z1 = new ArrayList();
    final ArrayList A1 = new ArrayList();
    final ArrayList B1 = new ArrayList();
    Runnable C1 = new i();
    private int D1 = 0;
    private Semaphore E1 = new Semaphore(1);
    boolean G1 = true;
    private final TextureView.SurfaceTextureListener H1 = new j();
    private final TextureView.SurfaceTextureListener I1 = new k();
    private CameraExtensionSession$ExtensionCaptureCallback J1 = null;
    private final CameraDevice.StateCallback K1 = new l();
    private CameraCaptureSession.CaptureCallback L1 = new m();
    String M1 = "__";
    boolean N1 = false;
    boolean O1 = false;
    private boolean P1 = false;
    private boolean Q1 = false;
    private boolean R1 = false;
    boolean S1 = false;
    boolean T1 = false;
    float[] U1 = new float[9];
    Date V1 = new Date();
    volatile boolean W1 = false;
    volatile boolean X1 = false;
    boolean Y1 = false;
    Uri Z1 = null;
    boolean a2 = false;
    boolean b2 = false;
    private final ImageReader.OnImageAvailableListener c2 = new f();

    /* renamed from: p0.b0$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() throws CameraAccessException {
            if (C0389b0.this.t1 == null) {
                cancel();
            }
            String[] strArrZ = q0.T.Z((CameraManager) C0389b0.this.K().getSystemService("camera"));
            if (Arrays.stream(strArrZ).count() == 0) {
                return;
            }
            try {
                if (q0.T.f0(strArrZ[0]) != null) {
                    C0389b0.this.f6418f0.I0();
                }
                cancel();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: p0.b0$b */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0389b0.this.N6();
        }
    }

    /* renamed from: p0.b0$c */
    class c extends CameraCaptureSession.CaptureCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6444a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6445b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f6446c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f6447d;

        c(int i2, boolean z2, boolean z3, boolean z4) {
            this.f6444a = i2;
            this.f6445b = z2;
            this.f6446c = z3;
            this.f6447d = z4;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e(boolean z2) {
            if (z2) {
                C0389b0.this.M6(true);
            }
            C0389b0 c0389b0 = C0389b0.this;
            c0389b0.A5(c0389b0.f6392F0, 0.0f, false);
            if (C0389b0.this.f6418f0 != null) {
                C0389b0.this.f6418f0.H0();
                C0389b0.this.f6418f0.K();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f(final boolean z2) throws CameraAccessException {
            try {
                C0389b0.this.f6432q0.abortCaptures();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.f0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6502a.e(z2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void g() {
            if (C0389b0.this.f6418f0 != null) {
                C0389b0.this.f6418f0.H0();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void h() {
            if (C0389b0.this.f6418f0 != null) {
                C0389b0.this.f6418f0.y();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) {
            C0286o.f5642m.l("USER_VALUE_NUM_SHOTS_TAKEN", C0286o.f5642m.e("USER_VALUE_NUM_SHOTS_TAKEN") + 1);
            for (int i2 = 0; i2 < this.f6444a; i2++) {
                C0389b0 c0389b0 = C0389b0.this;
                if (c0389b0.a2) {
                    c0389b0.a2 = false;
                    c0389b0.f6397K0--;
                } else if (c0389b0.b2) {
                    c0389b0.b2 = false;
                    c0389b0.f6398L0--;
                } else {
                    synchronized (c0389b0.w1) {
                        C0389b0.this.w1.add(new T.l(totalCaptureResult));
                    }
                    C0389b0.this.h6();
                }
            }
            super.onCaptureCompleted(cameraCaptureSession, captureRequest, totalCaptureResult);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureFailed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureFailure captureFailure) {
            super.onCaptureFailed(cameraCaptureSession, captureRequest, captureFailure);
            C0389b0.this.S1 = false;
            if (captureFailure.wasImageCaptured()) {
                Log.e("ProShot", "captured but failed");
            }
            Log.e("ProShot", "Fail reason: " + captureFailure.getReason());
            if (this.f6446c) {
                C0389b0 c0389b0 = C0389b0.this;
                c0389b0.f6397K0--;
                if (!C0389b0.this.y1.isEmpty()) {
                    synchronized (C0389b0.this.y1) {
                        C0389b0.this.y1.remove(r5.size() - 1);
                    }
                }
            }
            if (this.f6447d) {
                C0389b0 c0389b02 = C0389b0.this;
                c0389b02.f6398L0--;
                if (!C0389b0.this.z1.isEmpty()) {
                    synchronized (C0389b0.this.z1) {
                        C0389b0.this.z1.remove(r5.size() - 1);
                    }
                }
            }
            if (C0389b0.this.f6418f0 != null) {
                C0389b0.this.f6418f0.H0();
                C0389b0.this.f6418f0.K();
            }
            C0389b0.this.M6(false);
            if (q0.T.n1()) {
                T.m.A2("", C0389b0.this.k0().getString(R.string.capture_failed_exposure_time_not_supported), false).x2(C0389b0.this.P(), "dialog");
            }
            C0389b0.this.f6418f0.b1(false);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureSequenceCompleted(CameraCaptureSession cameraCaptureSession, int i2, long j2) {
            C0389b0.this.M6(false);
            if (q0.T.n1()) {
                Handler handler = C0389b0.this.f6440y0;
                final boolean z2 = this.f6445b;
                handler.postDelayed(new Runnable() { // from class: p0.e0
                    @Override // java.lang.Runnable
                    public final void run() throws CameraAccessException {
                        this.f6495a.f(z2);
                    }
                }, 100L);
            } else {
                C0389b0 c0389b0 = C0389b0.this;
                c0389b0.A5(c0389b0.f6392F0, 0.0f, false);
            }
            C0389b0.this.f6418f0.b1(true);
            super.onCaptureSequenceCompleted(cameraCaptureSession, i2, j2);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureStarted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, long j2, long j3) {
            C0389b0.this.S1 = false;
            if (q0.T.n1() && ((q0.T.f6907a.f7101u || C0286o.f5642m.e("USER_PREFS_PLAY_SHUTTER_NOISE") == 1) && C0286o.f5574I != 4)) {
                C0389b0.this.f6418f0.c(R.raw.camera_shutter_up1);
            }
            C0389b0.this.f6420g0 = new Date().getTime();
            if (C0389b0.this.f6418f0 != null && !q0.T.n1() && !C0389b0.this.f6421g1) {
                C0389b0.this.f6418f0.Y(false);
            }
            if (q0.T.n1()) {
                C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6489a.h();
                    }
                });
            } else {
                C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6481a.g();
                    }
                });
            }
            super.onCaptureStarted(cameraCaptureSession, captureRequest, j2, j3);
        }
    }

    /* renamed from: p0.b0$d */
    class d extends CameraExtensionSession$ExtensionCaptureCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6449a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6450b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f6451c;

        d(int i2, boolean z2, boolean z3) {
            this.f6449a = i2;
            this.f6450b = z2;
            this.f6451c = z3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            if (C0389b0.this.f6418f0 != null) {
                C0389b0.this.f6418f0.H0();
            }
        }

        public void onCaptureFailed(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest) {
            super.onCaptureFailed(cameraExtensionSession, captureRequest);
            C0389b0 c0389b0 = C0389b0.this;
            c0389b0.S1 = false;
            c0389b0.T1 = false;
            if (this.f6450b) {
                c0389b0.f6397K0--;
                if (!C0389b0.this.y1.isEmpty()) {
                    synchronized (C0389b0.this.y1) {
                        C0389b0.this.y1.remove(r0.size() - 1);
                    }
                }
            }
            if (this.f6451c) {
                C0389b0 c0389b02 = C0389b0.this;
                c0389b02.f6398L0--;
                if (!C0389b0.this.z1.isEmpty()) {
                    synchronized (C0389b0.this.z1) {
                        C0389b0.this.z1.remove(r0.size() - 1);
                    }
                }
            }
            if (C0389b0.this.f6418f0 != null) {
                C0389b0.this.f6418f0.H0();
                C0389b0.this.f6418f0.K();
            }
            C0389b0.this.M6(false);
            C0389b0.this.f6418f0.b1(false);
        }

        public void onCaptureSequenceCompleted(CameraExtensionSession cameraExtensionSession, int i2) {
            super.onCaptureSequenceCompleted(cameraExtensionSession, i2);
            C0389b0 c0389b0 = C0389b0.this;
            c0389b0.T1 = false;
            c0389b0.M6(false);
            C0286o.f5642m.l("USER_VALUE_NUM_SHOTS_TAKEN", C0286o.f5642m.e("USER_VALUE_NUM_SHOTS_TAKEN") + 1);
            for (int i3 = 0; i3 < this.f6449a; i3++) {
                C0389b0 c0389b02 = C0389b0.this;
                if (c0389b02.a2) {
                    c0389b02.a2 = false;
                    c0389b02.f6397K0--;
                } else if (c0389b02.b2) {
                    c0389b02.b2 = false;
                    c0389b02.f6398L0--;
                } else {
                    synchronized (c0389b02.w1) {
                        C0389b0.this.w1.add(new T.l(null));
                    }
                    C0389b0.this.h6();
                }
            }
            C0389b0.this.f6418f0.b1(true);
        }

        public void onCaptureStarted(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, long j2) {
            super.onCaptureStarted(cameraExtensionSession, captureRequest, j2);
            C0389b0 c0389b0 = C0389b0.this;
            c0389b0.S1 = false;
            c0389b0.f6420g0 = new Date().getTime();
            if (C0389b0.this.f6418f0 != null && !q0.T.n1()) {
                C0389b0.this.f6418f0.Y(false);
            }
            C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.g0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6510a.b();
                }
            });
        }
    }

    /* renamed from: p0.b0$e */
    class e extends TimerTask {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f6453a;

        e(int i2) {
            this.f6453a = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() throws CameraAccessException {
            C0389b0.this.l4();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() {
            C0389b0.this.f6418f0.H0();
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C0389b0.this.k1 == null) {
                cancel();
            }
            if (new Date().getTime() - C0389b0.this.n1.getTime() >= 0 && C0389b0.this.f6440y0 != null) {
                C0389b0.this.n1.setTime(C0389b0.this.n1.getTime() + this.f6453a);
                if (C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 0) {
                    C0389b0.this.D1 = 4;
                    C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.h0
                        @Override // java.lang.Runnable
                        public final void run() throws CameraAccessException {
                            this.f6517a.c();
                        }
                    });
                } else {
                    C0389b0.this.f6418f0.Y(false);
                    C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.i0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6524a.d();
                        }
                    });
                }
                C0389b0.this.m1++;
            }
            if (C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") != 1 || C0389b0.this.f6418f0 == null || C0389b0.this.q1 == null || new Date().getTime() - C0389b0.this.q1.f6866n.getTime() < 1000) {
                return;
            }
            C0389b0.this.q1.f6866n = new Date();
            C0389b0.this.f6418f0.e(C0389b0.this.q1.w());
        }
    }

    /* renamed from: p0.b0$f */
    class f implements ImageReader.OnImageAvailableListener {
        f() {
        }

        @Override // android.media.ImageReader.OnImageAvailableListener
        public void onImageAvailable(ImageReader imageReader) {
            try {
                C0389b0.this.v1.add(imageReader.acquireNextImage());
                C0389b0.this.x1.add(Integer.valueOf(imageReader.getImageFormat()));
                C0389b0.this.h6();
            } catch (IllegalStateException unused) {
                int imageFormat = imageReader.getImageFormat();
                if (imageFormat == 32 || imageFormat == 37 || imageFormat == 38 || imageFormat == 36) {
                    C0389b0.this.b2 = true;
                } else {
                    C0389b0.this.a2 = true;
                }
            } catch (Exception e2) {
                T.m.A2("", C0389b0.this.q0(R.string.camera_error) + "\n0xA050\n" + e2.getMessage(), false).x2(C0389b0.this.P(), "dialog");
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: p0.b0$g */
    class g implements Runnable {
        g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C0389b0 c0389b0 = C0389b0.this;
                c0389b0.i4(c0389b0.f6393G0, C0389b0.this.f6440y0);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: p0.b0$h */
    static /* synthetic */ class h {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6457a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f6458b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f6459c;

        static {
            int[] iArr = new int[T.o.values().length];
            f6459c = iArr;
            try {
                iArr[T.o.FLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6459c[T.o.ISO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f6459c[T.o.WHITE_BALANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6459c[T.o.SHUTTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[T.h.values().length];
            f6458b = iArr2;
            try {
                iArr2[T.h.FLASH_OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6458b[T.h.FLASH_ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6458b[T.h.FLASH_AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f6458b[T.h.FLASH_TORCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[C0286o.h.values().length];
            f6457a = iArr3;
            try {
                iArr3[C0286o.h.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6457a[C0286o.h.REC709.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f6457a[C0286o.h.FLAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f6457a[C0286o.h.LOG.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* renamed from: p0.b0$i */
    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C0389b0.this.D1 = 2;
        }
    }

    /* renamed from: p0.b0$j */
    class j implements TextureView.SurfaceTextureListener {
        j() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b(int i2, int i3) throws CameraAccessException {
            C0389b0.this.V5(i2, i3);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, final int i2, final int i3) {
            C0389b0.this.f6426k0 = i2;
            C0389b0.this.f6427l0 = i3;
            C0389b0 c0389b0 = C0389b0.this;
            if (c0389b0.G1) {
                c0389b0.G1 = false;
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: p0.j0
                    @Override // java.lang.Runnable
                    public final void run() throws CameraAccessException {
                        this.f6532a.b(i2, i3);
                    }
                });
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C0389b0.this.G1 = true;
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
            C0389b0.this.f6426k0 = i2;
            C0389b0.this.f6427l0 = i3;
            C0389b0.this.g5(i2, i3);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* renamed from: p0.b0$k */
    class k implements TextureView.SurfaceTextureListener {
        k() {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
            C0389b0.this.f6426k0 = i2;
            C0389b0.this.f6427l0 = i3;
            C0389b0.this.g5(i2, i3);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* renamed from: p0.b0$l */
    class l extends CameraDevice.StateCallback {

        /* renamed from: p0.b0$l$a */
        class a implements T.n.a {
            a() {
            }

            @Override // q0.T.n.a
            public void b() throws Resources.NotFoundException {
                AbstractActivityC0157u abstractActivityC0157uK = C0389b0.this.K();
                if (abstractActivityC0157uK != null) {
                    Intent intentE = q0.T.E(abstractActivityC0157uK);
                    intentE.putExtra("android.intent.extra.SUBJECT", "ProShot Android [VFP Error]");
                    String stringExtra = intentE.getStringExtra("android.intent.extra.TEXT");
                    intentE.putExtra("android.intent.extra.TEXT", C0389b0.this.k0().getString(R.string.vfp_error_question) + "\n\n\n" + stringExtra);
                    C0389b0.this.f2(Intent.createChooser(intentE, ""));
                }
            }

            @Override // q0.T.n.a
            public void c() {
            }
        }

        l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void c() {
            C0389b0.this.t5();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() throws CameraAccessException {
            C0389b0.this.w(false);
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            if (C0286o.f5595S0) {
                return;
            }
            C0286o.u1 = C0286o.c.DISCONNECTED;
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i2) {
            int i3 = 0;
            if (C0286o.f5595S0) {
                C0389b0.this.Q1 = true;
                C0286o.i1 = true;
                int i4 = C0286o.f5605X0;
                if (i4 == 0) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_ENABLED", false);
                } else if (i4 == 1) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_JPEG_ENABLED", false);
                } else if (i4 == 2) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_IN_VIDEO_MODE", false);
                } else if (C0286o.f5603W0.get(C0286o.f5605X0) == "VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST" && i2 == 4) {
                    C0286o.j1 = true;
                    String strG = C0286o.f5642m.g("VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST");
                    String[] strArrSplit = strG.split(",");
                    while (true) {
                        if (i3 >= strArrSplit.length) {
                            C0286o.f5642m.n("VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST", strG + C0286o.y1 + ",");
                            break;
                        }
                        if (C0286o.y1.equals(strArrSplit[i3])) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
                if (C0286o.f5605X0 > C0286o.f5607Y0) {
                    C0286o.f5607Y0 = C0286o.f5605X0;
                    if (C0389b0.this.R1) {
                        return;
                    }
                    C0389b0.this.R1 = true;
                    C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.k0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6545a.c();
                        }
                    }, 1000L);
                    return;
                }
                return;
            }
            String strQ0 = "" + i2;
            if (i2 == 1 || i2 == 2) {
                strQ0 = C0389b0.this.q0(R.string.device_restart_may_be_needed);
            }
            if (i2 == 4 && C0389b0.this.D4()) {
                if (!C0286o.y1.equals("") && C0389b0.this.q1 != null && C0389b0.this.q1.M(true)) {
                    if (q0.T.f6907a.f7068e) {
                        C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_FRONT_CAMERA", 30);
                    } else {
                        C0286o.f5642m.l("USER_PREFS_VIDEO_FRAME_RATE_BACK_CAMERA", 30);
                    }
                    i3 = 1500;
                }
            } else {
                if (i2 == 4) {
                    if (C0389b0.this.j4()) {
                        C0569f c0569f = q0.T.f6907a;
                        if (c0569f.f7046V) {
                            String str = c0569f.f7056a;
                            if (!C0286o.y1.equals("")) {
                                str = C0286o.y1;
                            }
                            Iterator it = C0286o.f5601V0.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    C0286o.f5601V0.add(str);
                                    break;
                                } else if (((String) it.next()).equals(str)) {
                                    break;
                                }
                            }
                            C0389b0 c0389b0 = C0389b0.this;
                            c0389b0.c6(c0389b0.k0().getString(R.string.vfp_attempt_to_patch_error_message), 0, false);
                            return;
                        }
                    }
                    a aVar = new a();
                    StringBuilder sb = new StringBuilder();
                    sb.append(C0389b0.this.k0().getString(R.string.camera_error));
                    sb.append("\n\n");
                    sb.append(C0389b0.this.k0().getString(R.string.press_ok_to_email_error_report));
                    sb.append("\n\nCameraId: ");
                    sb.append(C0389b0.this.f6428m0 == null ? "[null]" : C0389b0.this.f6428m0);
                    sb.append(C0389b0.this.N1 ? ", [aux]" : "");
                    T.n.H2("", sb.toString(), true, false, aVar).x2(C0389b0.this.P(), "dialog");
                    return;
                }
                if (C0389b0.this.f6440y0 != null) {
                    T.m.A2("", C0389b0.this.k0().getString(R.string.camera_error) + "[" + strQ0 + "]", false).x2(C0389b0.this.P(), "dialog");
                }
            }
            if (C0389b0.this.f6440y0 == null) {
                Log.e("ProShot", "background handler is null");
            } else {
                if (C0389b0.this.f6418f0 == null || !C0389b0.this.f6418f0.n()) {
                    return;
                }
                C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.l0
                    @Override // java.lang.Runnable
                    public final void run() throws CameraAccessException {
                        this.f6552a.d();
                    }
                }, i3 + 500);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x008c  */
        @Override // android.hardware.camera2.CameraDevice.StateCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onOpened(android.hardware.camera2.CameraDevice r12) throws java.lang.Exception {
            /*
                r11 = this;
                p0.b0 r0 = p0.C0389b0.this
                java.util.concurrent.Semaphore r0 = p0.C0389b0.e3(r0)
                r0.release()
                p0.b0 r0 = p0.C0389b0.this
                p0.C0389b0.B3(r0, r12)
                p0.b0 r12 = p0.C0389b0.this
                android.hardware.camera2.CameraCharacteristics r0 = p0.C0389b0.Z2(r12)
                android.hardware.camera2.CameraCharacteristics$Key r1 = android.hardware.camera2.CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE
                java.lang.Object r0 = r0.get(r1)
                android.graphics.Rect r0 = (android.graphics.Rect) r0
                p0.C0389b0.L3(r12, r0)
                r12 = 0
                n0.C0286o.i1 = r12
                q0.f r10 = new q0.f
                p0.b0 r0 = p0.C0389b0.this
                androidx.fragment.app.u r1 = r0.K()
                p0.b0 r0 = p0.C0389b0.this
                android.hardware.camera2.CameraCharacteristics r2 = p0.C0389b0.Z2(r0)
                p0.b0 r0 = p0.C0389b0.this
                java.lang.String r3 = p0.C0389b0.c3(r0)
                p0.b0 r0 = p0.C0389b0.this
                int r4 = r0.f6403Q0
                int r5 = r0.f6402P0
                boolean r6 = r0.f6400N0
                boolean r7 = r0.f6401O0
                boolean r8 = r0.f6411Y0
                java.util.LinkedHashMap r9 = p0.C0389b0.a3(r0)
                r0 = r10
                r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
                q0.T.f6907a = r10
                p0.b0 r0 = p0.C0389b0.this
                r0.O1 = r12
                p0.b0$r r0 = p0.C0389b0.d3(r0)
                if (r0 != 0) goto L5c
                p0.b0 r11 = p0.C0389b0.this
                p0.C0389b0.S3(r11, r12)
                return
            L5c:
                p0.b0 r0 = p0.C0389b0.this
                p0.b0$r r0 = p0.C0389b0.d3(r0)
                r0.U0()
                p0.b0 r0 = p0.C0389b0.this
                boolean r1 = n0.C0286o.f5595S0
                if (r1 != 0) goto L8c
                int r1 = n0.C0286o.f5574I
                r2 = 2
                r3 = 1
                if (r1 != r2) goto L7b
                android.hardware.camera2.CameraCharacteristics r1 = p0.C0389b0.Z2(r0)
                boolean r1 = q0.T.T1(r1)
                if (r1 == 0) goto L8d
            L7b:
                int r1 = n0.C0286o.f5574I
                if (r1 != r3) goto L8c
                p0.b0 r11 = p0.C0389b0.this
                android.hardware.camera2.CameraCharacteristics r11 = p0.C0389b0.Z2(r11)
                boolean r11 = q0.T.S1(r11)
                if (r11 == 0) goto L8c
                goto L8d
            L8c:
                r3 = r12
            L8d:
                p0.C0389b0.U3(r0, r12, r3)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.C0389b0.l.onOpened(android.hardware.camera2.CameraDevice):void");
        }
    }

    /* renamed from: p0.b0$m */
    class m extends CameraCaptureSession.CaptureCallback {
        m() {
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureCompleted(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            C0389b0.this.R4(totalCaptureResult);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.CaptureCallback
        public void onCaptureProgressed(CameraCaptureSession cameraCaptureSession, CaptureRequest captureRequest, CaptureResult captureResult) throws CameraAccessException {
            if (C0389b0.this.D1 != 0) {
                C0389b0.this.b6(captureResult);
            }
        }
    }

    /* renamed from: p0.b0$n */
    class n extends CameraExtensionSession$ExtensionCaptureCallback {
        n() {
        }

        public void onCaptureProcessStarted(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest) {
            super.onCaptureProcessStarted(cameraExtensionSession, captureRequest);
        }

        public void onCaptureResultAvailable(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, TotalCaptureResult totalCaptureResult) throws CameraAccessException {
            super.onCaptureResultAvailable(cameraExtensionSession, captureRequest, totalCaptureResult);
            C0389b0.this.R4(totalCaptureResult);
        }

        public void onCaptureSequenceCompleted(CameraExtensionSession cameraExtensionSession, int i2) {
            super.onCaptureSequenceCompleted(cameraExtensionSession, i2);
        }

        public void onCaptureStarted(CameraExtensionSession cameraExtensionSession, CaptureRequest captureRequest, long j2) {
            super.onCaptureStarted(cameraExtensionSession, captureRequest, j2);
        }
    }

    /* renamed from: p0.b0$o */
    class o implements T.n.a {
        o() {
        }

        @Override // q0.T.n.a
        public void b() {
            AbstractActivityC0157u abstractActivityC0157uK = C0389b0.this.K();
            if (abstractActivityC0157uK != null) {
                abstractActivityC0157uK.startActivity(Intent.makeRestartActivityTask(abstractActivityC0157uK.getPackageManager().getLaunchIntentForPackage(abstractActivityC0157uK.getPackageName()).getComponent()));
                Runtime.getRuntime().exit(0);
            }
        }

        @Override // q0.T.n.a
        public void c() {
        }
    }

    /* renamed from: p0.b0$p */
    class p extends CameraCaptureSession.StateCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f6468a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f6469b;

        p(boolean z2, boolean z3) {
            this.f6468a = z2;
            this.f6469b = z3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void A() {
            C0389b0.this.q1.O(true, false, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void B() {
            try {
                if (C0389b0.this.s1) {
                    C0389b0.this.s1 = false;
                    C0389b0.this.q1.O(false, false, false);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.q0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6593a.A();
                    }
                }, 250L);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void C() {
            C0389b0.this.f6418f0.e0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void D(int i2) {
            if (i2 != C0286o.f5605X0) {
                if (C0286o.f5630g1) {
                    C0389b0.this.f6418f0.I0();
                    return;
                }
                return;
            }
            Log.e("CONFIGURATOR SUCCEEDED AT (RAW or RAW+JPEG):", "+++++" + C0286o.f5605X0);
            if (C0286o.f5605X0 > C0286o.f5607Y0) {
                C0286o.f5607Y0 = C0286o.f5605X0;
                C0389b0.this.f6418f0.I0();
            } else if (C0286o.f5630g1) {
                C0389b0.this.f6418f0.I0();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void p() {
            C0389b0.this.t5();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void q() throws CameraAccessException {
            C0286o.f5642m.l("SELECTED_ASPECT_RATIO", 2);
            C0389b0.this.w(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void r() throws CameraAccessException {
            if (!C0286o.y1.equals("")) {
                C0286o.f5594S = C0389b0.this.K5(C0286o.y1);
            }
            C0389b0.this.A6(true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void s() {
            if (C0389b0.this.f6418f0 != null) {
                C0389b0.this.f6418f0.j1(C0389b0.this.M4(), true);
            }
            C0389b0 c0389b0 = C0389b0.this;
            c0389b0.g5(c0389b0.f6426k0, C0389b0.this.f6427l0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void t() {
            C0389b0.this.x6(1.5f, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void u() {
            C0389b0.this.f6418f0.I0();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:152:0x0277  */
        /* JADX WARN: Removed duplicated region for block: B:154:0x027b  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
        /* JADX WARN: Removed duplicated region for block: B:186:0x0319  */
        /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public /* synthetic */ void v() {
            /*
                Method dump skipped, instructions count: 904
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: p0.C0389b0.p.v():void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void w() throws Exception {
            C0389b0.this.k5(false, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void x() throws CameraAccessException {
            try {
                C0389b0.this.f6432q0.stopRepeating();
                C0389b0.this.f6432q0.setRepeatingBurst(((CameraConstrainedHighSpeedCaptureSession) C0389b0.this.f6432q0).createHighSpeedRequestList(C0389b0.this.f6393G0), C0389b0.this.L1, C0389b0.this.f6440y0);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void y(int i2) throws CameraAccessException {
            boolean z2;
            boolean z3;
            CameraCharacteristics cameraCharacteristics = C0389b0.this.f6394H0;
            CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES;
            if (cameraCharacteristics.get(key) != null) {
                Range[] rangeArr = (Range[]) C0389b0.this.f6394H0.get(key);
                Range range = new Range(Integer.valueOf(i2), Integer.valueOf(i2));
                int length = rangeArr.length;
                int i3 = 0;
                while (true) {
                    z2 = true;
                    if (i3 >= length) {
                        z3 = false;
                        break;
                    }
                    Range range2 = rangeArr[i3];
                    if (((Integer) range2.getLower()).intValue() == i2 && ((Integer) range2.getUpper()).intValue() == i2) {
                        z3 = true;
                        range = range2;
                        break;
                    }
                    i3++;
                }
                if (!z3) {
                    int length2 = rangeArr.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            break;
                        }
                        Range range3 = rangeArr[i4];
                        if (((Integer) range3.getUpper()).intValue() == i2) {
                            z3 = true;
                            range = range3;
                            break;
                        }
                        i4++;
                    }
                }
                if (z3) {
                    z2 = z3;
                } else {
                    for (Range range4 : rangeArr) {
                        if (((Integer) range4.getUpper()).intValue() == 60) {
                            range = range4;
                            break;
                        }
                    }
                    z2 = z3;
                }
                if (!z2) {
                    try {
                        Range<Integer>[] highSpeedVideoFpsRangesFor = ((StreamConfigurationMap) C0389b0.this.f6394H0.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getHighSpeedVideoFpsRangesFor(C0389b0.this.r1);
                        if (highSpeedVideoFpsRangesFor != null) {
                            range = q0.T.c0(highSpeedVideoFpsRangesFor, i2);
                        }
                    } catch (Exception unused) {
                    }
                }
                C0389b0.this.f6392F0.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, range);
                C0389b0 c0389b0 = C0389b0.this;
                c0389b0.f6393G0 = c0389b0.f6392F0.build();
                try {
                    C0389b0.this.f6432q0.stopRepeating();
                    C0389b0 c0389b02 = C0389b0.this;
                    c0389b02.i4(c0389b02.f6393G0, C0389b0.this.f6440y0);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void z(final int i2) {
            try {
                C0389b0 c0389b0 = C0389b0.this;
                c0389b0.i4(c0389b0.f6393G0, C0389b0.this.f6440y0);
                C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.p0
                    @Override // java.lang.Runnable
                    public final void run() throws CameraAccessException {
                        this.f6584a.y(i2);
                    }
                });
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onActive(CameraCaptureSession cameraCaptureSession) {
            super.onActive(cameraCaptureSession);
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigureFailed(CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
            boolean z2;
            boolean zD4 = C0389b0.this.D4();
            if (C0286o.f5595S0) {
                int i2 = C0286o.f5605X0;
                if (i2 == 0) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_ENABLED", false);
                } else if (i2 == 1) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_JPEG_ENABLED", false);
                } else if (i2 == 2) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_IN_VIDEO_MODE", false);
                }
                if (C0286o.f5605X0 > C0286o.f5607Y0) {
                    C0286o.f5607Y0 = C0286o.f5605X0;
                    if (C0389b0.this.R1) {
                        return;
                    }
                    C0389b0.this.R1 = true;
                    C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.m0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6561a.p();
                        }
                    }, 1000L);
                    return;
                }
                return;
            }
            if (C0286o.f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE") < 3 || !C0286o.f5642m.b("CAN_POSSIBLY_USE_VFP_WHILE_RAW_JPEG_ENABLED")) {
                z2 = false;
            } else {
                C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_JPEG_ENABLED", false);
                z2 = true;
            }
            if (C0389b0.this.f6432q0 == null && C0389b0.this.f6433r0 == null) {
                return;
            }
            if (!C0389b0.this.f6415c1 && zD4) {
                C0389b0.this.f6415c1 = true;
                C0389b0.this.w(false);
            } else {
                if (!z2) {
                    C0286o.f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", 0);
                }
                C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.s0
                    @Override // java.lang.Runnable
                    public final void run() throws CameraAccessException {
                        this.f6609a.q();
                    }
                }, 500L);
            }
        }

        @Override // android.hardware.camera2.CameraCaptureSession.StateCallback
        public void onConfigured(CameraCaptureSession cameraCaptureSession) throws CameraAccessException {
            if (C0389b0.this.f6434s0 == null || C0389b0.this.f6440y0 == null) {
                return;
            }
            C0389b0.this.f6413a1 = new Date();
            boolean zD4 = C0389b0.this.D4();
            if (Build.VERSION.SDK_INT >= 30) {
                C0569f c0569f = q0.T.f6907a;
                if (c0569f.f7046V && q0.T.C0(c0569f.f7056a, c0569f.f7007B0).c() && !C0286o.f() && !C0286o.y1.equals("") && C0389b0.this.f6429n0 == null) {
                    C0389b0.this.P1 = true;
                    C0389b0.this.u1 = true;
                }
            }
            if (C0389b0.this.P1) {
                C0389b0.this.P1 = false;
                C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.t0
                    @Override // java.lang.Runnable
                    public final void run() throws CameraAccessException {
                        this.f6614a.r();
                    }
                });
                return;
            }
            AbstractActivityC0157u abstractActivityC0157uK = C0389b0.this.K();
            if (abstractActivityC0157uK != null) {
                abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.u0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6619a.s();
                    }
                });
            }
            Range<Integer>[] highSpeedVideoFpsRangesFor = null;
            C0389b0.this.f6433r0 = null;
            C0389b0.this.f6432q0 = cameraCaptureSession;
            try {
                C0389b0 c0389b0 = C0389b0.this;
                c0389b0.f6393G0 = c0389b0.f6392F0.build();
                final int iY0 = q0.T.Y0();
                if (zD4 && iY0 > 30 && C0286o.f5574I != 4 && !q0.T.T1(C0389b0.this.f6394H0)) {
                    if (C0389b0.this.z6() && this.f6468a) {
                        C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.v0
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                this.f6626a.w();
                            }
                        }, 250L);
                        C0389b0.this.f6432q0.setRepeatingRequest(C0389b0.this.f6393G0, C0389b0.this.L1, C0389b0.this.f6440y0);
                        return;
                    }
                    if (q0.T.j1(C0389b0.this.f6394H0)) {
                        try {
                            highSpeedVideoFpsRangesFor = ((StreamConfigurationMap) C0389b0.this.f6394H0.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP)).getHighSpeedVideoFpsRangesFor(C0389b0.this.r1);
                        } catch (Exception unused) {
                            if (q0.T.x1()) {
                                highSpeedVideoFpsRangesFor = new Range[]{new Range(Integer.valueOf(iY0), Integer.valueOf(iY0))};
                            }
                        }
                        if (highSpeedVideoFpsRangesFor != null) {
                            Range rangeC0 = q0.T.c0(highSpeedVideoFpsRangesFor, iY0);
                            if (q0.T.x1() && iY0 <= ((Integer) rangeC0.getUpper()).intValue()) {
                                rangeC0 = Range.create(Integer.valueOf(iY0), (Integer) rangeC0.getUpper());
                            }
                            C0389b0.this.f6392F0.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, rangeC0);
                        }
                        C0389b0 c0389b02 = C0389b0.this;
                        c0389b02.f6393G0 = c0389b02.f6392F0.build();
                    }
                }
                if (C0389b0.this.z6()) {
                    C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.w0
                        @Override // java.lang.Runnable
                        public final void run() throws CameraAccessException {
                            this.f6635a.x();
                        }
                    });
                } else if (zD4 && iY0 > 30 && ((iY0 <= 60 || q0.T.T1(C0389b0.this.f6394H0)) && C0286o.f5574I != 4)) {
                    C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.x0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6643a.z(iY0);
                        }
                    });
                } else if (zD4) {
                    if (C0286o.f5574I != 4) {
                        C0389b0.this.f6392F0.set(CaptureRequest.CONTROL_AE_TARGET_FPS_RANGE, Range.create(Integer.valueOf(iY0), Integer.valueOf(iY0)));
                    }
                    C0389b0 c0389b03 = C0389b0.this;
                    c0389b03.f6393G0 = c0389b03.f6392F0.build();
                    try {
                        C0389b0.this.f6432q0.stopRepeating();
                        C0389b0 c0389b04 = C0389b0.this;
                        c0389b04.i4(c0389b04.f6393G0, C0389b0.this.f6440y0);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            if (zD4) {
                if (C0389b0.this.J6()) {
                    C0389b0.this.q1.P();
                }
                C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.y0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6826a.B();
                    }
                }, 250L);
            }
            if (this.f6469b) {
                C0389b0.this.f6418f0.U0();
            }
            C0389b0.this.f6418f0.Q3();
            C0389b0.this.f6418f0.J0();
            if (C0286o.f5574I == 3 && abstractActivityC0157uK != null) {
                abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6832a.C();
                    }
                });
            }
            C0286o.f5585N0 = false;
            if (C0286o.f5595S0) {
                final int i2 = C0286o.f5605X0;
                if (i2 < 2) {
                    C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.A0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6164a.D(i2);
                        }
                    }, C0286o.f5603W0.get(C0286o.f5605X0) != "CAN_POSSIBLY_USE_VFP_WHILE_RAW_JPEG_ENABLED" ? 1000 : 2000);
                    return;
                }
                if (C0286o.f5603W0.get(C0286o.f5605X0) != "VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST" && C0286o.f5603W0.get(C0286o.f5605X0) != "USE_PHYSICAL_ID_ZOOM_HACK") {
                    C0389b0.this.q1.O(false, true, false);
                }
                if (C0286o.f5603W0.get(C0286o.f5605X0) == C0286o.f5597T0) {
                    i = 500;
                } else if (C0286o.f5603W0.get(C0286o.f5605X0) == "VIDEO_MODE_DISABLED_PHYSICAL_IDS_LIST") {
                    i = 750;
                } else if (C0286o.f5603W0.get(C0286o.f5605X0) == "USE_PHYSICAL_ID_ZOOM_HACK") {
                    C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.n0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6568a.t();
                        }
                    }, 100L);
                    i = 500;
                }
                C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.o0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6573a.v();
                    }
                }, i);
            }
        }
    }

    /* renamed from: p0.b0$q */
    class q extends CameraExtensionSession$StateCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ boolean f6471a;

        q(boolean z2) {
            this.f6471a = z2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d() throws CameraAccessException {
            C0286o.f5642m.l("SELECTED_ASPECT_RATIO", 2);
            C0389b0.this.w(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void e() throws CameraAccessException {
            if (!C0286o.y1.equals("")) {
                C0286o.f5594S = C0389b0.this.K5(C0286o.y1);
            }
            C0389b0.this.A6(false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void f() {
            if (C0389b0.this.f6418f0 != null) {
                C0389b0.this.f6418f0.j1(C0389b0.this.M4(), true);
            }
        }

        public void onConfigureFailed(CameraExtensionSession cameraExtensionSession) {
            C0389b0.this.f6440y0.postDelayed(new Runnable() { // from class: p0.B0
                @Override // java.lang.Runnable
                public final void run() throws CameraAccessException {
                    this.f6175a.d();
                }
            }, 500L);
        }

        public void onConfigured(CameraExtensionSession cameraExtensionSession) {
            if (C0389b0.this.f6434s0 == null) {
                return;
            }
            C0389b0.this.f6413a1 = new Date();
            boolean zD4 = C0389b0.this.D4();
            if (C0389b0.this.P1) {
                C0389b0.this.P1 = false;
                C0389b0.this.f6440y0.post(new Runnable() { // from class: p0.C0
                    @Override // java.lang.Runnable
                    public final void run() throws CameraAccessException {
                        this.f6186a.e();
                    }
                });
                return;
            }
            AbstractActivityC0157u abstractActivityC0157uK = C0389b0.this.K();
            if (abstractActivityC0157uK != null) {
                abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.D0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6197a.f();
                    }
                });
            }
            C0389b0.this.f6432q0 = null;
            C0389b0.this.f6433r0 = cameraExtensionSession;
            if (zD4) {
                return;
            }
            if (this.f6471a) {
                C0389b0.this.f6418f0.U0();
            }
            C0389b0.this.f6418f0.Q3();
            C0389b0.this.f6418f0.J0();
        }
    }

    /* renamed from: p0.b0$r */
    public interface r {
        void B(boolean z2);

        void H0();

        void I0();

        void J0();

        void K();

        void M();

        void N0();

        /* renamed from: T0 */
        void Q3();

        void U0();

        void W();

        void Y(boolean z2);

        void Z0(TotalCaptureResult totalCaptureResult, CameraCharacteristics cameraCharacteristics, long j2);

        void a0(int i2);

        int b();

        void b1(boolean z2);

        void c(int i2);

        void e(long j2);

        void e0();

        void e1(int i2);

        void f();

        void g0();

        void h(float f2);

        ViewHistogram i0();

        void j(boolean z2);

        void j1(Size size, boolean z2);

        Location k();

        void l();

        void m();

        boolean n();

        void v0();

        void w(T.i iVar);

        void y();
    }

    static {
        int i2 = Build.VERSION.SDK_INT;
        int i3 = 6;
        f2 = i2 >= 31 ? 6 : i2 >= 30 ? 5 : 4;
        if (i2 >= 31) {
            i3 = 10;
        } else if (i2 >= 30) {
            i3 = 8;
        }
        g2 = i3;
    }

    private MeteringRectangle A4() {
        Rect rect = (Rect) this.f6394H0.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        return new MeteringRectangle(0, 0, rect.width() - 1, rect.height() - 1, 0);
    }

    private int B4(float f3) {
        float fD = C0286o.f5642m.d("EC_PERCENT_FLOAT_VALUE");
        int i2 = C0286o.f5572H;
        if (i2 == 3 || i2 == 4) {
            fD = q0.T.k0().f5526g;
        }
        if (f3 != 0.0f) {
            fD += (1.0f / (q0.T.f6907a.f7098s0.floatValue() * Math.abs(r1.f7102u0 - r1.f7100t0))) * f3;
        }
        float fMax = Math.max(0.0f, Math.min(1.0f, fD));
        C0569f c0569f = q0.T.f6907a;
        int i3 = c0569f.f7102u0;
        return Math.round(Math.abs(i3 - r6) * fMax) - Math.abs(c0569f.f7100t0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean B5(int i2) {
        return i2 == 2;
    }

    private void B6() {
        HandlerThread handlerThread = this.f6439x0;
        if (handlerThread == null || !handlerThread.isAlive()) {
            HandlerThread handlerThread2 = new HandlerThread("CameraBackground");
            this.f6439x0 = handlerThread2;
            handlerThread2.start();
            this.f6440y0 = new Handler(this.f6439x0.getLooper());
            HandlerThread handlerThread3 = new HandlerThread("ImageSavingBackground");
            this.f6441z0 = handlerThread3;
            handlerThread3.start();
            this.f6387A0 = new Handler(this.f6441z0.getLooper());
            HandlerThread handlerThread4 = new HandlerThread("ImageCapturingBackground");
            this.f6388B0 = handlerThread4;
            handlerThread4.start();
            this.f6389C0 = new Handler(this.f6388B0.getLooper());
        }
    }

    private int C4() {
        DynamicRangeProfiles dynamicRangeProfilesA = AbstractC0395c.a(this.f6394H0.get(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES));
        return (dynamicRangeProfilesA == null || dynamicRangeProfilesA.getSupportedProfiles() == null) ? (dynamicRangeProfilesA == null && q0.T.f6907a.f7064c1) ? 2 : -1 : dynamicRangeProfilesA.getSupportedProfiles().contains(2L) ? 2 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean C5(int i2) {
        return i2 == 1;
    }

    private void D6() {
        this.f6423h1 = !this.f6423h1;
        A5(null, 0.0f, false);
        boolean z2 = this.f6423h1;
        if (z2) {
            InterfaceC0595f interfaceC0595f = this.f6417e1;
            if (interfaceC0595f != null) {
                ((RunnableC0593d) interfaceC0595f).f7226z = z2;
                if (q0.T.n1() && q0.T.g0(C0286o.f5572H).f5522c > 0) {
                    ((RunnableC0593d) this.f6417e1).f7183A = true;
                    this.f6440y0.postDelayed(new Runnable() { // from class: p0.B
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6174a.J5();
                        }
                    }, 500L);
                }
            }
            this.i1 = new Timer();
            this.j1 = new Date();
            this.f6418f0.N0();
            return;
        }
        C0286o.f5642m.l("USER_VALUE_NUM_SHOTS_TAKEN", C0286o.f5642m.e("USER_VALUE_NUM_SHOTS_TAKEN") + 1);
        Timer timer = this.i1;
        if (timer != null) {
            timer.cancel();
            this.i1 = null;
        }
        r rVar = this.f6418f0;
        if (rVar != null) {
            rVar.W();
        }
        if (q0.T.n1()) {
            this.f6418f0.a0(Math.max(2, (this.f6406T0 * 2) + 100 + ((int) (q0.T.S0(q0.T.g0(C0286o.f5572H).f5522c) / 1000000))));
        }
        Bitmap bitmapF = this.f6417e1.getClass() == RunnableC0593d.class ? ((RunnableC0593d) this.f6417e1).f() : null;
        if (bitmapF != null) {
            T.l lVar = new T.l(C0286o.f5591Q0);
            lVar.f6969d = "" + ((new Date().getTime() - this.j1.getTime()) / 1000);
            synchronized (this.w1) {
                this.w1.add(lVar);
            }
            i6(bitmapF, AbstractC0578o.g(AbstractC0578o.i(".jpg", 0), "jpg", K()));
        }
        if (q0.T.n1()) {
            M5();
        }
        InterfaceC0595f interfaceC0595f2 = this.f6417e1;
        if (interfaceC0595f2 != null) {
            ((RunnableC0593d) interfaceC0595f2).f7226z = this.f6423h1;
        }
    }

    private void E6(boolean z2, boolean z3) {
        this.o1 = !this.o1;
        if (z2) {
            this.o1 = false;
        }
        if (this.o1) {
            s();
        } else {
            this.m1 = 0;
            Timer timer = this.k1;
            if (timer != null) {
                timer.cancel();
                this.k1 = null;
            }
        }
        if (C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO") == 1) {
            A5(null, 0.0f, false);
            this.q1.O(false, z3, false);
        } else if (this.o1) {
            this.f6418f0.m();
        } else {
            this.f6418f0.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F5(final Semaphore semaphore) {
        e4();
        new Handler().postDelayed(new Runnable() { // from class: p0.Y
            @Override // java.lang.Runnable
            public final void run() {
                semaphore.release();
            }
        }, 50L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G5() throws CameraAccessException {
        w(false);
    }

    private void G6() {
        if (this.f6439x0 != null) {
            this.f6440y0.removeCallbacksAndMessages(null);
            this.f6439x0.quitSafely();
            this.f6439x0 = null;
            this.f6440y0 = null;
        }
        HandlerThread handlerThread = this.f6441z0;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f6441z0 = null;
            this.f6387A0 = null;
        }
        HandlerThread handlerThread2 = this.f6388B0;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
            this.f6388B0 = null;
            this.f6389C0 = null;
        }
    }

    private static int H4() {
        if (C0286o.f5642m.e("LOW_POWER_MODE") > 0) {
            return 720;
        }
        return e2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H5() throws Exception {
        String str = this.f6428m0;
        q0.T.f6907a = new C0569f(K(), this.f6394H0, this.f6428m0, this.f6403Q0, this.f6402P0, this.f6400N0, this.f6401O0, this.f6411Y0, this.f6396J0);
        v6(this.f6426k0, this.f6427l0);
        if (!str.equals(this.f6428m0)) {
            q0.T.f6907a = new C0569f(K(), this.f6394H0, this.f6428m0, this.f6403Q0, this.f6402P0, this.f6400N0, this.f6401O0, this.f6411Y0, this.f6396J0);
            v6(this.f6426k0, this.f6427l0);
        }
        boolean z2 = false;
        this.O1 = false;
        if (!C0286o.f5595S0 && ((C0286o.f5574I == 2 && !q0.T.T1(this.f6394H0)) || (C0286o.f5574I == 1 && q0.T.S1(this.f6394H0)))) {
            z2 = true;
        }
        k5(true, z2);
    }

    private static int I4() {
        if (C0286o.f5642m.e("LOW_POWER_MODE") > 0) {
            return 960;
        }
        return d2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I5() throws CameraAccessException {
        CameraCaptureSession cameraCaptureSession = this.f6432q0;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.stopRepeating();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            try {
                this.f6432q0.abortCaptures();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        } else {
            CameraExtensionSession cameraExtensionSession = this.f6433r0;
            if (cameraExtensionSession != null && Build.VERSION.SDK_INT >= 31) {
                try {
                    cameraExtensionSession.stopRepeating();
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
        }
        Handler handler = this.f6440y0;
        if (handler != null) {
            handler.post(new Runnable() { // from class: p0.W
                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    this.f6348a.H5();
                }
            });
        }
    }

    private void I6() throws CameraAccessException {
        O5(false);
    }

    private int J4(double d3, long j2) {
        int iA0;
        TotalCaptureResult totalCaptureResult = C0286o.f5591Q0;
        if (totalCaptureResult == null) {
            return 0;
        }
        if (totalCaptureResult.get(CaptureResult.SENSOR_EXPOSURE_TIME) == null) {
            return 0;
        }
        TotalCaptureResult totalCaptureResult2 = C0286o.f5591Q0;
        CaptureResult.Key key = CaptureResult.SENSOR_SENSITIVITY;
        if (totalCaptureResult2.get(key) == null) {
            return 0;
        }
        CameraCharacteristics cameraCharacteristics = this.f6394H0;
        CameraCharacteristics.Key key2 = CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE;
        int iIntValue = ((Integer) ((Range) cameraCharacteristics.get(key2)).getLower()).intValue();
        int iIntValue2 = ((Integer) ((Range) this.f6394H0.get(key2)).getUpper()).intValue();
        if (q0.T.k0().f5521b == 0) {
            iA0 = ((Long) C0286o.f5591Q0.get(r1)).longValue() / j2 == 0.0f ? ((Integer) C0286o.f5591Q0.get(key)).intValue() : (int) (((Integer) C0286o.f5591Q0.get(key)).intValue() * Math.pow(2.0d, ((float) (Math.log(r1) / Math.log(2.0d))) + ((float) d3)));
        } else {
            iA0 = q0.T.A0(q0.T.g0(C0286o.f5642m.e("CurrentCameraMode")).f5521b);
        }
        return iA0 < iIntValue ? iIntValue : iA0 > iIntValue2 ? iIntValue2 : iA0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J5() {
        ((RunnableC0593d) this.f6417e1).f7183A = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean J6() {
        return false;
    }

    private long K4(double d3, int i2) {
        TotalCaptureResult totalCaptureResult = C0286o.f5591Q0;
        if (totalCaptureResult == null) {
            return 0L;
        }
        CaptureResult.Key key = CaptureResult.SENSOR_EXPOSURE_TIME;
        if (totalCaptureResult.get(key) == null) {
            return 0L;
        }
        if (C0286o.f5591Q0.get(CaptureResult.SENSOR_SENSITIVITY) == null) {
            return 0L;
        }
        float fLog = (i2 != 0 ? (float) (Math.log(((Integer) C0286o.f5591Q0.get(r2)).intValue() / i2) / Math.log(2.0d)) : 0.0f) + ((float) d3);
        long jLongValue = ((Long) C0286o.f5591Q0.get(key)).longValue();
        if (fLog != 0.0f) {
            jLongValue = (long) (jLongValue * Math.pow(2.0d, fLog));
        }
        CameraCharacteristics cameraCharacteristics = this.f6394H0;
        CameraCharacteristics.Key key2 = CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE;
        long jLongValue2 = ((Long) ((Range) cameraCharacteristics.get(key2)).getLower()).longValue();
        long jLongValue3 = ((Long) ((Range) this.f6394H0.get(key2)).getUpper()).longValue();
        C0569f c0569f = q0.T.f6907a;
        if (c0569f != null) {
            jLongValue2 = ((Long) c0569f.d().getLower()).longValue();
            jLongValue3 = ((Long) q0.T.f6907a.d().getUpper()).longValue();
        }
        return jLongValue < jLongValue2 ? jLongValue2 : jLongValue > jLongValue3 ? jLongValue3 : jLongValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int K5(String str) throws CameraAccessException {
        ArrayList arrayListI0 = q0.T.i0((CameraManager) K().getSystemService("camera"), this.f6403Q0);
        for (int i2 = 0; i2 < arrayListI0.size(); i2++) {
            if (((String) arrayListI0.get(i2)).equals(str)) {
                return i2;
            }
        }
        return 0;
    }

    private String L5(int i2) throws CameraAccessException {
        ArrayList arrayListI0 = q0.T.i0((CameraManager) K().getSystemService("camera"), this.f6403Q0);
        if (i2 < 0 || i2 >= arrayListI0.size()) {
            return null;
        }
        return (String) arrayListI0.get(i2);
    }

    private void L6() {
        try {
            this.f6392F0.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
            h4(this.f6392F0.build(), this.L1, this.J1, this.f6440y0);
            this.f6440y0.removeCallbacks(this.C1);
            this.f6440y0.postDelayed(this.C1, 500L);
            this.D1 = 5;
        } catch (CameraAccessException e3) {
            e3.printStackTrace();
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M6(boolean z2) {
        try {
            this.f6440y0.removeCallbacks(this.C1);
            if (this.f6421g1) {
                h4(this.f6392F0.build(), this.L1, this.J1, this.f6440y0);
                i4(this.f6392F0.build(), this.f6440y0);
            } else {
                this.f6392F0.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
                h4(this.f6392F0.build(), this.L1, this.J1, this.f6440y0);
                if (C0286o.f5629g0) {
                    d4((MeteringRectangle[]) this.f6392F0.get(CaptureRequest.CONTROL_AF_REGIONS), true);
                } else if (!q0.T.f6907a.f7089o || C0286o.f5620d0) {
                    if (C0286o.f5620d0) {
                        i4(this.f6392F0.build(), this.f6440y0);
                    } else {
                        i4(this.f6392F0.build(), this.f6440y0);
                    }
                } else if (Y4() || z2) {
                    f6();
                } else {
                    i4(this.f6392F0.build(), this.f6440y0);
                }
            }
            this.D1 = 0;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private int O4() {
        return C0286o.f5642m.e("LOW_POWER_MODE") > 0 ? 500 : 250;
    }

    private void P5() {
        A5(null, 0.0f, false);
        try {
            if (((Integer) this.f6394H0.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() <= 0 || ((Integer) this.f6392F0.get(CaptureRequest.CONTROL_AF_MODE)).intValue() != 4) {
                return;
            }
            m6(this.f6392F0);
            h4(this.f6392F0.build(), this.L1, this.J1, this.f6440y0);
            l6(this.f6392F0);
            i4(this.f6392F0.build(), this.f6440y0);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private void Q5() {
        Integer numW4;
        if (q0.T.f6907a.f7087n && (numW4 = w4()) != null) {
            float fMax = Math.max(0.0f, Math.min(1.0f, numW4.intValue() / 100.0f));
            if (this.f6394H0 == null) {
                return;
            }
            try {
                this.f6392F0.set(CaptureRequest.CONTROL_AF_MODE, 0);
                try {
                    float fFloatValue = ((Float) this.f6394H0.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE)).floatValue();
                    this.f6392F0.set(CaptureRequest.LENS_FOCUS_DISTANCE, Float.valueOf(fFloatValue - (fMax * Math.abs(fFloatValue - 0.0f))));
                    CaptureRequest captureRequestBuild = this.f6392F0.build();
                    this.f6393G0 = captureRequestBuild;
                    i4(captureRequestBuild, this.f6440y0);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R4(TotalCaptureResult totalCaptureResult) throws CameraAccessException {
        C0286o.f5591Q0 = totalCaptureResult;
        b6(totalCaptureResult);
        long time = new Date().getTime() - this.f6425j0.getTime();
        this.f6425j0 = new Date();
        if (new Date().getTime() - this.f6424i0.getTime() >= O4()) {
            this.f6424i0 = new Date();
            String str = (String) totalCaptureResult.get(CaptureResult.LOGICAL_MULTI_CAMERA_ACTIVE_PHYSICAL_ID);
            Iterator it = this.f6396J0.entrySet().iterator();
            while (it.hasNext()) {
                if (((String) ((Map.Entry) it.next()).getKey()).equals(str)) {
                    this.f6418f0.Z0(totalCaptureResult, this.f6394H0, time);
                    return;
                }
            }
            this.f6418f0.Z0(totalCaptureResult, this.f6394H0, time);
        }
    }

    private boolean T4() {
        return C0286o.f5574I == 0 && C0286o.f5642m.e("USER_PREFS_PHOTO_MODE") == T.k.BRACKET.d();
    }

    private boolean U4() {
        return this.S1 || this.T1;
    }

    private boolean V4() {
        CaptureRequest.Builder builder = this.f6392F0;
        if (builder == null || !q0.T.f6907a.f7075h) {
            return false;
        }
        CaptureRequest.Key key = CaptureRequest.CONTROL_AE_MODE;
        return ((Integer) builder.get(key)).intValue() == 3 || ((Integer) this.f6392F0.get(key)).intValue() == 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:142:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0449  */
    /* JADX WARN: Type inference failed for: r3v41, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V5(int r17, int r18) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 1131
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.C0389b0.V5(int, int):void");
    }

    private boolean W4() {
        return C0286o.f5572H > 1 && q0.T.A0(q0.T.g0(C0286o.f5572H).f5521b) > 0 && q0.T.S0(q0.T.g0(C0286o.f5572H).f5522c) > 0;
    }

    private boolean X4() {
        return q0.T.A0(q0.T.g0(C0286o.f5572H).f5521b) > 0 || q0.T.S0(q0.T.g0(C0286o.f5572H).f5522c) > 0;
    }

    private boolean Y4() {
        if (q0.T.f6907a.f7075h) {
            return q0.T.t0(q0.T.k0().f5520a) == T.h.FLASH_ON || q0.T.t0(q0.T.k0().f5520a) == T.h.FLASH_AUTO;
        }
        return false;
    }

    private MeteringRectangle Z5(PointF pointF) {
        int iWidth;
        int i2;
        float fHeight;
        float f3;
        int i3;
        float fHeight2;
        float f4;
        int iHeight;
        int iHeight2;
        int iHeight3;
        Rect rect = (Rect) this.f6394H0.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
        int iWidth2 = rect.width();
        int iHeight4 = rect.height();
        if (iWidth2 >= iHeight4) {
            iWidth2 = iHeight4;
        }
        int i4 = (int) (iWidth2 / 3.5f);
        r rVar = this.f6418f0;
        int iB = rVar != null ? rVar.b() : 1;
        if (iB == 0) {
            if (this.F1 == 90) {
                iWidth = rect.left + ((int) (rect.width() * pointF.x));
                i3 = rect.top;
                iHeight2 = (int) (rect.height() * pointF.y);
                iHeight3 = i3 + iHeight2;
            } else {
                iWidth = rect.right - ((int) (rect.width() * pointF.x));
                i2 = rect.bottom;
                iHeight = (int) (rect.height() * pointF.y);
                iHeight3 = i2 - iHeight;
            }
        } else if (iB == 8) {
            if (this.F1 == 90) {
                iWidth = rect.left + ((int) (rect.width() * (1.0f - pointF.x)));
                i3 = rect.top;
                fHeight2 = rect.height();
                f4 = pointF.y;
                iHeight2 = (int) (fHeight2 * (1.0f - f4));
                iHeight3 = i3 + iHeight2;
            } else {
                iWidth = rect.right - ((int) (rect.width() * (1.0f - pointF.x)));
                i2 = rect.bottom;
                fHeight = rect.height();
                f3 = pointF.y;
                iHeight = (int) (fHeight * (1.0f - f3));
                iHeight3 = i2 - iHeight;
            }
        } else if (this.F1 == 90) {
            iWidth = rect.left + ((int) (rect.width() * pointF.y));
            i3 = rect.top;
            fHeight2 = rect.height();
            f4 = pointF.x;
            iHeight2 = (int) (fHeight2 * (1.0f - f4));
            iHeight3 = i3 + iHeight2;
        } else {
            iWidth = rect.right - ((int) (rect.width() * pointF.y));
            i2 = rect.bottom;
            fHeight = rect.height();
            f3 = pointF.x;
            iHeight = (int) (fHeight * (1.0f - f3));
            iHeight3 = i2 - iHeight;
        }
        if (q0.T.f6907a.f7068e) {
            if (this.F1 == 90) {
                iWidth = rect.width() - iWidth;
            } else {
                iHeight3 = rect.height() - iHeight3;
            }
        }
        int i5 = i4 / 2;
        int i6 = iWidth - i5;
        int i7 = iHeight3 - i5;
        int i8 = rect.left;
        int iMax = Math.max(i8, Math.min(i6, (rect.width() + i8) - i4));
        int i9 = rect.top;
        return new MeteringRectangle(iMax, Math.max(i9, Math.min(i7, (rect.height() + i9) - i4)), i4, i4, 1000);
    }

    private void a6(T.j jVar) throws CameraAccessException {
        if (Build.VERSION.SDK_INT >= 30) {
            CameraManager cameraManager = (CameraManager) K().getSystemService("camera");
            ArrayList arrayListX = q0.T.X(cameraManager, false);
            String strE0 = q0.T.E0(cameraManager);
            if (strE0 == null) {
                return;
            }
            if (jVar == null) {
                jVar = q0.T.C0(strE0, q0.T.f6907a.f7007B0);
            }
            if (!jVar.c() || C0286o.f()) {
                return;
            }
            String str = this.f6429n0;
            if (str == null || q0.T.C0(str, q0.T.f6907a.f7007B0).f6957j) {
                T.j jVarC0 = q0.T.C0(strE0, q0.T.f6907a.f7007B0);
                Iterator it = arrayListX.iterator();
                while (it.hasNext()) {
                    T.j jVarC02 = q0.T.C0((String) it.next(), q0.T.f6907a.f7007B0);
                    if (jVarC02.f6952e == jVarC0.f6952e && jVarC02.f6954g == jVarC0.f6954g && !jVarC02.f6949b.equals(jVarC0.f6949b)) {
                        this.P1 = false;
                        this.u1 = true;
                        C0286o.y1 = jVarC02.f6949b;
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b5() {
        if (this.f6397K0 == 0 && this.f6398L0 == 0) {
            C0280i.l().z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b6(CaptureResult captureResult) throws CameraAccessException {
        CaptureResult.Key key = CaptureResult.CONTROL_AE_STATE;
        Integer num = (Integer) captureResult.get(key);
        if (num != null && num.intValue() != this.f6435t0) {
            this.f6435t0 = num.intValue();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("AE: ");
        sb.append(this.f6435t0);
        CaptureResult.Key key2 = CaptureResult.CONTROL_AF_STATE;
        Integer num2 = (Integer) captureResult.get(key2);
        Integer num3 = (Integer) captureResult.get(key);
        if (num2 != null && num2.intValue() != this.f6436u0) {
            this.f6436u0 = num2.intValue();
        }
        if (this.f6418f0 == null) {
            return;
        }
        C0562A c0562a = this.q1;
        if (c0562a != null && c0562a.f6863k && J6()) {
            this.q1.t();
        }
        if (num3 == null || num3.intValue() != 4) {
            this.f6437v0 = false;
            this.f6418f0.B(false);
        } else {
            this.f6437v0 = true;
            this.f6418f0.B(true);
        }
        int i2 = this.D1;
        if (i2 == 0) {
            if (captureResult.get(key2) != null) {
                int iIntValue = ((Integer) captureResult.get(key2)).intValue();
                T.i iVar = T.i.NOT_FOCUSED;
                this.f6405S0 = iVar;
                if (2 == iIntValue || 4 == iIntValue || !q0.T.f6907a.f7089o) {
                    this.f6405S0 = T.i.FOCUSED;
                } else if (iIntValue == 5) {
                    this.f6405S0 = T.i.FOCUS_FAILED_LOCKED;
                } else if (iIntValue == 1) {
                    this.f6405S0 = T.i.FOCUSING;
                } else if (iIntValue == 6) {
                    this.f6405S0 = iVar;
                } else {
                    this.f6405S0 = iVar;
                }
                this.f6418f0.w(this.f6405S0);
                return;
            }
            return;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                if (num3 == null || num3.intValue() == 2 || num3.intValue() == 3 || num3.intValue() == 5 || num3.intValue() == 4 || W4()) {
                    this.D1 = 3;
                    return;
                }
                return;
            }
            if (i2 != 3) {
                return;
            }
            Integer num4 = (Integer) captureResult.get(key2);
            if (q0.T.f6907a.f7089o) {
                if (num4 == null) {
                    return;
                }
                if (num4.intValue() != 4 && num4.intValue() != 5 && num4.intValue() != 2 && num4.intValue() != 0) {
                    return;
                }
            }
            if (num3 == null || 2 == num3.intValue() || 3 == num3.intValue() || 4 == num3.intValue() || 3 == num3.intValue() || W4()) {
                this.D1 = 4;
                this.f6440y0.removeCallbacks(this.C1);
                l4();
                return;
            }
            return;
        }
        Integer num5 = (Integer) captureResult.get(key2);
        if (num5 == null) {
            if (q0.T.f6907a.f7075h && (!Y4() || (Y4() && q0.T.h1()))) {
                this.D1 = 4;
                l4();
                return;
            } else if (!W4() || (Y4() && !(Y4() && q0.T.h1()))) {
                L6();
                return;
            } else {
                this.D1 = 4;
                l4();
                return;
            }
        }
        if (4 != num5.intValue() && 5 != num5.intValue() && 2 != num5.intValue()) {
            if (num5.intValue() == 0 || num5.intValue() == 6) {
                this.D1 = 0;
                if (((Integer) this.f6392F0.get(CaptureRequest.CONTROL_AF_MODE)).intValue() == 4) {
                    try {
                        f6();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                } else {
                    M6(false);
                }
                this.D1 = 3;
                return;
            }
            return;
        }
        if (num3 != null && (((Y4() && (!Y4() || !q0.T.h1())) || !W4()) && ((V4() || num3.intValue() != 2) && ((!V4() || num3.intValue() != 3) && (V4() || num3.intValue() != 4))))) {
            L6();
        } else {
            this.D1 = 4;
            l4();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c5(AbstractActivityC0157u abstractActivityC0157u, String str, Uri uri) {
        Handler handler;
        if (uri != null) {
            try {
                abstractActivityC0157u.getContentResolver().notifyChange(uri, null);
            } catch (Exception unused) {
                if (this.f6407U0) {
                    this.Y1 = true;
                    this.Z1 = uri;
                }
            }
        }
        this.W1 = true;
        if (!this.X1 && (handler = this.f6440y0) != null) {
            handler.postDelayed(new Runnable() { // from class: p0.a0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6379a.b5();
                }
            }, 100L);
        }
        try {
            if (uri.getPath().contains(".mp4")) {
                abstractActivityC0157u.sendBroadcast(new Intent("android.hardware.action.NEW_VIDEO", uri));
            } else {
                abstractActivityC0157u.sendBroadcast(new Intent("android.hardware.action.NEW_PICTURE", uri));
                abstractActivityC0157u.sendBroadcast(new Intent("com.android.camera.NEW_PICTURE", uri));
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c6(String str, int i2, boolean z2) {
        String str2;
        if (D0()) {
            return;
        }
        o oVar = new o();
        if (K() != null) {
            String str3 = "";
            if (z2) {
                str2 = "Error " + i2;
            } else {
                str2 = "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Can't connect to camera. Press Ok to restart.");
            if (!str.equals("")) {
                str3 = "\n\nReason:\n" + str;
            }
            sb.append(str3);
            T.n.H2(str2, sb.toString(), true, false, oVar).x2(P(), "dialog");
        }
    }

    private void d4(MeteringRectangle[] meteringRectangleArr, boolean z2) throws CameraAccessException {
        if (!q0.T.f6907a.f7089o || ((Integer) this.f6394H0.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() <= 0) {
            this.f6392F0.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
            CaptureRequest captureRequestBuild = this.f6392F0.build();
            this.f6393G0 = captureRequestBuild;
            h4(captureRequestBuild, this.L1, this.J1, this.f6440y0);
            if (C0286o.f5635i0 == C0286o.b.AUTO && ((Integer) this.f6394H0.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue() > 0) {
                this.f6392F0.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr);
            }
        } else {
            this.f6392F0.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 0);
            k6(this.f6392F0);
            CaptureRequest captureRequestBuild2 = this.f6392F0.build();
            this.f6393G0 = captureRequestBuild2;
            h4(captureRequestBuild2, this.L1, this.J1, this.f6440y0);
            this.f6392F0.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr);
            if (C0286o.f5635i0 == C0286o.b.AUTO && ((Integer) this.f6394H0.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue() > 0) {
                this.f6392F0.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr);
            }
            if (z2) {
                l6(this.f6392F0);
                h4(this.f6392F0.build(), this.L1, this.J1, this.f6440y0);
                this.f6392F0.set(CaptureRequest.CONTROL_AF_MODE, 1);
                m6(this.f6392F0);
                h4(this.f6392F0.build(), this.L1, this.J1, this.f6440y0);
                l6(this.f6392F0);
            } else {
                this.f6392F0.set(CaptureRequest.CONTROL_AF_MODE, 4);
                l6(this.f6392F0);
                this.f6393G0 = this.f6392F0.build();
            }
        }
        i4(this.f6392F0.build(), this.f6440y0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d5(G.a aVar, String str, final AbstractActivityC0157u abstractActivityC0157u) {
        C0280i.l().F(aVar, true);
        try {
            MediaScannerConnection.scanFile(abstractActivityC0157u, new String[]{str}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: p0.Z
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public final void onScanCompleted(String str2, Uri uri) {
                    this.f6373a.c5(abstractActivityC0157u, str2, uri);
                }
            });
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private void e4() {
        int iIndexOfChild;
        AutoFitTextureView autoFitTextureView = this.f6431p0;
        if (autoFitTextureView != null && autoFitTextureView.getSurfaceTexture() != null) {
            this.f6431p0.getSurfaceTexture().release();
            if (this.f6431p0.getParent() != null) {
                ((FrameLayout) this.f6431p0.getParent()).removeView(this.f6431p0);
            }
        }
        this.f6431p0 = null;
        AbstractActivityC0157u abstractActivityC0157uK = K();
        if (!j4() || abstractActivityC0157uK == null) {
            return;
        }
        AutoFitTextureView autoFitTextureView2 = new AutoFitTextureView(abstractActivityC0157uK);
        this.f6431p0 = autoFitTextureView2;
        autoFitTextureView2.setTag(C0286o.f5581L0);
        this.f6431p0.setSurfaceTextureListener(this.I1);
        FrameLayout frameLayout = (FrameLayout) this.f6430o0.getParent();
        View viewFindViewWithTag = frameLayout.findViewWithTag("BLUR_VIEW_PARENT_TAG");
        if (viewFindViewWithTag == null || (iIndexOfChild = frameLayout.indexOfChild(viewFindViewWithTag)) <= 0) {
            frameLayout.addView(this.f6431p0);
        } else {
            frameLayout.addView(this.f6431p0, iIndexOfChild);
        }
        this.f6431p0.setOpaque(false);
        this.f6431p0.getLayoutParams().width = -2;
        this.f6431p0.getLayoutParams().height = -2;
        ((FrameLayout.LayoutParams) this.f6431p0.getLayoutParams()).gravity = 17;
        g5(this.f6438w0.getWidth(), this.f6438w0.getHeight());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e5() {
        if (this.W1) {
            return;
        }
        this.X1 = true;
        if (this.f6397K0 == 0 && this.f6398L0 == 0) {
            C0280i.l().z();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f5() {
        try {
            this.q1.q();
            this.q1 = null;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    private void h4(CaptureRequest captureRequest, CameraCaptureSession.CaptureCallback captureCallback, CameraExtensionSession$ExtensionCaptureCallback cameraExtensionSession$ExtensionCaptureCallback, Handler handler) throws CameraAccessException {
        if (z6()) {
            return;
        }
        if (!C0286o.f5657t0 || C0286o.f5659u0 || Build.VERSION.SDK_INT < 31) {
            this.f6432q0.capture(captureRequest, captureCallback, handler);
        } else if (cameraExtensionSession$ExtensionCaptureCallback != this.J1) {
            this.f6433r0.capture(captureRequest, new ExecutorC0579p(handler), cameraExtensionSession$ExtensionCaptureCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h6() {
        T.l lVar;
        G.a aVar;
        int size = this.v1.size();
        int size2 = this.w1.size();
        int size3 = this.x1.size();
        if (size <= 0 || size2 <= 0 || size3 <= 0) {
            return;
        }
        Image image = (Image) this.v1.remove(0);
        synchronized (this.w1) {
            lVar = (T.l) this.w1.remove(0);
        }
        Integer num = (Integer) this.x1.remove(0);
        if (num.intValue() == 32 || num.intValue() == 37 || num.intValue() == 38 || num.intValue() == 36) {
            synchronized (this.z1) {
                aVar = (G.a) this.z1.remove(0);
                synchronized (this.B1) {
                    this.B1.add(aVar);
                }
            }
        } else {
            if (q0.T.f6907a.f7009C0) {
                synchronized (this.y1) {
                    synchronized (this.A1) {
                        this.A1.add((G.a) this.y1.remove(0));
                    }
                }
                image.close();
                this.f6397K0--;
                return;
            }
            synchronized (this.y1) {
                aVar = (G.a) this.y1.remove(0);
                synchronized (this.A1) {
                    this.A1.add(aVar);
                }
            }
        }
        G.a aVar2 = aVar;
        r rVar = this.f6418f0;
        Location locationK = rVar != null ? rVar.k() : null;
        if (locationK != null && locationK.getProvider().equals("fused")) {
            locationK.setProvider("gps");
        }
        this.f6387A0.post(new RunnableC0581s(image, null, aVar2, this, ((Integer) q0.T.f6907a.f7059b.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue(), this.f6418f0.b(), locationK, num.intValue(), q0.T.f6907a.f7068e && C0286o.f5642m.b("MIRROR_SELFIE"), q0.T.f6907a.f7059b, lVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i4(CaptureRequest captureRequest, Handler handler) throws CameraAccessException {
        if (z6()) {
            this.f6432q0.setRepeatingBurst(((CameraConstrainedHighSpeedCaptureSession) this.f6432q0).createHighSpeedRequestList(captureRequest), this.L1, handler);
        } else if (!C0286o.f5657t0 || C0286o.f5659u0 || Build.VERSION.SDK_INT < 31) {
            this.f6432q0.setRepeatingRequest(captureRequest, this.L1, handler);
        } else {
            this.f6433r0.setRepeatingRequest(captureRequest, new ExecutorC0579p(handler), this.J1);
        }
    }

    private void i6(Bitmap bitmap, G.a aVar) {
        T.l lVar;
        r rVar = this.f6418f0;
        Location locationK = rVar != null ? rVar.k() : null;
        if (locationK != null && locationK.getProvider().equals("fused")) {
            locationK.setProvider("gps");
        }
        synchronized (this.w1) {
            lVar = (T.l) this.w1.remove(0);
        }
        this.f6387A0.post(new RunnableC0581s(null, bitmap, aVar, this, ((Integer) this.f6394H0.get(CameraCharacteristics.SENSOR_ORIENTATION)).intValue(), this.f6418f0.b(), locationK, -1, q0.T.f6907a.f7068e && C0286o.f5642m.b("MIRROR_SELFIE"), this.f6394H0, lVar));
    }

    private void k6(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0167 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0178  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l4() throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 1451
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.C0389b0.l4():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ OutputConfiguration l5(boolean z2, Surface surface) {
        OutputConfiguration outputConfiguration = new OutputConfiguration(surface);
        int i2 = 0;
        if (C0286o.y1.equals("")) {
            this.u1 = false;
        }
        if (this.u1 && !this.P1) {
            outputConfiguration.setPhysicalCameraId(C0286o.y1);
        }
        if (z2 && J6()) {
            DynamicRangeProfiles dynamicRangeProfilesA = AbstractC0395c.a(this.f6394H0.get(CameraCharacteristics.REQUEST_AVAILABLE_DYNAMIC_RANGE_PROFILES));
            Long[] lArr = {2L, 4L};
            if (dynamicRangeProfilesA != null && dynamicRangeProfilesA.getSupportedProfiles() != null) {
                Set supportedProfiles = dynamicRangeProfilesA.getSupportedProfiles();
                while (true) {
                    if (i2 >= 2) {
                        break;
                    }
                    if (supportedProfiles.contains(lArr[i2])) {
                        C0569f c0569f = q0.T.f6907a;
                        if (c0569f.f7050X) {
                            outputConfiguration.setDynamicRangeProfile(lArr[i2].longValue());
                            break;
                        }
                        if (c0569f.f7052Y) {
                            outputConfiguration.setDynamicRangeProfile(lArr[i2].longValue());
                            break;
                        }
                    }
                    i2++;
                }
            } else if (q0.T.f6907a.f7064c1 && C4() != -1) {
                C0569f c0569f2 = q0.T.f6907a;
                if (!c0569f2.f7050X) {
                    boolean z3 = c0569f2.f7052Y;
                }
            }
        }
        return outputConfiguration;
    }

    private void l6(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 0);
    }

    private void m6(CaptureRequest.Builder builder) {
        builder.set(CaptureRequest.CONTROL_AF_TRIGGER, 1);
    }

    private void n4() {
        this.u1 = false;
        this.f6429n0 = null;
    }

    private void n6(CaptureRequest.Builder builder) {
        if (C0286o.x1.length > 0) {
            int iE = C0286o.f5642m.e("ANTI_BANDING_MODE");
            if (!q0.T.m(C0286o.x1, iE)) {
                iE = q0.T.m(C0286o.x1, 3) ? 3 : 0;
                C0286o.f5642m.l("ANTI_BANDING_MODE", iE);
            }
            builder.set(CaptureRequest.CONTROL_AE_ANTIBANDING_MODE, Integer.valueOf(iE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o4(boolean z2) {
        try {
            try {
                if (this.o1) {
                    E6(true, false);
                }
                if (this.f6423h1) {
                    D6();
                }
                C0562A c0562a = this.q1;
                if (c0562a != null && c0562a.f6863k) {
                    c0562a.O(true, false, false);
                }
                Timer timer = this.t1;
                if (timer != null) {
                    timer.cancel();
                    this.t1 = null;
                }
                this.f6397K0 = 0;
                this.f6398L0 = 0;
                this.v1.clear();
                synchronized (this.w1) {
                    this.w1.clear();
                }
                this.x1.clear();
                synchronized (this.y1) {
                    this.y1.clear();
                }
                synchronized (this.z1) {
                    this.z1.clear();
                }
                synchronized (this.A1) {
                    this.A1.clear();
                }
                synchronized (this.B1) {
                    this.B1.clear();
                }
                this.S1 = false;
                this.T1 = false;
                this.E1.tryAcquire();
                CameraCaptureSession cameraCaptureSession = this.f6432q0;
                if (cameraCaptureSession != null) {
                    cameraCaptureSession.close();
                    this.f6432q0 = null;
                }
                CameraExtensionSession cameraExtensionSession = this.f6433r0;
                if (cameraExtensionSession != null && Build.VERSION.SDK_INT >= 31) {
                    cameraExtensionSession.close();
                    this.f6433r0 = null;
                }
                CameraDevice cameraDevice = this.f6434s0;
                if (cameraDevice != null) {
                    cameraDevice.close();
                    this.f6434s0 = null;
                }
                ImageReader imageReader = this.f6390D0;
                if (imageReader != null) {
                    imageReader.close();
                    this.f6390D0 = null;
                }
                ImageReader imageReader2 = this.f6391E0;
                if (imageReader2 != null) {
                    imageReader2.close();
                    this.f6391E0 = null;
                }
                C0562A c0562a2 = this.q1;
                if (c0562a2 != null) {
                    if (z2) {
                        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: p0.w
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f6634a.f5();
                            }
                        });
                    } else {
                        c0562a2.q();
                        this.q1 = null;
                    }
                }
            } catch (Exception e3) {
                Log.e("ProShot", "already closed: " + e3.getMessage());
            }
            this.E1.release();
        } catch (Throwable th) {
            this.E1.release();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o5() throws CameraAccessException {
        int i2 = C0286o.f5574I;
        if (i2 == 0) {
            I6();
            return;
        }
        if (i2 == 1) {
            this.q1.O(false, true, false);
            return;
        }
        if (i2 == 2) {
            this.q1.O(false, true, false);
        } else if (i2 == 3) {
            D6();
        } else {
            if (i2 != 4) {
                return;
            }
            E6(false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean p5(String str, G.a aVar) {
        return Objects.equals(aVar.h(), str);
    }

    private void p6(CaptureRequest.Builder builder, float f3) {
        if (q0.T.f6907a.f7077i) {
            builder.set(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(B4(f3)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean q5(String str, G.a aVar) {
        return Objects.equals(aVar.h(), str);
    }

    private void q6(CaptureRequest.Builder builder, boolean z2) {
        if (q0.T.f6907a.f7075h) {
            if (W4() && q0.T.t0(q0.T.k0().f5520a) == T.h.FLASH_OFF) {
                builder.set(CaptureRequest.FLASH_MODE, 0);
                return;
            }
            if (z2 && q0.T.t0(q0.T.k0().f5520a) == T.h.FLASH_OFF) {
                try {
                    builder.set(CaptureRequest.FLASH_MODE, 0);
                    builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                    h4(builder.build(), this.L1, this.J1, this.f6440y0);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            int i2 = h.f6458b[q0.T.t0(q0.T.k0().f5520a).ordinal()];
            if (i2 == 1) {
                builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                builder.set(CaptureRequest.FLASH_MODE, 0);
                return;
            }
            if (i2 == 2) {
                builder.set(CaptureRequest.CONTROL_AE_MODE, 3);
                builder.set(CaptureRequest.FLASH_MODE, 0);
            } else if (i2 == 3) {
                builder.set(CaptureRequest.CONTROL_AE_MODE, 2);
                builder.set(CaptureRequest.FLASH_MODE, 0);
            } else {
                if (i2 != 4) {
                    return;
                }
                builder.set(CaptureRequest.CONTROL_AE_MODE, 1);
                builder.set(CaptureRequest.FLASH_MODE, 2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r4, reason: merged with bridge method [inline-methods] */
    public void g5(final int i2, final int i3) {
        float f3;
        AbstractActivityC0157u abstractActivityC0157uK = K();
        if (this.f6430o0 == null || this.f6438w0 == null || abstractActivityC0157uK == null) {
            return;
        }
        if (Looper.myLooper() != Looper.getMainLooper()) {
            abstractActivityC0157uK.runOnUiThread(new Runnable() { // from class: p0.A
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6161a.g5(i2, i3);
                }
            });
            return;
        }
        Log.d("vf size", i2 + ", " + i3);
        r rVar = this.f6418f0;
        int iB = rVar != null ? rVar.b() : 1;
        int i4 = iB == 0 ? -90 : iB == 8 ? 90 : 0;
        Matrix matrix = new Matrix();
        Matrix matrix2 = new Matrix();
        float f4 = i2;
        float f5 = i3;
        RectF rectF = new RectF(0.0f, 0.0f, f4, f5);
        RectF rectF2 = new RectF(0.0f, 0.0f, this.f6438w0.getHeight(), this.f6438w0.getWidth());
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        C0569f c0569f = q0.T.f6907a;
        if (c0569f != null) {
            int i5 = c0569f.f7068e ? (360 - ((c0569f.f7005A0 + i4) % 360)) % 360 : ((c0569f.f7005A0 - i4) + 360) % 360;
            float width = this.f6438w0.getWidth() / this.f6438w0.getHeight();
            C0569f c0569f2 = q0.T.f6907a;
            int i6 = c0569f2.f7005A0;
            if (i6 == 90 || i6 == 270 ? iB == 0 || iB == 8 : !(iB == 0 || iB == 8)) {
                i5 += 180;
                f3 = 1.0f;
                width = 1.0f;
            } else {
                f3 = 1.0f / width;
            }
            if (c0569f2.f7068e) {
                width *= -1.0f;
            }
            matrix2.postScale(width * 1.0f, f3 * 1.0f, fCenterX, fCenterY);
            matrix2.postRotate(i5, fCenterX, fCenterY);
        }
        if (iB == 0 || iB == 8) {
            rectF2.offset(fCenterX - rectF2.centerX(), fCenterY - rectF2.centerY());
            matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.FILL);
            float fMax = Math.max(f5 / this.f6438w0.getHeight(), f4 / this.f6438w0.getWidth());
            matrix.postScale(fMax, fMax, fCenterX, fCenterY);
            matrix.postRotate(i4, fCenterX, fCenterY);
        } else if (iB == 9) {
            matrix.postRotate(180.0f, fCenterX, fCenterY);
        }
        this.f6430o0.setTransform(matrix);
        AutoFitTextureView autoFitTextureView = this.f6431p0;
        if (autoFitTextureView != null) {
            autoFitTextureView.setTransform(matrix2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r5() throws CameraAccessException {
        if (this.f6432q0 != null) {
            try {
                A5(null, 0.0f, false);
                this.f6432q0.stopRepeating();
                this.f6432q0.abortCaptures();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        this.f6440y0.postDelayed(new g(), this.f6406T0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void k5(final boolean z2, final boolean z3) throws Exception {
        int i2;
        ImageReader imageReader;
        try {
            if (this.f6434s0 == null) {
                if (!C0286o.f5595S0 || C0286o.f5605X0 <= C0286o.f5607Y0) {
                    return;
                }
                C0286o.f5607Y0 = C0286o.f5605X0;
                this.f6440y0.postDelayed(new Runnable() { // from class: p0.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6185a.h5();
                    }
                }, 1000L);
                return;
            }
            final boolean zD4 = D4();
            if (!zD4) {
                this.f6415c1 = false;
            }
            y6();
            SurfaceTexture surfaceTexture = this.f6430o0.getSurfaceTexture();
            if (surfaceTexture == null) {
                return;
            }
            surfaceTexture.setDefaultBufferSize(this.f6438w0.getWidth(), this.f6438w0.getHeight());
            if (zD4) {
                this.f6392F0 = this.f6434s0.createCaptureRequest(3);
            } else {
                this.f6392F0 = this.f6434s0.createCaptureRequest(1);
            }
            Surface surface = new Surface(surfaceTexture);
            ArrayList arrayList = new ArrayList();
            int i3 = C0286o.f5574I;
            int iE = C0286o.f5642m.e("USER_PREFS_TIMELAPSE_PHOTO_OR_VIDEO");
            C0286o.f5583M0 = false;
            if ((i3 == 1 || i3 == 3 || (i3 == 4 && iE == 1)) && j4()) {
                C0286o.f5583M0 = true;
            } else if (Build.VERSION.SDK_INT < 30 || !j4()) {
                this.f6392F0.addTarget(surface);
                arrayList.add(surface);
            } else {
                C0286o.f5583M0 = true;
            }
            if (j4()) {
                InterfaceC0595f interfaceC0595f = this.f6417e1;
                if (interfaceC0595f != null) {
                    interfaceC0595f.c();
                }
                Surface surface2 = this.f6419f1;
                if (surface2 != null) {
                    surface2.release();
                }
                SurfaceTexture surfaceTexture2 = this.f6431p0.getSurfaceTexture();
                if (surfaceTexture2 == null) {
                    Handler handler = this.f6440y0;
                    if (handler != null) {
                        handler.postDelayed(new Runnable() { // from class: p0.D
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                this.f6194a.i5(z2, z3);
                            }
                        }, 100L);
                        return;
                    }
                    return;
                }
                surfaceTexture2.setDefaultBufferSize(this.f6412Z0.getWidth(), this.f6412Z0.getHeight());
                Surface surface3 = new Surface(surfaceTexture2);
                this.f6417e1 = new RunnableC0593d(C0286o.f5644n, this.f6412Z0.getWidth(), this.f6412Z0.getHeight());
                this.f6417e1.d((InterfaceC0594e) C0591b.class.newInstance());
                this.f6417e1.a(surface3);
                Surface surfaceB = this.f6417e1.b();
                this.f6419f1 = surfaceB;
                ((RunnableC0593d) this.f6417e1).k(this.f6418f0.i0());
                ((RunnableC0593d) this.f6417e1).f7194L = !C0286o.f5583M0;
                this.f6392F0.addTarget(surfaceB);
                arrayList.add(surfaceB);
            } else {
                InterfaceC0595f interfaceC0595f2 = this.f6417e1;
                if (interfaceC0595f2 != null) {
                    interfaceC0595f2.c();
                    this.f6417e1 = null;
                }
                Surface surface4 = this.f6419f1;
                if (surface4 != null) {
                    surface4.release();
                    this.f6419f1 = null;
                }
            }
            if (zD4) {
                if (!z3) {
                    try {
                        Surface surface5 = this.p1;
                        if (surface5 != null) {
                            surface5.release();
                        }
                        if (J6()) {
                            int iC4 = C4();
                            if (iC4 == -1) {
                                throw new Exception("Failed to create MediaCodec Recorder for 10 Bit video");
                            }
                            this.q1.K(iC4);
                            arrayList.add(this.q1.u());
                            this.f6392F0.addTarget(this.q1.u());
                        } else {
                            Surface surfaceCreatePersistentInputSurface = MediaCodec.createPersistentInputSurface();
                            this.p1 = surfaceCreatePersistentInputSurface;
                            this.q1 = new C0562A(this, surfaceCreatePersistentInputSurface, this.r1, K());
                            arrayList.add(this.p1);
                            this.f6392F0.addTarget(this.p1);
                        }
                    } catch (Exception e3) {
                        if (C0286o.f5595S0) {
                            if (C0286o.f5605X0 == 2) {
                                C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_IN_VIDEO_MODE", false);
                            }
                            C0286o.f5607Y0 = C0286o.f5605X0;
                            if (this.R1) {
                                return;
                            }
                            this.R1 = true;
                            this.f6440y0.postDelayed(new Runnable() { // from class: p0.E
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f6206a.j5();
                                }
                            }, 1000L);
                            return;
                        }
                        if (!this.f6414b1 && C0286o.f5642m.e("USER_PREFS_VIDEO_QUALITY_INDEX") >= 2 && !C0286o.f5642m.b("REDUCE_VIDEO_HQ_PLUS_BITRATE_HACK")) {
                            this.f6414b1 = true;
                            k5(z2, z3);
                            return;
                        }
                        e3.printStackTrace();
                        C0562A c0562a = this.q1;
                        if (c0562a != null) {
                            try {
                                c0562a.I(false);
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                        }
                        this.f6440y0.postDelayed(new Runnable() { // from class: p0.F
                            @Override // java.lang.Runnable
                            public final void run() throws Exception {
                                this.f6218a.k5(z2, z3);
                            }
                        }, 1000L);
                        return;
                    }
                }
            } else if (C0286o.f5574I != 3 || !q0.T.f6907a.f7095r) {
                if (C0286o.f5657t0 && !C0286o.f5663w0) {
                    arrayList.add(this.f6390D0.getSurface());
                } else if (q0.T.f6907a.f7103v) {
                    int iE2 = C0286o.f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE");
                    if (iE2 == 0 || iE2 == 1) {
                        arrayList.add(this.f6390D0.getSurface());
                    } else if (iE2 == 2) {
                        ImageReader imageReader2 = this.f6391E0;
                        if (imageReader2 == null || imageReader2.getSurface() == null) {
                            C0286o.f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", 0);
                            arrayList.add(this.f6390D0.getSurface());
                        } else {
                            arrayList.add(this.f6391E0.getSurface());
                            if (q0.T.f6907a.f7009C0) {
                                arrayList.add(this.f6390D0.getSurface());
                            }
                        }
                    } else if (iE2 == 3 || iE2 == 4) {
                        arrayList.add(this.f6390D0.getSurface());
                        ImageReader imageReader3 = this.f6391E0;
                        if (imageReader3 == null || imageReader3.getSurface() == null) {
                            C0286o.f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", 0);
                        } else {
                            arrayList.add(this.f6391E0.getSurface());
                        }
                    }
                } else {
                    arrayList.add(this.f6390D0.getSurface());
                    C0286o.f5642m.l("USER_PREFS_IMAGE_FORMAT_MODE", 0);
                }
            }
            if (this.f6414b1) {
                C0286o.f5642m.i("REDUCE_VIDEO_HQ_PLUS_BITRATE_HACK", true);
                this.f6414b1 = false;
            }
            p pVar = new p(z3, z2);
            int imageFormat = this.f6403Q0;
            if (C0286o.f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE") >= 2 && (imageReader = this.f6391E0) != null) {
                imageFormat = imageReader.getImageFormat();
            }
            q0.T.f6907a.f7036Q = q0.T.x0(this.f6394H0, C0286o.e.HIGH, imageFormat);
            q0.T.f6907a.f7038R = q0.T.x0(this.f6394H0, C0286o.e.MID, imageFormat);
            q0.T.f6907a.f7040S = q0.T.x0(this.f6394H0, C0286o.e.LOW, imageFormat);
            q0.T.f6907a.f7042T = q0.T.x0(this.f6394H0, C0286o.e.OPTIMIZED_HIGH, imageFormat);
            q0.T.f6907a.f7044U = q0.T.x0(this.f6394H0, C0286o.e.ULTRA_LOW, imageFormat);
            C0286o.f5585N0 = true;
            if (z6() && !z3 && ((i2 = C0286o.f5574I) == 1 || i2 == 2)) {
                this.f6434s0.createConstrainedHighSpeedCaptureSession(arrayList, pVar, this.f6440y0);
                return;
            }
            if (C0286o.f5657t0 && !C0286o.f5659u0 && Build.VERSION.SDK_INT >= 31) {
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new OutputConfiguration((Surface) it.next()));
                }
                q qVar = new q(z2);
                AbstractC0451k.a();
                this.f6434s0.createExtensionSession(AbstractC0444j.a(C0286o.f5661v0.intValue(), arrayList2, new ExecutorC0579p(this.f6440y0), qVar));
                return;
            }
            SessionConfiguration sessionConfiguration = new SessionConfiguration(0, (List) Stream.of((List) arrayList.stream().map(new Function() { // from class: p0.G
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return this.f6231a.l5(zD4, (Surface) obj);
                }
            }).collect(Collectors.toList())).filter(new Predicate() { // from class: p0.H
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    return Objects.nonNull((List) obj);
                }
            }).flatMap(new Function() { // from class: p0.I
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ((List) obj).stream();
                }
            }).collect(Collectors.toList()), new ExecutorC0579p(this.f6440y0), pVar);
            if (this.f6390D0 != null && !this.s1 && ((C0286o.f5574I == 0 || q0.T.v1()) && j4())) {
                StreamConfigurationMap streamConfigurationMap = (StreamConfigurationMap) this.f6394H0.get(CameraCharacteristics.SCALER_STREAM_CONFIGURATION_MAP);
                Size size = new Size(this.f6390D0.getWidth(), this.f6390D0.getHeight());
                if (C0286o.f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE") == 2 && this.f6391E0 != null) {
                    size = new Size(this.f6391E0.getWidth(), this.f6391E0.getHeight());
                }
                Size[] outputSizes = streamConfigurationMap.getOutputSizes(this.f6403Q0);
                Size[] highResolutionOutputSizes = streamConfigurationMap.getHighResolutionOutputSizes(this.f6403Q0);
                if (highResolutionOutputSizes != null && highResolutionOutputSizes.length > 0 && !C0286o.f5595S0 && Arrays.asList(highResolutionOutputSizes).contains(size) && !Arrays.asList(outputSizes).contains(size) && q0.T.W0(size) >= 24000000) {
                    try {
                        if (!this.f6434s0.isSessionConfigurationSupported(sessionConfiguration) && !this.O1) {
                            this.O1 = true;
                            k5(z2, z3);
                            return;
                        }
                    } catch (IllegalArgumentException unused) {
                        if (!this.O1) {
                            this.O1 = true;
                            k5(z2, z3);
                            return;
                        }
                    } catch (UnsupportedOperationException unused2) {
                        if (!this.O1) {
                            this.O1 = true;
                            k5(z2, z3);
                            return;
                        }
                    }
                }
            }
            this.f6434s0.createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e5) {
            e5.printStackTrace();
            if (C0286o.f5595S0) {
                int i4 = C0286o.f5605X0;
                if (i4 == 0) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_ENABLED", false);
                } else if (i4 == 1) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_JPEG_ENABLED", false);
                } else if (i4 == 2) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_IN_VIDEO_MODE", false);
                }
                if (C0286o.f5605X0 > C0286o.f5607Y0) {
                    C0286o.f5607Y0 = C0286o.f5605X0;
                    if (this.R1) {
                        return;
                    }
                    this.R1 = true;
                    this.Q1 = true;
                    this.f6440y0.postDelayed(new Runnable() { // from class: p0.J
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f6249a.m5();
                        }
                    }, 1000L);
                }
            }
        } catch (IllegalStateException e6) {
            e6.printStackTrace();
        } catch (Exception e7) {
            e7.printStackTrace();
            if (C0286o.f5595S0) {
                int i5 = C0286o.f5605X0;
                if (i5 == 0) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_ENABLED", false);
                } else if (i5 == 1) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_WHILE_RAW_JPEG_ENABLED", false);
                } else if (i5 == 2) {
                    C0286o.f5642m.i("CAN_POSSIBLY_USE_VFP_IN_VIDEO_MODE", false);
                }
                C0286o.f5607Y0 = C0286o.f5605X0;
                Handler handler2 = this.f6440y0;
                if (handler2 == null || this.R1) {
                    return;
                }
                this.R1 = true;
                handler2.postDelayed(new Runnable() { // from class: p0.K
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6259a.n5();
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s5() {
        a5(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void s6(android.hardware.camera2.CaptureRequest.Builder r20, float r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 577
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.C0389b0.s6(android.hardware.camera2.CaptureRequest$Builder, float, boolean):void");
    }

    private void t6(CaptureRequest.Builder builder) {
        if (q0.T.f6907a.f7109y) {
            int iE = C0286o.f5642m.e("USER_PREFS_NOISE_REDUCTION_MODE");
            int i2 = 0;
            while (true) {
                int[] iArr = q0.T.f6907a.f7080j0;
                if (i2 >= iArr.length) {
                    iE = 0;
                    break;
                } else if (iE == iArr[i2]) {
                    break;
                } else {
                    i2++;
                }
            }
            builder.set(CaptureRequest.NOISE_REDUCTION_MODE, Integer.valueOf(iE));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u5() {
        this.Q1 = true;
        t5();
    }

    private void u6(CaptureRequest.Builder builder) {
        C0569f c0569f = q0.T.f6907a;
        boolean z2 = c0569f.f7097s;
        if (z2 && c0569f.f7099t) {
            if (c0569f.f7068e) {
                if (C0286o.f5642m.b("USER_PREFS_FRONT_STABILIZATION_MODE_OFF")) {
                    builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
                } else {
                    builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                }
            } else if (C0286o.f5642m.b("USER_PREFS_REAR_STABILIZATION_MODE_OFF")) {
                builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 0);
            } else {
                builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
            }
        } else if (z2) {
            if (c0569f.f7068e) {
                if (!C0286o.f5642m.b("USER_PREFS_FRONT_STABILIZATION_MODE_OFF")) {
                    builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
                }
            } else if (!C0286o.f5642m.b("USER_PREFS_REAR_STABILIZATION_MODE_OFF")) {
                builder.set(CaptureRequest.LENS_OPTICAL_STABILIZATION_MODE, 1);
            }
        }
        if (q0.T.f6907a.f7020I) {
            if (C0286o.f5642m.e("VIDEO_STABILIZATION") == 0 || !q0.T.e1()) {
                builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 0);
                return;
            }
            if (C0286o.f5642m.e("VIDEO_STABILIZATION") == 1 && q0.T.e1() && this.q1 != null) {
                CameraCharacteristics cameraCharacteristics = this.f6394H0;
                CameraCharacteristics.Key key = CameraCharacteristics.CONTROL_AVAILABLE_VIDEO_STABILIZATION_MODES;
                if (cameraCharacteristics.get(key) != null && ((int[]) this.f6394H0.get(key)).length > 0) {
                    for (int i2 : (int[]) this.f6394H0.get(key)) {
                        if (i2 == 2) {
                            builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 2);
                            return;
                        }
                    }
                }
                builder.set(CaptureRequest.CONTROL_VIDEO_STABILIZATION_MODE, 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v5() {
        C0562A c0562a;
        if (!D4() || (c0562a = this.q1) == null || c0562a.f6863k) {
            return;
        }
        try {
            c0562a.I(true);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|2|(2:14|(24:(0)(2:21|(1:23)(2:24|(1:26)(1:27)))|28|(2:33|(1:37))(1:32)|505|38|508|39|(5:518|42|(1:522)(2:46|523)|53|40)|520|54|(1:56)|57|(1:61)|62|63|(4:65|(6:68|(1:70)(3:71|(0)(4:75|(2:77|78)|79|527)|74)|73|526|74|66)|525|80)|524|81|82|(2:84|(1:86)(1:87))|88|(4:91|(3:532|93|535)(6:529|94|95|(9:516|97|(2:99|(2:101|(10:103|(2:105|106)(1:107)|108|109|509|110|111|515|112|113)(0))(0))(1:134)|513|135|136|(2:138|139)|140|(3:142|143|(3:531|145|146)(2:147|534))(67:530|148|149|(2:153|(1:155))|156|157|(3:163|164|(3:166|167|(2:169|170)(1:171))(2:173|(2:175|176)(1:177)))(1:161)|178|179|(3:503|185|(1:187))|192|193|(1:195)(1:(2:198|(1:202))(25:204|(3:214|215|(2:221|222))(3:210|211|(1:213))|223|(2:230|(1:(1:(1:(1:304)(2:296|(1:302)))(2:278|(1:284)))(2:260|(1:266)))(2:242|(1:248)))(1:229)|305|(6:311|312|(2:314|315)|(1:317)|(1:319)|(2:328|329)(2:323|(1:325)(1:326)))|310|330|(2:336|385)(14:337|(4:340|(3:537|342|540)(1:539)|538|338)|536|343|(1:345)(1:346)|347|(8:349|(2:351|(2:353|(1:355)(1:356))(1:357))(1:358)|360|(4:363|(2:365|542)(1:543)|366|361)|541|367|(1:369)(2:370|(5:372|(4:375|(3:557|377|560)(1:559)|558|373)|556|378|(1:380)(1:381))(1:382))|383)|359|360|(1:361)|541|367|(0)(0)|383)|386|(1:388)|389|(2:399|(1:398)(1:404))(3:393|394|(0)(0))|405|406|(2:412|413)|(1:415)(1:416)|(8:422|423|424|(1:426)|427|(5:433|(5:436|(4:439|(1:554)(3:551|443|555)|552|437)|549|444|434)|548|445|(1:447))|448|(1:450))(1:420)|451|(2:459|(1:(2:461|(2:547|466)(2:544|465))(2:545|467)))(0)|468|469|511|470|471))|196|223|(1:225)|230|(1:232)|(1:250)|(1:268)|(1:286)|304|305|(1:307)|311|312|(0)|(0)|(0)|(1:321)|328|329|310|330|(1:332)|336|385|386|(0)|389|(1:391)|399|(2:401|403)|398|405|406|(1:408)|410|412|413|(0)(0)|(1:418)|422|423|424|(0)|427|(7:429|431|433|(1:434)|548|445|(0))|448|(0)|451|(5:453|455|457|459|(2:(0)(0)|466))(0)|468|469|511|470|471))(0)|492|(2:494|561)(2:495|562))|533|89)|528|564)(1:19))(1:13)|10|28|(3:30|33|(2:35|37))(0)|505|38|508|39|(1:40)|520|54|(0)|57|(13:59|61|62|63|(0)|524|81|82|(0)|88|(1:89)|528|564)(0)|492|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:484:0x08a5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:485:0x08a6, code lost:
    
        r35 = r3;
        r4 = r5;
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0585 A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x058d A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x065f A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0685 A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x068e A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x06e3 A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TRY_ENTER, TRY_LEAVE, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x073b  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x0740  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0798 A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TRY_ENTER, TRY_LEAVE, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:436:0x07c2 A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:447:0x07ff A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TRY_LEAVE, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0828 A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TRY_ENTER, TRY_LEAVE, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:461:0x084a A[Catch: Exception -> 0x0254, NullPointerException -> 0x025a, CameraAccessException -> 0x0262, TryCatch #13 {CameraAccessException -> 0x0262, NullPointerException -> 0x025a, Exception -> 0x0254, blocks: (B:112:0x022f, B:139:0x029a, B:143:0x02a2, B:145:0x02a8, B:151:0x02c6, B:153:0x02cf, B:155:0x02d9, B:159:0x02f0, B:181:0x033e, B:183:0x0342, B:191:0x0378, B:195:0x03a4, B:225:0x0416, B:307:0x0567, B:332:0x05cf, B:334:0x05d2, B:337:0x05db, B:338:0x05fa, B:340:0x0600, B:342:0x060c, B:343:0x0610, B:347:0x0621, B:349:0x0626, B:356:0x0637, B:360:0x0650, B:361:0x0659, B:363:0x065f, B:365:0x0675, B:367:0x067d, B:369:0x0685, B:383:0x06cd, B:388:0x06e3, B:393:0x0701, B:408:0x0725, B:418:0x0746, B:420:0x074e, B:453:0x0830, B:455:0x0838, B:457:0x083c, B:459:0x0842, B:461:0x084a, B:463:0x085c, B:466:0x0863, B:467:0x0866, B:426:0x0798, B:429:0x079e, B:431:0x07a2, B:433:0x07a8, B:434:0x07bc, B:436:0x07c2, B:437:0x07c6, B:439:0x07cc, B:441:0x07e2, B:443:0x07f2, B:444:0x07f6, B:445:0x07f9, B:447:0x07ff, B:450:0x0828, B:413:0x0735, B:370:0x068e, B:372:0x0694, B:373:0x0698, B:375:0x069e, B:377:0x06af, B:378:0x06b3, B:380:0x06b9, B:381:0x06c2, B:315:0x057f, B:317:0x0585, B:319:0x058d, B:321:0x0595, B:323:0x0598, B:325:0x05a9, B:326:0x05c1, B:232:0x0426, B:234:0x042a, B:236:0x042f, B:238:0x0438, B:240:0x0442, B:242:0x0448, B:244:0x044e, B:246:0x0454, B:248:0x045c, B:250:0x0467, B:252:0x046b, B:254:0x0470, B:256:0x0479, B:258:0x0483, B:260:0x0489, B:262:0x048f, B:264:0x0495, B:266:0x049d, B:268:0x04b6, B:270:0x04ba, B:272:0x04bf, B:274:0x04c8, B:276:0x04d2, B:278:0x04d8, B:280:0x04de, B:282:0x04e4, B:284:0x04ec, B:286:0x04f6, B:288:0x04fa, B:290:0x04ff, B:292:0x0508, B:294:0x0512, B:296:0x0518, B:298:0x051e, B:300:0x0524, B:302:0x052c, B:198:0x03ac, B:200:0x03b4, B:202:0x03b9, B:206:0x03cb, B:210:0x03d3, B:217:0x03ff, B:221:0x0407, B:161:0x02fb, B:167:0x030b, B:169:0x0311, B:171:0x0318, B:175:0x032e), top: B:515:0x022f }] */
    /* JADX WARN: Removed duplicated region for block: B:494:0x08bd  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x08c2  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0866 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00dc A[Catch: Exception -> 0x00c4, NullPointerException -> 0x00cb, CameraAccessException -> 0x00d0, TRY_ENTER, TRY_LEAVE, TryCatch #11 {CameraAccessException -> 0x00d0, NullPointerException -> 0x00cb, Exception -> 0x00c4, blocks: (B:42:0x00a5, B:44:0x00b9, B:56:0x00dc, B:65:0x0102, B:66:0x010c, B:68:0x0112, B:71:0x0129, B:75:0x0137, B:77:0x0168, B:84:0x0184, B:86:0x019b, B:87:0x01a2, B:101:0x01f9, B:103:0x0204, B:105:0x020e), top: B:518:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f2 A[Catch: Exception -> 0x08a5, NullPointerException -> 0x08aa, CameraAccessException -> 0x08b0, TryCatch #20 {Exception -> 0x08a5, blocks: (B:38:0x0096, B:39:0x009a, B:40:0x009f, B:54:0x00d8, B:57:0x00de, B:62:0x00f9, B:81:0x017a, B:88:0x01a8, B:89:0x01b3, B:91:0x01b9, B:94:0x01ce, B:61:0x00f2), top: B:505:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0102 A[Catch: Exception -> 0x00c4, NullPointerException -> 0x00cb, CameraAccessException -> 0x00d0, TRY_ENTER, TryCatch #11 {CameraAccessException -> 0x00d0, NullPointerException -> 0x00cb, Exception -> 0x00c4, blocks: (B:42:0x00a5, B:44:0x00b9, B:56:0x00dc, B:65:0x0102, B:66:0x010c, B:68:0x0112, B:71:0x0129, B:75:0x0137, B:77:0x0168, B:84:0x0184, B:86:0x019b, B:87:0x01a2, B:101:0x01f9, B:103:0x0204, B:105:0x020e), top: B:518:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0184 A[Catch: Exception -> 0x00c4, NullPointerException -> 0x00cb, CameraAccessException -> 0x00d0, TRY_ENTER, TryCatch #11 {CameraAccessException -> 0x00d0, NullPointerException -> 0x00cb, Exception -> 0x00c4, blocks: (B:42:0x00a5, B:44:0x00b9, B:56:0x00dc, B:65:0x0102, B:66:0x010c, B:68:0x0112, B:71:0x0129, B:75:0x0137, B:77:0x0168, B:84:0x0184, B:86:0x019b, B:87:0x01a2, B:101:0x01f9, B:103:0x0204, B:105:0x020e), top: B:518:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b9 A[Catch: Exception -> 0x08a5, NullPointerException -> 0x08aa, CameraAccessException -> 0x08b0, TryCatch #20 {Exception -> 0x08a5, blocks: (B:38:0x0096, B:39:0x009a, B:40:0x009f, B:54:0x00d8, B:57:0x00de, B:62:0x00f9, B:81:0x017a, B:88:0x01a8, B:89:0x01b3, B:91:0x01b9, B:94:0x01ce, B:61:0x00f2), top: B:505:0x0096 }] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v82 */
    /* JADX WARN: Type inference failed for: r9v86 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void v6(int r40, int r41) throws android.hardware.camera2.CameraAccessException {
        /*
            Method dump skipped, instructions count: 2383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.C0389b0.v6(int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w5() throws CameraAccessException {
        if (this.f6440y0 != null) {
            o4(false);
            V5(this.f6426k0, this.f6427l0);
        }
    }

    private void w6(CaptureRequest.Builder builder) {
        int i2 = q0.T.k0().f5523d;
        if (i2 == 6500) {
            RggbChannelVector rggbChannelVectorA = AbstractC0570g.a(11400 - q0.T.k0().f5524e);
            builder.set(CaptureRequest.CONTROL_AWB_MODE, 0);
            builder.set(CaptureRequest.COLOR_CORRECTION_MODE, 0);
            builder.set(CaptureRequest.COLOR_CORRECTION_GAINS, rggbChannelVectorA);
            builder.set(CaptureRequest.COLOR_CORRECTION_TRANSFORM, new ColorSpaceTransform(new int[]{1, 1, 0, 1, 0, 1, 0, 1, 1, 1, 0, 1, 0, 1, 0, 1, 1, 1}));
            return;
        }
        Integer num = (Integer) this.f6394H0.get(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        if (num != null && (num.intValue() == 1 || num.intValue() == 3)) {
            builder.set(CaptureRequest.COLOR_CORRECTION_MODE, 2);
        }
        CaptureRequest.Key key = CaptureRequest.CONTROL_AWB_MODE;
        builder.set(key, 1);
        CaptureRequest.Key key2 = CaptureRequest.CONTROL_AWB_LOCK;
        builder.set(key2, Boolean.FALSE);
        if (C0286o.f5647o0) {
            builder.set(key2, Boolean.TRUE);
        } else if (C0286o.f5642m.e("CurrentCameraMode") > 0) {
            builder.set(key, Integer.valueOf(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x5() throws CameraAccessException {
        if (this.f6407U0) {
            return;
        }
        CameraCaptureSession cameraCaptureSession = this.f6432q0;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.stopRepeating();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            try {
                this.f6432q0.abortCaptures();
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        } else {
            CameraExtensionSession cameraExtensionSession = this.f6433r0;
            if (cameraExtensionSession != null && Build.VERSION.SDK_INT >= 31) {
                try {
                    cameraExtensionSession.stopRepeating();
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
        }
        Handler handler = this.f6440y0;
        if (handler != null) {
            handler.post(new Runnable() { // from class: p0.T
                @Override // java.lang.Runnable
                public final void run() throws CameraAccessException {
                    this.f6325a.w5();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y5() {
        try {
            CaptureRequest.Builder builder = this.f6392F0;
            CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
            builder.set(key, 1);
            h4(this.f6392F0.build(), this.L1, this.J1, this.f6440y0);
            this.f6392F0.set(key, 0);
            this.f6392F0.set(CaptureRequest.CONTROL_AF_MODE, 4);
            i4(this.f6392F0.build(), this.f6440y0);
            d4(new MeteringRectangle[]{A4()}, false);
        } catch (Exception unused) {
        }
    }

    private void y6() throws InterruptedException {
        final Semaphore semaphore = new Semaphore(0);
        K().runOnUiThread(new Runnable() { // from class: p0.S
            @Override // java.lang.Runnable
            public final void run() {
                this.f6316a.F5(semaphore);
            }
        });
        try {
            semaphore.acquire();
        } catch (InterruptedException e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z5() {
        try {
            this.q1.I(true);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void A6(boolean z2) throws CameraAccessException {
        if (this.f6434s0 == null) {
            this.Q1 = true;
        }
        if ((C0286o.f() && !C0286o.y1.equals("")) || C0286o.f5594S == -1) {
            C0286o.y1 = "";
            C0286o.f5594S = -1;
            w(false);
            return;
        }
        if (C0286o.f5595S0 && this.Q1) {
            this.Q1 = false;
            this.f6440y0.postDelayed(new Runnable() { // from class: p0.P
                @Override // java.lang.Runnable
                public final void run() throws CameraAccessException {
                    this.f6295a.G5();
                }
            }, 1000L);
            return;
        }
        this.Q1 = false;
        if (C0286o.f5657t0) {
            if (C0286o.f5574I != 0) {
                C0286o.f5657t0 = false;
            }
            w(false);
            return;
        }
        C0286o.f5585N0 = true;
        r rVar = this.f6418f0;
        if (rVar != null && !z2) {
            rVar.v0();
        }
        C0562A c0562a = this.q1;
        if (c0562a != null) {
            c0562a.q();
            this.q1 = null;
        }
        Handler handler = this.f6440y0;
        if (handler != null) {
            handler.post(new Runnable() { // from class: p0.Q
                @Override // java.lang.Runnable
                public final void run() throws CameraAccessException {
                    this.f6307a.I5();
                }
            });
        }
    }

    public void C6() throws CameraAccessException {
        if (K() != null) {
            if (D4() || this.q1 != null) {
                t4();
            } else {
                A6(false);
            }
        }
    }

    public boolean D4() {
        int i2 = C0286o.f5574I;
        return i2 == 1 || i2 == 2 || q0.T.w1();
    }

    public boolean E4() {
        return this.f6423h1;
    }

    public boolean F4() {
        C0562A c0562a = this.q1;
        if (c0562a != null) {
            return c0562a.v();
        }
        return false;
    }

    public void F6(boolean z2, boolean z3) throws CameraAccessException {
        if (!z3) {
            if (this.q1 != null) {
                try {
                    try {
                        this.f6432q0.abortCaptures();
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    this.q1.I(false);
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            this.s1 = z2;
            A6(false);
            return;
        }
        C0562A c0562a = this.q1;
        if (c0562a == null) {
            this.s1 = z2;
            A6(false);
        } else {
            if (c0562a.f6863k) {
                c0562a.O(true, true, false);
                return;
            }
            try {
                c0562a.I(true);
            } catch (Exception e5) {
                e5.printStackTrace();
            }
        }
    }

    public boolean G4() {
        return this.o1;
    }

    public void H6(T.j jVar) throws CameraAccessException {
        int iK5 = K5(jVar.f6949b);
        if (C0286o.f5594S == iK5) {
            if (!C0286o.f5595S0) {
                w(false);
                return;
            } else {
                if (C0286o.f5605X0 > C0286o.f5607Y0) {
                    C0286o.f5607Y0 = C0286o.f5605X0;
                    this.f6418f0.I0();
                    return;
                }
                return;
            }
        }
        C0286o.f5594S = iK5;
        C0286o.y1 = "";
        float f3 = q0.T.f6907a.f7110y0;
        int i2 = jVar.f6952e;
        float f4 = f3 / i2;
        float f5 = C0286o.f5639k0;
        if (f5 <= 1.0f || f5 * f4 <= 1.0f || i2 <= q0.T.f6907a.f7110y0) {
            C0286o.f5639k0 = 1.0f;
            this.f6408V0 = 1.0f;
        } else {
            float f6 = C0286o.f5639k0 * f4;
            C0286o.f5639k0 = f6;
            this.f6408V0 = f6;
        }
        if (!jVar.f6957j || C0286o.f5642m.e("LENS_MODE") == C0286o.f.LEGACY.d()) {
            w(false);
            return;
        }
        if (!jVar.c()) {
            this.u1 = true;
            C0286o.y1 = jVar.f6949b;
        }
        if (!q0.T.f6907a.f7046V || C0286o.j1) {
            C0286o.j1 = false;
            this.P1 = true;
            C0286o.f5594S = K5(jVar.f6950c);
            w(false);
            return;
        }
        if (this.f6429n0 != null) {
            a6(jVar);
        }
        if (C0286o.f5642m.e("LENS_MODE") == C0286o.f.MANUAL_ZOOM_SAFE_MODE.d()) {
            w(false);
        } else {
            A6(false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void J0(Context context) {
        super.J0(context);
        if (context instanceof r) {
            this.f6418f0 = (r) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement CameraMainActivityInterface");
    }

    public void K6() {
        CaptureRequest.Builder builder = this.f6392F0;
        if (builder == null) {
            return;
        }
        boolean z2 = C0286o.f5589P0;
        C0286o.f5589P0 = !z2;
        if (z2) {
            builder.set(CaptureRequest.CONTROL_AWB_MODE, 1);
        } else {
            ColorSpaceTransform colorSpaceTransform = (ColorSpaceTransform) C0286o.f5591Q0.get(CaptureResult.COLOR_CORRECTION_TRANSFORM);
            if (colorSpaceTransform != null) {
                new RggbChannelVector(1.0f, 1.0f, 1.0f, 1.0f);
                Rational rational = new Rational(0, 1);
                Rational rational2 = new Rational(1, 1);
                new ColorSpaceTransform(new Rational[]{rational2, rational, rational, rational, rational2, rational, rational, rational, rational2});
                new ColorSpaceTransform(new Rational[]{rational, rational, rational, rational, rational, rational, rational2, rational2, rational2});
                new ColorSpaceTransform(new Rational[]{new Rational(88, 128), new Rational(-16, 128), new Rational(-12, 128), new Rational(-50, 128), new Rational(157, 128), new Rational(17, 128), new Rational(-9, 128), new Rational(31, 128), new Rational(56, 128)});
                Rational[] rationalArr = {rational, rational, rational, rational, rational, rational, rational2, rational2, rational2};
                colorSpaceTransform.copyElements(rationalArr, 0);
                Matrix matrix = new Matrix();
                float[] fArr = {rationalArr[0].floatValue(), rationalArr[1].floatValue(), rationalArr[2].floatValue(), rationalArr[3].floatValue(), rationalArr[4].floatValue(), rationalArr[5].floatValue(), rationalArr[6].floatValue(), rationalArr[7].floatValue(), rationalArr[8].floatValue()};
                float[] fArr2 = {rationalArr[0].floatValue(), rationalArr[1].floatValue(), rationalArr[2].floatValue(), 1.0f, 0.0f, rationalArr[3].floatValue(), rationalArr[4].floatValue(), rationalArr[5].floatValue(), 1.0f, 0.0f, rationalArr[6].floatValue(), rationalArr[7].floatValue(), rationalArr[8].floatValue(), 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
                matrix.setValues(fArr);
                ColorMatrix colorMatrix = new ColorMatrix(fArr2);
                colorMatrix.setSaturation(0.0f);
                float[] array = colorMatrix.getArray();
                matrix.getValues(new float[9]);
                for (int i2 = 0; i2 < 9; i2++) {
                    rationalArr[i2] = q0.T.P(r4[i2]);
                }
                rationalArr[0] = q0.T.P(array[0]);
                rationalArr[1] = q0.T.P(array[1]);
                rationalArr[2] = q0.T.P(array[2]);
                rationalArr[3] = q0.T.P(array[5]);
                rationalArr[4] = q0.T.P(array[6]);
                rationalArr[5] = q0.T.P(array[7]);
                rationalArr[6] = q0.T.P(array[10]);
                rationalArr[7] = q0.T.P(array[11]);
                rationalArr[8] = q0.T.P(array[12]);
                ColorSpaceTransform colorSpaceTransform2 = new ColorSpaceTransform(rationalArr);
                this.f6392F0.set(CaptureRequest.CONTROL_AWB_MODE, 0);
                this.f6392F0.set(CaptureRequest.COLOR_CORRECTION_MODE, 0);
                this.f6392F0.set(CaptureRequest.COLOR_CORRECTION_GAINS, (RggbChannelVector) C0286o.f5591Q0.get(CaptureResult.COLOR_CORRECTION_GAINS));
                CaptureRequest.Builder builder2 = this.f6392F0;
                CaptureRequest.Key key = CaptureRequest.COLOR_CORRECTION_TRANSFORM;
                builder2.set(key, (ColorSpaceTransform) C0286o.f5591Q0.get(CaptureResult.COLOR_CORRECTION_TRANSFORM));
                this.f6392F0.set(key, colorSpaceTransform2);
            }
        }
        CaptureRequest captureRequestBuild = this.f6392F0.build();
        this.f6393G0 = captureRequestBuild;
        try {
            h4(captureRequestBuild, this.L1, this.J1, this.f6440y0);
            i4(this.f6393G0, this.f6440y0);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public int L4() {
        return this.f6397K0 + this.f6398L0;
    }

    @Override // androidx.fragment.app.Fragment
    public void M0(Bundle bundle) {
        super.M0(bundle);
        c2(true);
    }

    public Size M4() {
        return this.f6438w0;
    }

    void M5() {
        this.f6440y0.post(new Runnable() { // from class: p0.O
            @Override // java.lang.Runnable
            public final void run() throws CameraAccessException {
                this.f6287a.r5();
            }
        });
    }

    public int N4() {
        return this.m1;
    }

    public void N5() {
        try {
            this.f6392F0.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.TRUE);
            CaptureRequest captureRequestBuild = this.f6392F0.build();
            this.f6393G0 = captureRequestBuild;
            h4(captureRequestBuild, this.L1, this.J1, this.f6440y0);
            i4(this.f6393G0, this.f6440y0);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    public void N6() {
        int i2 = this.D1;
        if (i2 == 1 || i2 == 4) {
            this.f6440y0.postDelayed(new b(), 250L);
        } else {
            M6(true);
        }
        this.f6409W0 = false;
    }

    public void O5(boolean z2) throws CameraAccessException {
        boolean z3;
        T.i iVar;
        this.f6409W0 = z2;
        if (!V4() && (C0286o.f5620d0 || this.f6421g1 || C0286o.f5629g0 || ((!(z3 = this.f6409W0) && !this.f6410X0) || (!z3 && this.f6410X0 && ((iVar = this.f6405S0) == T.i.FOCUSED || iVar == T.i.FOCUS_FAILED_LOCKED))))) {
            this.D1 = 4;
            l4();
        } else if (V4() && this.f6392F0.get(CaptureRequest.CONTROL_AE_REGIONS) != null) {
            P5();
            L6();
        } else if (this.f6409W0) {
            P5();
        } else {
            this.D1 = 1;
        }
    }

    public long P4() {
        C0562A c0562a = this.q1;
        if (c0562a != null) {
            return c0562a.w();
        }
        return 0L;
    }

    @Override // androidx.fragment.app.Fragment
    public View Q0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_camera2, viewGroup, false);
    }

    public boolean Q4() {
        C0562A c0562a = this.q1;
        if (c0562a != null && !c0562a.p()) {
            return false;
        }
        boolean z2 = this.o1 && q0.T.v1();
        long time = new Date().getTime() - this.f6399M0.getTime();
        this.f6399M0 = new Date();
        if (!z2 && ((C0286o.f5574I != 0 && time < 500) || U4())) {
            return false;
        }
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: p0.X
            @Override // java.lang.Runnable
            public final void run() throws CameraAccessException {
                this.f6354a.o5();
            }
        });
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void R0() {
        super.R0();
        Surface surface = this.p1;
        if (surface != null) {
            surface.release();
        }
    }

    public void R5() {
        float f3 = C0286o.f5626f0;
        if (!C0286o.f5620d0) {
            f3 = 1.0f;
        }
        if (this.f6394H0 == null) {
            return;
        }
        try {
            this.f6392F0.set(CaptureRequest.CONTROL_AF_MODE, 0);
            try {
                float fFloatValue = ((Float) this.f6394H0.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE)).floatValue();
                this.f6392F0.set(CaptureRequest.LENS_FOCUS_DISTANCE, Float.valueOf(fFloatValue - (f3 * Math.abs(fFloatValue - 0.0f))));
                CaptureRequest captureRequestBuild = this.f6392F0.build();
                this.f6393G0 = captureRequestBuild;
                i4(captureRequestBuild, this.f6440y0);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public void S4(G.a aVar, int i2) {
        if (i2 == 32 || i2 == 37 || i2 == 38 || i2 == 36) {
            this.f6398L0--;
        } else if (i2 != -1) {
            this.f6397K0--;
        }
        if (aVar != null) {
            final String strH = aVar.h();
            synchronized (this.A1) {
                this.A1.removeIf(new Predicate() { // from class: p0.L
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return C0389b0.p5(strH, (G.a) obj);
                    }
                });
            }
            synchronized (this.B1) {
                this.B1.removeIf(new Predicate() { // from class: p0.M
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return C0389b0.q5(strH, (G.a) obj);
                    }
                });
            }
        }
        v(aVar);
    }

    public void S5() {
        this.f6407U0 = true;
        a5(true);
    }

    public void T5() throws CameraAccessException {
        this.f6407U0 = false;
        B6();
        if (this.Y1) {
            this.Y1 = false;
            AbstractActivityC0157u abstractActivityC0157uK = K();
            if (abstractActivityC0157uK != null && this.Z1 != null) {
                try {
                    abstractActivityC0157uK.getContentResolver().notifyChange(this.Z1, null);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
                this.Y1 = false;
                this.Z1 = null;
            }
        }
        if (this.f6432q0 == null) {
            if (this.f6430o0.isAvailable()) {
                V5(this.f6430o0.getWidth(), this.f6430o0.getHeight());
            } else {
                this.f6430o0.setSurfaceTextureListener(this.H1);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void U0() {
        new Thread(new Runnable() { // from class: p0.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f6642a.s5();
            }
        }).start();
        super.U0();
    }

    public void U5() throws CameraAccessException {
        if (q0.T.g0(C0286o.f5572H).f5520a == T.h.FLASH_TORCH.d()) {
            this.f6392F0.set(CaptureRequest.FLASH_MODE, 0);
            i4(this.f6392F0.build(), this.f6440y0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void V0() {
        super.V0();
        this.f6418f0 = null;
        C0286o.f5591Q0 = null;
    }

    public void W5() {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: p0.y
            @Override // java.lang.Runnable
            public final void run() {
                this.f6825a.v5();
            }
        });
    }

    public void X5() throws CameraAccessException {
        C0562A c0562a = this.q1;
        if (c0562a != null) {
            try {
                c0562a.J();
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        CameraCaptureSession cameraCaptureSession = this.f6432q0;
        if (cameraCaptureSession != null) {
            try {
                cameraCaptureSession.stopRepeating();
                return;
            } catch (Exception e4) {
                e4.printStackTrace();
                return;
            }
        }
        CameraExtensionSession cameraExtensionSession = this.f6433r0;
        if (cameraExtensionSession == null || Build.VERSION.SDK_INT < 31) {
            return;
        }
        try {
            cameraExtensionSession.stopRepeating();
        } catch (Exception e5) {
            e5.printStackTrace();
        }
    }

    public boolean Y5() {
        C0562A c0562a = this.q1;
        if (c0562a != null) {
            return c0562a.H();
        }
        return false;
    }

    public boolean Z4() {
        return this.q1 != null;
    }

    public void a5(boolean z2) {
        r rVar = this.f6418f0;
        if (rVar != null) {
            rVar.g0();
        }
        o4(z2);
        G6();
        n4();
    }

    public void d6(int i2, int i3) {
        int i4;
        int i5 = this.f6426k0;
        if (i5 == 0 || (i4 = this.f6427l0) == 0) {
            g5(i2, i3);
        } else {
            g5(i5, i4);
        }
    }

    @Override // q0.C0562A.d
    public void e(long j2) {
        r rVar = this.f6418f0;
        if (rVar != null) {
            rVar.e(j2);
        }
    }

    public void e6() {
        j6(null);
    }

    @Override // q0.C0562A.d
    public void f() {
        r rVar = this.f6418f0;
        if (rVar != null) {
            rVar.f();
        }
    }

    public void f4() {
        this.f6421g1 = true;
        C0286o.f5593R0 = 0;
    }

    public void f6() throws CameraAccessException {
        if (this.f6394H0 == null) {
            return;
        }
        this.f6392F0.set(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
        h4(this.f6392F0.build(), this.L1, this.J1, this.f6440y0);
        if (!q0.T.f6907a.f7089o || ((Integer) this.f6394H0.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AF)).intValue() <= 0) {
            return;
        }
        this.f6392F0.set(CaptureRequest.CONTROL_AF_MODE, 1);
        i4(this.f6392F0.build(), this.f6440y0);
        this.f6440y0.postDelayed(new Runnable() { // from class: p0.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f6598a.y5();
            }
        }, 125);
    }

    public void g4() {
        this.f6421g1 = false;
    }

    public void g6() {
        try {
            i4(this.f6393G0, this.f6440y0);
            this.f6440y0.postDelayed(new Runnable() { // from class: p0.N
                @Override // java.lang.Runnable
                public final void run() {
                    this.f6279a.z5();
                }
            }, 500L);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    @Override // q0.C0562A.d
    public void h(float f3) {
        r rVar = this.f6418f0;
        if (rVar != null) {
            rVar.h(f3);
        }
    }

    @Override // q0.C0562A.d
    public void j(boolean z2) {
        r rVar = this.f6418f0;
        if (rVar != null) {
            rVar.j(z2);
        }
    }

    public boolean j4() {
        int i2;
        C0569f c0569f = q0.T.f6907a;
        if (c0569f != null && !c0569f.f7093q) {
            return false;
        }
        if ((C0286o.f5595S0 && (i2 = C0286o.f5605X0) >= 3 && i2 <= 16) || this.O1) {
            return false;
        }
        if (D4() && J6()) {
            return false;
        }
        if (C0286o.f5574I != 3) {
            if (C0286o.f5642m.b("DISALLOW_VIEWFINDER_PROCESSING")) {
                return false;
            }
            ArrayList arrayList = C0286o.f5601V0;
            String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            for (int i3 = 0; i3 < strArr.length; i3++) {
                if ((!C0286o.y1.equals("") && strArr[i3].equals(C0286o.y1)) || strArr[i3].equals(q0.T.f6907a.f7056a)) {
                    return false;
                }
            }
            if ((!D4() && (C0286o.f5642m.e("DEVELOPER_CONTROL_VFP") == 3 || ((C0286o.f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE") == 2 && (C0286o.f5642m.e("DEVELOPER_CONTROL_VFP") == 4 || !C0286o.f5642m.b("CAN_POSSIBLY_USE_VFP_WHILE_RAW_ENABLED"))) || (C0286o.f5642m.e("USER_PREFS_IMAGE_FORMAT_MODE") >= 3 && (C0286o.f5642m.e("DEVELOPER_CONTROL_VFP") == 4 || !C0286o.f5642m.b("CAN_POSSIBLY_USE_VFP_WHILE_RAW_JPEG_ENABLED")))))) || C0286o.f5642m.e("DEVELOPER_CONTROL_VFP") == 0) {
                return false;
            }
        }
        return ((D4() && (C0286o.f5642m.e("DEVELOPER_CONTROL_VFP") == 2 || !C0286o.f5642m.b("CAN_POSSIBLY_USE_VFP_IN_VIDEO_MODE"))) || z6() || C0286o.f5657t0 || this.f6415c1) ? false : true;
    }

    public void j6(PointF pointF) {
        if (((Integer) this.f6394H0.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE)).intValue() > 0) {
            try {
                if (pointF == null) {
                    this.f6392F0.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{A4()});
                } else {
                    this.f6392F0.set(CaptureRequest.CONTROL_AE_REGIONS, new MeteringRectangle[]{Z5(pointF)});
                }
                this.f6392F0.set(CaptureRequest.CONTROL_AE_LOCK, Boolean.FALSE);
                this.f6392F0.set(CaptureRequest.CONTROL_AE_MODE, 1);
                CaptureRequest captureRequestBuild = this.f6392F0.build();
                this.f6393G0 = captureRequestBuild;
                h4(captureRequestBuild, this.L1, this.J1, this.f6440y0);
                i4(this.f6393G0, this.f6440y0);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    @Override // q0.C0562A.d
    public Location k() {
        r rVar = this.f6418f0;
        if (rVar != null) {
            return rVar.k();
        }
        return null;
    }

    public boolean k4() {
        C0562A c0562a = this.q1;
        if (c0562a != null) {
            return c0562a.p();
        }
        return false;
    }

    @Override // q0.C0562A.d
    public void l() {
        r rVar = this.f6418f0;
        if (rVar != null) {
            rVar.l();
        }
    }

    @Override // q0.C0562A.d
    public void m() {
        r rVar = this.f6418f0;
        if (rVar != null) {
            rVar.m();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void m1(View view, Bundle bundle) throws CameraAccessException {
        this.f6430o0 = (AutoFitTextureView) view.findViewById(R.id.texture);
        if (K() != null) {
            q0.T.p((CameraManager) K().getSystemService("camera"));
        }
        if (Build.VERSION.SDK_INT >= 31) {
            this.J1 = new n();
        }
        B6();
        if (this.f6430o0.isAvailable()) {
            V5(this.f6430o0.getWidth(), this.f6430o0.getHeight());
        } else {
            this.f6430o0.setSurfaceTextureListener(this.H1);
        }
    }

    public int m4(T.o oVar, int i2) {
        int i3 = h.f6459c[oVar.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4 || i2 <= 0) {
                        return i2;
                    }
                    long jS0 = q0.T.S0(q0.T.g0(C0286o.f5572H).f5522c);
                    if (jS0 >= ((Long) q0.T.f6907a.d().getLower()).longValue() && jS0 <= ((Long) q0.T.f6907a.d().getUpper()).longValue()) {
                        return i2;
                    }
                } else if (i2 < q0.T.f6907a.f7074g0.size()) {
                    return i2;
                }
            } else {
                if (i2 <= 0) {
                    return i2;
                }
                int iA0 = q0.T.A0(q0.T.g0(C0286o.f5572H).f5521b);
                if (iA0 >= ((Integer) q0.T.f6907a.f7060b0.getLower()).intValue() && iA0 <= ((Integer) q0.T.f6907a.f7060b0.getUpper()).intValue()) {
                    return i2;
                }
            }
        } else if (i2 <= 0 || q0.T.f6907a.f7075h) {
            return i2;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    @Override // q0.C0562A.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int n() {
        /*
            r2 = this;
            p0.b0$r r0 = r2.f6418f0
            if (r0 == 0) goto L1a
            int r0 = r0.b()
            if (r0 != 0) goto Ld
            r0 = 270(0x10e, float:3.78E-43)
            goto L1b
        Ld:
            p0.b0$r r0 = r2.f6418f0
            int r0 = r0.b()
            r1 = 8
            if (r0 != r1) goto L1a
            r0 = 90
            goto L1b
        L1a:
            r0 = 0
        L1b:
            q0.f r1 = q0.T.f6907a
            boolean r1 = r1.f7068e
            if (r1 == 0) goto L22
            int r0 = -r0
        L22:
            int r2 = r2.F1
            int r2 = r2 + r0
            int r2 = r2 + 360
            int r2 = r2 % 360
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.C0389b0.n():int");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9  */
    /* renamed from: o6, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A5(android.hardware.camera2.CaptureRequest.Builder r19, final float r20, final boolean r21) {
        /*
            Method dump skipped, instructions count: 1207
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p0.C0389b0.A5(android.hardware.camera2.CaptureRequest$Builder, float, boolean):void");
    }

    public void p4() {
        this.f6428m0 = null;
        this.f6429n0 = null;
    }

    /* renamed from: q4, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void t5() {
        this.R1 = false;
        Timer timer = this.t1;
        if (timer != null) {
            timer.cancel();
            this.t1 = null;
        }
        Timer timer2 = new Timer();
        this.t1 = timer2;
        timer2.scheduleAtFixedRate(new a(), 250L, 250L);
    }

    public void r6(PointF pointF) throws CameraAccessException {
        if (this.f6394H0 == null) {
            return;
        }
        d4(new MeteringRectangle[]{Z5(pointF)}, true);
    }

    @Override // q0.C0562A.d
    public void s() {
        this.l1 = new Date();
        this.m1 = 0;
        this.n1 = new Date();
        int i2 = q0.T.f6914h[C0286o.f5642m.e("USER_PREFS_TIMELAPSE_INTERVAL_INDEX")] * 1000;
        this.n1.setTime(new Date().getTime());
        Timer timer = new Timer();
        this.k1 = timer;
        timer.scheduleAtFixedRate(new e(i2), 100L, 100L);
    }

    public void t4() throws CameraAccessException {
        C0562A c0562a = this.q1;
        if (c0562a != null) {
            c0562a.O(true, false, false);
            w(false);
        }
        r rVar = this.f6418f0;
        if (rVar != null) {
            rVar.h(0.0f);
        }
    }

    public void u4() {
        this.u1 = true;
    }

    @Override // q0.C0562A.d
    public void v(final G.a aVar) {
        final AbstractActivityC0157u abstractActivityC0157uK = K();
        if (aVar != null) {
            this.W1 = false;
            this.X1 = false;
            final String strF = AbstractC0578o.f(aVar.j(), false, abstractActivityC0157uK);
            if (strF != null) {
                C0286o.f5587O0 = true;
                if (C0286o.f5588P) {
                    C0280i.D();
                }
                Runnable runnable = new Runnable() { // from class: p0.U
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6331a.d5(aVar, strF, abstractActivityC0157uK);
                    }
                };
                Handler handler = this.f6440y0;
                if (handler == null) {
                    runnable.run();
                } else {
                    handler.post(runnable);
                }
            }
            int i2 = Build.VERSION.SDK_INT < 30 ? 400 : 200;
            Handler handler2 = this.f6440y0;
            if (handler2 != null) {
                handler2.postDelayed(new Runnable() { // from class: p0.V
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f6341a.e5();
                    }
                }, i2);
            }
        } else if (this.f6440y0 != null) {
            T.m.A2("", q0(R.string.camera_error) + "\n0xA001\nFile is null.", false).x2(P(), "dialog");
        }
        this.f6418f0.M();
    }

    public void v4() {
        InterfaceC0595f interfaceC0595f = this.f6417e1;
        if (interfaceC0595f != null) {
            ((RunnableC0593d) interfaceC0595f).l();
        }
    }

    @Override // q0.C0562A.d
    public void w(boolean z2) throws CameraAccessException {
        this.Q1 = false;
        n4();
        if (z2 || C0286o.f5657t0) {
            C0286o.y1 = "";
        }
        if (C0286o.f5657t0) {
            C0286o.f5594S = -1;
        }
        if (this.o1) {
            E6(false, false);
        } else {
            C0562A c0562a = this.q1;
            if (c0562a != null && c0562a.v()) {
                this.q1.O(true, false, false);
            }
        }
        if (z2) {
            C0286o.f5639k0 = 1.0f;
            this.f6408V0 = 1.0f;
            C0286o.f5594S = -1;
            if (C0286o.f5576J == 0) {
                C0286o.f5576J = 1;
            } else {
                C0286o.f5576J = 0;
            }
        }
        String strL5 = L5(C0286o.f5594S);
        if (strL5 != null && C0286o.f5642m.e("LENS_MODE") != C0286o.f.LEGACY.d()) {
            T.j jVarC0 = q0.T.C0(strL5, q0.T.f6907a.f7007B0);
            if (jVarC0.f6950c.equals(q0.T.f6907a.b().f6950c) && !C0286o.f() && C0286o.y1.equals("") && jVarC0.f6957j && !C0286o.f5595S0) {
                a6(null);
            }
        }
        C0286o.f5585N0 = true;
        this.O1 = false;
        r rVar = this.f6418f0;
        if (rVar != null) {
            rVar.g0();
        }
        C0562A c0562a2 = this.q1;
        if (c0562a2 != null) {
            c0562a2.q();
            this.q1 = null;
        }
        Handler handler = this.f6440y0;
        if (handler != null) {
            handler.post(new Runnable() { // from class: p0.z
                @Override // java.lang.Runnable
                public final void run() throws CameraAccessException {
                    this.f6831a.x5();
                }
            });
        }
    }

    public Integer w4() {
        if (C0286o.f5591Q0 != null) {
            Integer num = (Integer) this.f6394H0.get(CameraCharacteristics.LENS_INFO_FOCUS_DISTANCE_CALIBRATION);
            if (C0286o.f5620d0 || (num != null && ((num.intValue() == 2 || num.intValue() == 1) && C0286o.f5591Q0.get(CaptureResult.LENS_FOCUS_DISTANCE) != null && this.f6394H0.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE) != null))) {
                CameraCharacteristics cameraCharacteristics = this.f6394H0;
                CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE;
                if (cameraCharacteristics.get(key) == null) {
                    return null;
                }
                TotalCaptureResult totalCaptureResult = C0286o.f5591Q0;
                CaptureResult.Key key2 = CaptureResult.LENS_FOCUS_DISTANCE;
                if (totalCaptureResult.get(key2) == null) {
                    return null;
                }
                float fFloatValue = ((Float) this.f6394H0.get(key)).floatValue();
                float fAbs = Math.abs(fFloatValue - 0.0f);
                return Integer.valueOf(fAbs != 0.0f ? (int) ((1.0f - (Math.min(fFloatValue, ((Float) C0286o.f5591Q0.get(key2)).floatValue()) / fAbs)) * 100.0f) : 0);
            }
        }
        return null;
    }

    public int x4(int i2, int i3) {
        TotalCaptureResult totalCaptureResult;
        int iA0 = q0.T.A0(q0.T.g0(C0286o.f5572H).f5521b);
        if (iA0 != 0) {
            return iA0;
        }
        if (q0.T.f6907a.f7079j && (totalCaptureResult = C0286o.f5591Q0) != null) {
            CaptureResult.Key key = CaptureResult.SENSOR_SENSITIVITY;
            if (totalCaptureResult.get(key) != null) {
                if (i2 <= 1 || q0.T.k0().f5521b != 0 || i3 <= 0) {
                    return ((Integer) C0286o.f5591Q0.get(key)).intValue();
                }
                double dS0 = q0.T.S0(i3) / ((Long) C0286o.f5591Q0.get(CaptureResult.SENSOR_EXPOSURE_TIME)).longValue();
                CameraCharacteristics cameraCharacteristics = this.f6394H0;
                CameraCharacteristics.Key key2 = CameraCharacteristics.SENSOR_INFO_SENSITIVITY_RANGE;
                return (int) Math.min(Math.max(((Integer) ((Range) cameraCharacteristics.get(key2)).getLower()).intValue(), ((Integer) C0286o.f5591Q0.get(key)).intValue() / dS0), ((Integer) ((Range) this.f6394H0.get(key2)).getUpper()).intValue());
            }
        }
        return 0;
    }

    public void x6(float f3, CaptureRequest.Builder builder) {
        if (this.f6394H0 == null) {
            return;
        }
        this.f6408V0 = f3;
        try {
            if (Build.VERSION.SDK_INT >= 30) {
                if (builder != null) {
                    if (f3 == 0.0f) {
                        builder.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(C0286o.f5639k0));
                        return;
                    } else {
                        builder.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(f3));
                        return;
                    }
                }
                if (f3 == 0.0f) {
                    this.f6392F0.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(C0286o.f5639k0));
                } else {
                    this.f6392F0.set(CaptureRequest.CONTROL_ZOOM_RATIO, Float.valueOf(f3));
                }
                CaptureRequest captureRequestBuild = this.f6392F0.build();
                this.f6393G0 = captureRequestBuild;
                i4(captureRequestBuild, this.f6440y0);
                return;
            }
            Rect rectJ1 = q0.T.J1(this.f6422h0, f3);
            if (f3 == 0.0f) {
                rectJ1 = (Rect) this.f6393G0.get(CaptureRequest.SCALER_CROP_REGION);
            }
            if (builder != null) {
                builder.set(CaptureRequest.SCALER_CROP_REGION, rectJ1);
                return;
            }
            this.f6392F0.set(CaptureRequest.SCALER_CROP_REGION, rectJ1);
            try {
                CaptureRequest captureRequestBuild2 = this.f6392F0.build();
                this.f6393G0 = captureRequestBuild2;
                i4(captureRequestBuild2, this.f6440y0);
            } catch (CameraAccessException e3) {
                e3.printStackTrace();
            }
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    public long y4(int i2, int i3) {
        TotalCaptureResult totalCaptureResult;
        long jS0 = q0.T.S0(q0.T.g0(C0286o.f5572H).f5522c);
        if (jS0 != 0) {
            return jS0;
        }
        if (q0.T.f6907a.f7083l && (totalCaptureResult = C0286o.f5591Q0) != null) {
            CaptureResult.Key key = CaptureResult.SENSOR_EXPOSURE_TIME;
            if (totalCaptureResult.get(key) != null) {
                return (i2 < 1 || i3 <= 0) ? ((Long) C0286o.f5591Q0.get(key)).longValue() : (long) Math.min(((Long) q0.T.f6907a.d().getUpper()).longValue(), ((Long) C0286o.f5591Q0.get(key)).longValue() / (q0.T.A0(i3) / ((Integer) C0286o.f5591Q0.get(CaptureResult.SENSOR_SENSITIVITY)).intValue()));
            }
        }
        return 0L;
    }

    public double z4() {
        int i2 = C0286o.f5572H;
        return y4(i2, q0.T.g0(i2).f5521b) / 1.0E9d;
    }

    public boolean z6() {
        return D4() && C0286o.f5574I != 4 && q0.T.j1(this.f6394H0) && !q0.T.x1();
    }
}
