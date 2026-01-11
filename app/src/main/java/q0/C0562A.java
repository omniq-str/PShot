package q0;

import android.location.Location;
import android.media.MediaRecorder;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.fragment.app.AbstractActivityC0157u;
import java.io.FileDescriptor;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;
import n0.C0286o;

/* renamed from: q0.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0562A {

    /* renamed from: a, reason: collision with root package name */
    private AbstractActivityC0157u f6853a;

    /* renamed from: b, reason: collision with root package name */
    private final d f6854b;

    /* renamed from: c, reason: collision with root package name */
    private MediaRecorder f6855c;

    /* renamed from: p, reason: collision with root package name */
    private HandlerThread f6868p;

    /* renamed from: q, reason: collision with root package name */
    private Handler f6869q;

    /* renamed from: t, reason: collision with root package name */
    private Surface f6872t;

    /* renamed from: u, reason: collision with root package name */
    private final Size f6873u;

    /* renamed from: d, reason: collision with root package name */
    private final E f6856d = new E();

    /* renamed from: e, reason: collision with root package name */
    private Timer f6857e = new Timer();

    /* renamed from: f, reason: collision with root package name */
    private Timer f6858f = new Timer();

    /* renamed from: g, reason: collision with root package name */
    private final int f6859g = 50;

    /* renamed from: h, reason: collision with root package name */
    private boolean f6860h = false;

    /* renamed from: i, reason: collision with root package name */
    int f6861i = 0;

    /* renamed from: j, reason: collision with root package name */
    private G.a f6862j = null;

    /* renamed from: k, reason: collision with root package name */
    public boolean f6863k = false;

    /* renamed from: l, reason: collision with root package name */
    boolean f6864l = false;

    /* renamed from: m, reason: collision with root package name */
    private Date f6865m = new Date();

    /* renamed from: n, reason: collision with root package name */
    public Date f6866n = new Date();

    /* renamed from: o, reason: collision with root package name */
    private boolean f6867o = false;

    /* renamed from: r, reason: collision with root package name */
    private boolean f6870r = false;

    /* renamed from: s, reason: collision with root package name */
    private C0576m f6871s = null;

    /* renamed from: q0.A$a */
    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C0562A.this.f6857e == null) {
                cancel();
            }
            if (C0562A.this.f6856d != null) {
                C0562A c0562a = C0562A.this;
                c0562a.x(c0562a.f6856d.a());
            }
        }
    }

    /* renamed from: q0.A$b */
    class b extends TimerTask {
        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C0562A.this.f6857e == null) {
                cancel();
            }
            if (C0562A.this.f6855c == null || !C0562A.this.f6860h) {
                return;
            }
            C0562A c0562a = C0562A.this;
            if (c0562a.f6863k) {
                try {
                    c0562a.x(c0562a.f6855c.getMaxAmplitude());
                } catch (Exception unused) {
                }
            }
        }
    }

    /* renamed from: q0.A$c */
    class c extends TimerTask {
        c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (C0562A.this.f6858f == null) {
                cancel();
            }
            if (C0562A.this.f6854b == null || new Date().getTime() - C0562A.this.f6866n.getTime() < 1000) {
                return;
            }
            C0562A.this.f6866n = new Date();
            if (C0562A.this.f6862j != null) {
                C0562A.this.f6854b.e(C0562A.this.f6862j.l());
            }
        }
    }

    /* renamed from: q0.A$d */
    public interface d {
        void e(long j2);

        void f();

        void h(float f2);

        void j(boolean z2);

        Location k();

        void l();

        void m();

        int n();

        void s();

        void v(G.a aVar);

        void w(boolean z2);
    }

    public C0562A(d dVar, Surface surface, Size size, AbstractActivityC0157u abstractActivityC0157u) throws Exception {
        this.f6853a = null;
        this.f6855c = null;
        this.f6854b = dVar;
        this.f6872t = surface;
        this.f6873u = size;
        this.f6853a = abstractActivityC0157u;
        this.f6855c = new MediaRecorder();
        N();
        try {
            L(false);
        } catch (Exception e2) {
            q();
            throw e2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        O(false, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B(MediaRecorder mediaRecorder, int i2, int i3) {
        if (i2 == 801 && this.f6860h) {
            Log.e("MediaRecorder", "max filesize reached");
            O(true, true, true);
            this.f6869q.postDelayed(new Runnable() { // from class: q0.z
                @Override // java.lang.Runnable
                public final void run() {
                    this.f7180a.A();
                }
            }, 250L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C(MediaRecorder mediaRecorder, int i2, int i3) {
        if (i2 == 1 || i2 == 1) {
            this.f6854b.w(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        try {
            this.f6871s.j(r());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() throws IllegalStateException {
        try {
            E e2 = this.f6856d;
            if (e2 != null) {
                e2.c();
            }
            if (R()) {
                this.f6871s.i(false);
            } else {
                this.f6855c.start();
            }
        } catch (IllegalStateException unused) {
            this.f6864l = false;
            this.f6854b.w(false);
            return;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        this.f6863k = true;
        this.f6864l = false;
        if (C0286o.f5574I == 4) {
            this.f6854b.s();
            this.f6854b.m();
            z();
        } else {
            y();
            z();
            this.f6854b.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        this.f6864l = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        this.f6864l = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void L(boolean r20) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q0.C0562A.L(boolean):void");
    }

    private void N() {
        HandlerThread handlerThread = new HandlerThread("CameraBackground");
        this.f6868p = handlerThread;
        handlerThread.start();
        this.f6869q = new Handler(this.f6868p.getLooper());
    }

    private void Q() {
        HandlerThread handlerThread = this.f6868p;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f6868p = null;
            this.f6869q = null;
        }
    }

    private boolean R() {
        return false;
    }

    private void s() {
        G.a aVar = this.f6862j;
        if (aVar != null) {
            try {
                aVar.c();
                this.f6862j = null;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(double d2) {
        if (C0286o.f5642m.b("MUTE_VIDEO")) {
            d dVar = this.f6854b;
            if (dVar != null) {
                dVar.h(0.0f);
                return;
            }
            return;
        }
        if (this.f6855c != null) {
            float fSqrt = ((float) Math.sqrt((((float) d2) / 32768.0f) * 9.0f)) / 3.0f;
            d dVar2 = this.f6854b;
            if (dVar2 != null) {
                dVar2.h(fSqrt);
            }
        }
    }

    private void y() throws IllegalStateException {
        Timer timer = this.f6857e;
        if (timer != null) {
            timer.cancel();
        }
        this.f6856d.c();
        Timer timer2 = new Timer();
        this.f6857e = timer2;
        timer2.scheduleAtFixedRate(new b(), 200L, 50L);
    }

    private void z() {
        this.f6865m = new Date();
        this.f6866n = new Date();
        Timer timer = this.f6858f;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.f6858f = timer2;
        if (C0286o.f5574I != 4) {
            timer2.scheduleAtFixedRate(new c(), 200L, 100L);
        }
    }

    public boolean H() throws IllegalStateException {
        boolean z2 = this.f6867o;
        this.f6867o = !z2;
        try {
            if (z2) {
                if (R()) {
                    this.f6871s.i(false);
                } else {
                    this.f6855c.resume();
                }
            } else if (R()) {
                this.f6871s.i(true);
            } else {
                this.f6855c.pause();
            }
            return this.f6867o;
        } catch (Exception unused) {
            AbstractActivityC0157u abstractActivityC0157u = this.f6853a;
            if (abstractActivityC0157u != null) {
                T.V1("Pause / Resume video failed", abstractActivityC0157u);
            }
            return false;
        }
    }

    public void I(boolean z2) {
        try {
            this.f6855c.reset();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        s();
        this.f6860h = false;
        this.f6863k = false;
        if (z2) {
            L(false);
        }
    }

    public void J() {
        I(false);
        L(true);
    }

    public void K(int i2) {
        if (this.f6853a == null) {
            throw new Exception("Activity is null");
        }
        if (this.f6854b == null) {
            throw new Exception("Interface is null");
        }
        FileDescriptor fileDescriptorR = r();
        this.f6861i = this.f6854b.n();
        this.f6871s = new C0576m(this.f6873u.getWidth(), this.f6873u.getHeight(), T.X0(), T.Y0(), this.f6861i, "video/hevc", i2, fileDescriptorR);
    }

    public boolean M(boolean z2) {
        if (C0286o.f5595S0) {
            return false;
        }
        int iY0 = T.Y0();
        Size sizeZ0 = T.Z0();
        if (iY0 > 30 && iY0 <= 60) {
            int height = sizeZ0.getHeight();
            if (height != 720) {
                if (height != 1080) {
                    if (height != 2160) {
                        if (height == 4320 && (!T.f6907a.f7031N0 || z2)) {
                            return true;
                        }
                    } else if (!T.f6907a.f7027L0 || z2) {
                        return true;
                    }
                } else if (!T.f6907a.f7025K0 || z2) {
                    return true;
                }
            } else if (!T.f6907a.f7023J0 || z2) {
                return true;
            }
        }
        return false;
    }

    public void O(boolean z2, boolean z3, boolean z4) {
        Handler handler;
        this.f6864l = true;
        this.f6860h = !this.f6860h;
        if (z2) {
            this.f6860h = false;
        }
        if (this.f6853a == null || this.f6869q == null) {
            this.f6860h = false;
            this.f6864l = false;
            return;
        }
        if (!this.f6860h) {
            if (this.f6863k && !C0286o.f5595S0) {
                C0286o.f5642m.l("USER_VALUE_NUM_SHOTS_TAKEN", C0286o.f5642m.e("USER_VALUE_NUM_SHOTS_TAKEN") + 1);
            }
            try {
                if (R()) {
                    if (z3) {
                        this.f6869q.post(new Runnable() { // from class: q0.v
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f7176a.D();
                            }
                        });
                    } else {
                        this.f6871s.k();
                    }
                } else if (z3) {
                    this.f6855c.reset();
                } else {
                    this.f6855c.stop();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            if (C0286o.f5574I != 4) {
                Timer timer = this.f6858f;
                if (timer != null) {
                    timer.cancel();
                    this.f6858f = null;
                }
                d dVar = this.f6854b;
                if (dVar != null) {
                    dVar.h(0.0f);
                    this.f6854b.j(z4);
                }
            } else {
                d dVar2 = this.f6854b;
                if (dVar2 != null) {
                    dVar2.l();
                }
            }
            if (!this.f6863k || C0286o.f5595S0 || this.f6870r) {
                s();
            } else {
                this.f6854b.v(this.f6862j);
            }
            this.f6862j = null;
            this.f6863k = false;
            this.f6860h = false;
            this.f6867o = false;
            this.f6870r = false;
            if (z3) {
                try {
                    if (!R()) {
                        L(false);
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        }
        this.f6864l = false;
        if (z2) {
            if (z3) {
                this.f6864l = true;
                this.f6869q.postDelayed(new Runnable() { // from class: q0.y
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f7179a.G();
                    }
                }, 1000L);
                return;
            }
            return;
        }
        if (this.f6860h) {
            this.f6864l = true;
            if (C0286o.f5595S0) {
                this.f6870r = true;
            }
            this.f6869q.post(new Runnable() { // from class: q0.w
                @Override // java.lang.Runnable
                public final void run() throws IllegalStateException {
                    this.f7177a.E();
                }
            });
            return;
        }
        if (!z3 || (handler = this.f6869q) == null) {
            return;
        }
        this.f6864l = true;
        handler.postDelayed(new Runnable() { // from class: q0.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f7178a.F();
            }
        }, 1000L);
    }

    public void P() {
        this.f6871s.l();
    }

    public boolean p() {
        return !this.f6864l;
    }

    public void q() {
        Q();
        try {
            this.f6856d.c();
        } catch (Exception unused) {
        }
        Timer timer = this.f6857e;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = this.f6858f;
        if (timer2 != null) {
            timer2.cancel();
        }
        try {
            I(false);
        } catch (Exception unused2) {
        }
        MediaRecorder mediaRecorder = this.f6855c;
        if (mediaRecorder != null) {
            mediaRecorder.release();
        }
        this.f6855c = null;
    }

    public FileDescriptor r() throws Exception {
        if (this.f6853a == null) {
            throw new Exception("Activity is null");
        }
        if (!this.f6863k) {
            s();
        }
        this.f6862j = AbstractC0578o.h(AbstractC0578o.i("", 0), this.f6853a);
        return this.f6853a.getContentResolver().openFileDescriptor(this.f6862j.j(), "rw").getFileDescriptor();
    }

    public void t() {
        this.f6871s.d();
    }

    public Surface u() {
        return this.f6871s.e();
    }

    public boolean v() {
        return this.f6860h;
    }

    public long w() {
        G.a aVar = this.f6862j;
        if (aVar != null) {
            return aVar.l();
        }
        return 0L;
    }
}
