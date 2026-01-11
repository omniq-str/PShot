package r0;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RSInvalidStateException;
import android.renderscript.RenderScript;
import android.renderscript.Script;
import android.renderscript.ScriptIntrinsicResize;
import android.renderscript.ScriptIntrinsicYuvToRGB;
import android.util.Log;
import android.view.Surface;
import com.riseupgames.proshot2.ViewHistogram;
import java.util.Arrays;
import java.util.Date;
import n0.C0286o;
import n0.C0289s;
import q0.T;

/* renamed from: r0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class RunnableC0593d implements InterfaceC0595f, Allocation.OnBufferAvailableListener, Runnable {

    /* renamed from: A, reason: collision with root package name */
    public boolean f7183A;

    /* renamed from: B, reason: collision with root package name */
    private int f7184B;

    /* renamed from: C, reason: collision with root package name */
    private boolean f7185C;

    /* renamed from: D, reason: collision with root package name */
    private boolean f7186D;

    /* renamed from: E, reason: collision with root package name */
    private boolean f7187E;

    /* renamed from: F, reason: collision with root package name */
    private boolean f7188F;

    /* renamed from: G, reason: collision with root package name */
    private final HandlerThread f7189G;

    /* renamed from: H, reason: collision with root package name */
    private Handler f7190H;

    /* renamed from: I, reason: collision with root package name */
    private InterfaceC0594e f7191I;

    /* renamed from: J, reason: collision with root package name */
    private int f7192J;

    /* renamed from: K, reason: collision with root package name */
    private boolean f7193K;

    /* renamed from: L, reason: collision with root package name */
    public boolean f7194L;

    /* renamed from: M, reason: collision with root package name */
    private int f7195M;

    /* renamed from: N, reason: collision with root package name */
    private byte[] f7196N;

    /* renamed from: O, reason: collision with root package name */
    private ViewHistogram f7197O;

    /* renamed from: P, reason: collision with root package name */
    private final int f7198P;

    /* renamed from: Q, reason: collision with root package name */
    private int[] f7199Q;

    /* renamed from: R, reason: collision with root package name */
    Date f7200R;

    /* renamed from: a, reason: collision with root package name */
    private final RenderScript f7201a;

    /* renamed from: b, reason: collision with root package name */
    private final Allocation f7202b;

    /* renamed from: c, reason: collision with root package name */
    private final Allocation f7203c;

    /* renamed from: d, reason: collision with root package name */
    private Allocation f7204d;

    /* renamed from: e, reason: collision with root package name */
    private Allocation f7205e;

    /* renamed from: f, reason: collision with root package name */
    private Allocation f7206f;

    /* renamed from: g, reason: collision with root package name */
    private Allocation f7207g;

    /* renamed from: h, reason: collision with root package name */
    private final ScriptIntrinsicYuvToRGB f7208h;

    /* renamed from: i, reason: collision with root package name */
    private ScriptIntrinsicResize f7209i;

    /* renamed from: j, reason: collision with root package name */
    private final C0289s f7210j;

    /* renamed from: k, reason: collision with root package name */
    private final Script.LaunchOptions f7211k;

    /* renamed from: l, reason: collision with root package name */
    private final Script.LaunchOptions f7212l;

    /* renamed from: m, reason: collision with root package name */
    private final Script.LaunchOptions f7213m;

    /* renamed from: n, reason: collision with root package name */
    private final Script.LaunchOptions f7214n;

    /* renamed from: o, reason: collision with root package name */
    private final Script.LaunchOptions f7215o;

    /* renamed from: p, reason: collision with root package name */
    private final Script.LaunchOptions f7216p;

    /* renamed from: q, reason: collision with root package name */
    private final Script.LaunchOptions f7217q;

    /* renamed from: r, reason: collision with root package name */
    private final Script.LaunchOptions f7218r;

    /* renamed from: s, reason: collision with root package name */
    private final Script.LaunchOptions f7219s;

    /* renamed from: t, reason: collision with root package name */
    private final Script.LaunchOptions f7220t;

    /* renamed from: u, reason: collision with root package name */
    public long f7221u;

    /* renamed from: v, reason: collision with root package name */
    int f7222v;

    /* renamed from: w, reason: collision with root package name */
    boolean f7223w;

    /* renamed from: x, reason: collision with root package name */
    private int f7224x;

    /* renamed from: y, reason: collision with root package name */
    private int f7225y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f7226z;

    public RunnableC0593d(RenderScript renderScript, int i2, int i3) {
        this(renderScript, new C0590a(), i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        synchronized (this) {
            try {
                j(this.f7202b);
                j(this.f7203c);
                j(this.f7204d);
                j(this.f7205e);
                j(this.f7206f);
                j(this.f7207g);
                ScriptIntrinsicResize scriptIntrinsicResize = this.f7209i;
                if (scriptIntrinsicResize != null) {
                    scriptIntrinsicResize.destroy();
                }
                this.f7208h.destroy();
                this.f7210j.destroy();
                HandlerThread handlerThread = this.f7189G;
                if (handlerThread != null) {
                    handlerThread.quitSafely();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void j(Allocation allocation) {
        if (allocation != null) {
            try {
                allocation.destroy();
            } catch (RSInvalidStateException e2) {
                Log.w("Renderer", "Allocation destroy failed: context gone", e2);
            }
        }
    }

    @Override // r0.InterfaceC0595f
    public synchronized void a(Surface surface) {
        try {
            if (h()) {
                if (!surface.isValid()) {
                    throw new IllegalArgumentException("output was invalid");
                }
                this.f7204d.setSurface(surface);
                this.f7193K = true;
                Log.d("RsCameraPreviewRenderer", "output surface was set");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // r0.InterfaceC0595f
    public synchronized Surface b() {
        return h() ? this.f7202b.getSurface() : null;
    }

    @Override // r0.InterfaceC0595f
    public void c() {
        synchronized (this) {
            try {
                Handler handler = this.f7190H;
                if (handler != null) {
                    handler.removeCallbacks(this);
                    this.f7190H.postAtFrontOfQueue(new Runnable() { // from class: r0.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f7182a.i();
                        }
                    });
                }
                this.f7190H = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // r0.InterfaceC0595f
    public synchronized void d(InterfaceC0594e interfaceC0594e) {
        if (h()) {
            this.f7191I = interfaceC0594e;
        }
    }

    public Bitmap f() {
        if (this.f7205e == null) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.f7224x, this.f7225y, Bitmap.Config.ARGB_8888);
        this.f7205e.copyTo(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    int g() {
        return C0286o.f5642m.e("LOW_POWER_MODE") > 0 ? 200 : 125;
    }

    public synchronized boolean h() {
        if (this.f7190H != null) {
            return true;
        }
        Log.w("RsCameraPreviewRenderer", "renderer was already shut down");
        return false;
    }

    public synchronized void k(ViewHistogram viewHistogram) {
        if (h()) {
            this.f7197O = viewHistogram;
        }
    }

    public void l() {
        synchronized (this) {
            try {
                C0289s c0289s = this.f7210j;
                if (c0289s != null) {
                    c0289s.m(T.v0());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.renderscript.Allocation.OnBufferAvailableListener
    public synchronized void onBufferAvailable(Allocation allocation) {
        if (C0286o.f5585N0) {
            return;
        }
        if (h()) {
            if (!this.f7193K) {
                Log.e("RsCameraPreviewRenderer", "We are getting frames from the camera but we never set the view surface to render to");
            } else {
                this.f7192J++;
                this.f7190H.post(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (C0286o.f5585N0) {
            return;
        }
        synchronized (this) {
            try {
                if (h()) {
                    int i2 = this.f7192J;
                    this.f7192J = 0;
                    this.f7190H.removeCallbacks(this);
                    for (int i3 = 0; i3 < i2; i3++) {
                        this.f7202b.ioReceive();
                    }
                    if (System.currentTimeMillis() - this.f7221u >= this.f7222v || C0286o.f5583M0 || this.f7226z) {
                        this.f7221u = System.currentTimeMillis();
                        if (C0286o.f5642m.e("HISTOGRAM_TYPE") > 0 && this.f7197O != null && C0286o.f5574I != 3 && this.f7196N.length > 0 && new Date().getTime() - this.f7200R.getTime() >= g()) {
                            this.f7200R = new Date();
                            this.f7202b.copyTo(this.f7196N);
                            int length = this.f7196N.length;
                            int i4 = this.f7195M;
                            int i5 = length / ((i4 * i4) * 3);
                            Arrays.fill(this.f7199Q, 0);
                            int i6 = 0;
                            while (true) {
                                byte[] bArr = this.f7196N;
                                if (i6 >= bArr.length) {
                                    break;
                                }
                                int i7 = bArr[i6];
                                if (i7 < 0) {
                                    i7 += 256;
                                }
                                int[] iArr = this.f7199Q;
                                int iMax = Math.max((int) (i7 * 0.125f), 0);
                                iArr[iMax] = iArr[iMax] + 1;
                                i6 += i5 * 3;
                            }
                            this.f7197O.setData(this.f7199Q);
                        }
                        if (!this.f7187E) {
                            this.f7187E = true;
                            this.f7208h.forEach(this.f7203c);
                            this.f7210j.p(this.f7203c);
                            this.f7210j.a(this.f7203c, this.f7204d);
                            this.f7204d.ioSend();
                            return;
                        }
                        int iE = C0286o.f5642m.e("FOCUS_PEAKING");
                        boolean z2 = iE == 1 || (iE == 2 && C0286o.f5620d0) || (iE == 3 && C0286o.f5623e0);
                        boolean z3 = this.f7185C;
                        boolean z4 = (!z3 && this.f7226z) || (z3 && !this.f7226z);
                        boolean z5 = this.f7186D;
                        if ((!z5 && z2) || (z5 && !z2)) {
                            z4 = true;
                        }
                        if (z4) {
                            this.f7223w = false;
                            this.f7186D = z2;
                            this.f7185C = this.f7226z;
                            this.f7184B = 0;
                            this.f7208h.forEach(this.f7203c);
                            this.f7210j.p(this.f7203c);
                            this.f7210j.a(this.f7203c, this.f7204d);
                            Allocation allocation = this.f7205e;
                            if (allocation != null) {
                                allocation.copyFrom(this.f7204d);
                            }
                            this.f7204d.ioSend();
                        }
                        if (this.f7226z && !this.f7183A) {
                            this.f7208h.forEach(this.f7203c);
                            this.f7184B++;
                            if (this.f7223w) {
                                this.f7210j.p(this.f7205e);
                                this.f7210j.n(this.f7184B);
                                int iE2 = C0286o.f5642m.e("USER_PREFS_LIGHT_PAINTING_MODE");
                                if (iE2 == 0) {
                                    this.f7210j.g(this.f7203c, this.f7204d);
                                } else if (iE2 == 1) {
                                    this.f7210j.k(this.f7203c, this.f7204d);
                                } else if (iE2 == 2) {
                                    this.f7210j.i(this.f7203c, this.f7204d);
                                } else if (iE2 == 3) {
                                    this.f7210j.e(this.f7203c, this.f7204d);
                                }
                                this.f7205e.copyFrom(this.f7204d);
                            } else {
                                this.f7208h.forEach(this.f7204d);
                                this.f7205e.copyFrom(this.f7204d);
                            }
                            this.f7223w = true;
                            this.f7204d.ioSend();
                            return;
                        }
                        if (!z2) {
                            if (this.f7194L) {
                                return;
                            }
                            this.f7208h.forEach(this.f7204d);
                            this.f7204d.ioSend();
                            return;
                        }
                        this.f7208h.forEach(this.f7203c);
                        if (iE > 0) {
                            Allocation allocation2 = this.f7203c;
                            Allocation allocation3 = this.f7204d;
                            Script.LaunchOptions launchOptions = this.f7211k;
                            Script.LaunchOptions launchOptions2 = this.f7212l;
                            Script.LaunchOptions launchOptions3 = this.f7213m;
                            Script.LaunchOptions launchOptions4 = this.f7214n;
                            Script.LaunchOptions launchOptions5 = this.f7215o;
                            if (this.f7188F) {
                                launchOptions = this.f7216p;
                                launchOptions2 = this.f7217q;
                                launchOptions3 = this.f7218r;
                                launchOptions4 = this.f7219s;
                                launchOptions5 = this.f7220t;
                                Allocation allocation4 = this.f7206f;
                                Allocation allocation5 = this.f7207g;
                                this.f7209i.setInput(allocation2);
                                this.f7209i.forEach_bicubic(allocation4);
                                allocation2 = allocation4;
                                allocation3 = allocation5;
                            }
                            this.f7210j.p(allocation2);
                            this.f7210j.b(allocation2, allocation3, launchOptions2);
                            this.f7210j.b(allocation2, allocation3, launchOptions3);
                            this.f7210j.b(allocation2, allocation3, launchOptions4);
                            this.f7210j.b(allocation2, allocation3, launchOptions5);
                            if (this.f7194L) {
                                this.f7210j.c(allocation2, allocation3, launchOptions);
                            } else {
                                this.f7210j.d(allocation2, allocation3, launchOptions);
                            }
                            if (this.f7188F) {
                                this.f7209i.setInput(allocation3);
                                this.f7209i.forEach_bicubic(this.f7204d);
                            }
                        }
                        this.f7204d.ioSend();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public RunnableC0593d(RenderScript renderScript, InterfaceC0594e interfaceC0594e, int i2, int i3) {
        this(renderScript, interfaceC0594e, i2, i3, null);
    }

    public RunnableC0593d(RenderScript renderScript, InterfaceC0594e interfaceC0594e, int i2, int i3, Handler handler) {
        int i4;
        int i5;
        int i6;
        this.f7205e = null;
        this.f7206f = null;
        this.f7207g = null;
        this.f7209i = null;
        Script.LaunchOptions launchOptions = new Script.LaunchOptions();
        this.f7211k = launchOptions;
        Script.LaunchOptions launchOptions2 = new Script.LaunchOptions();
        this.f7212l = launchOptions2;
        Script.LaunchOptions launchOptions3 = new Script.LaunchOptions();
        this.f7213m = launchOptions3;
        Script.LaunchOptions launchOptions4 = new Script.LaunchOptions();
        this.f7214n = launchOptions4;
        Script.LaunchOptions launchOptions5 = new Script.LaunchOptions();
        this.f7215o = launchOptions5;
        Script.LaunchOptions launchOptions6 = new Script.LaunchOptions();
        this.f7216p = launchOptions6;
        Script.LaunchOptions launchOptions7 = new Script.LaunchOptions();
        this.f7217q = launchOptions7;
        Script.LaunchOptions launchOptions8 = new Script.LaunchOptions();
        this.f7218r = launchOptions8;
        Script.LaunchOptions launchOptions9 = new Script.LaunchOptions();
        this.f7219s = launchOptions9;
        Script.LaunchOptions launchOptions10 = new Script.LaunchOptions();
        this.f7220t = launchOptions10;
        this.f7221u = System.currentTimeMillis();
        this.f7222v = 30;
        this.f7223w = false;
        this.f7226z = false;
        this.f7183A = false;
        this.f7184B = 0;
        this.f7185C = false;
        this.f7186D = false;
        this.f7187E = false;
        this.f7194L = true;
        this.f7195M = 29;
        this.f7198P = 32;
        this.f7199Q = new int[32];
        this.f7200R = new Date();
        this.f7201a = renderScript;
        this.f7191I = interfaceC0594e;
        this.f7224x = i2;
        this.f7225y = i3;
        int i7 = i2 * i3;
        if (i7 > 1100000) {
            this.f7188F = true;
            this.f7209i = ScriptIntrinsicResize.create(renderScript);
            float f2 = (i2 < i3 ? i3 : i2) / (i2 < i3 ? i2 : i3);
            i5 = 800;
            if (i2 < i3) {
                i4 = i7;
                i6 = (int) (800 * f2);
            } else {
                i4 = i7;
                i5 = (int) (800 * f2);
                i6 = 800;
            }
            this.f7206f = Allocation.createTyped(renderScript, g.c(renderScript, Element.RGBA_8888(renderScript), i5, i6));
            this.f7207g = Allocation.createTyped(renderScript, g.c(renderScript, Element.RGBA_8888(renderScript), i5, i6));
        } else {
            i4 = i7;
            i5 = i2;
            i6 = i3;
        }
        if (handler == null) {
            HandlerThread handlerThread = new HandlerThread("RsCameraPreviewRenderer");
            this.f7189G = handlerThread;
            handlerThread.start();
            this.f7190H = new Handler(handlerThread.getLooper());
        } else {
            this.f7189G = null;
            this.f7190H = handler;
        }
        Allocation allocationE = g.e(renderScript, i2, i3, 35);
        this.f7202b = allocationE;
        allocationE.setOnBufferAvailableListener(this);
        this.f7203c = g.a(renderScript, i2, i3);
        this.f7204d = g.b(renderScript, i2, i3);
        if (C0286o.f5574I == 3) {
            this.f7205e = g.a(renderScript, i2, i3);
        }
        ScriptIntrinsicYuvToRGB scriptIntrinsicYuvToRGBCreate = ScriptIntrinsicYuvToRGB.create(renderScript, Element.RGBA_8888(renderScript));
        this.f7208h = scriptIntrinsicYuvToRGBCreate;
        C0289s c0289s = new C0289s(renderScript);
        this.f7210j = c0289s;
        c0289s.q(i2);
        c0289s.o(i3);
        c0289s.m(T.v0());
        int i8 = i2 - 1;
        launchOptions.setX(1, i8);
        int i9 = i3 - 1;
        launchOptions.setY(1, i9);
        launchOptions2.setX(0, 1);
        launchOptions2.setY(0, i3);
        launchOptions4.setX(i8, i2);
        launchOptions4.setY(0, i3);
        launchOptions3.setX(0, i2);
        launchOptions3.setY(0, 1);
        launchOptions5.setX(0, i2);
        launchOptions5.setY(i9, i3);
        int i10 = i5 - 1;
        launchOptions6.setX(1, i10);
        int i11 = i6 - 1;
        launchOptions6.setY(1, i11);
        launchOptions7.setX(0, 1);
        launchOptions7.setY(0, i6);
        launchOptions9.setX(i10, i5);
        launchOptions9.setY(0, i6);
        launchOptions8.setX(0, i5);
        launchOptions8.setY(0, 1);
        launchOptions10.setX(0, i5);
        launchOptions10.setY(i11, i6);
        scriptIntrinsicYuvToRGBCreate.setInput(allocationE);
        if (C0286o.f5574I == 3) {
            this.f7196N = new byte[0];
        } else {
            this.f7196N = new byte[i4];
        }
    }
}
