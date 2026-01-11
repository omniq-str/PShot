package B;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;

/* renamed from: B.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0086o {

    /* renamed from: a, reason: collision with root package name */
    private final Context f85a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0087p f86b;

    /* renamed from: c, reason: collision with root package name */
    private final b f87c;

    /* renamed from: d, reason: collision with root package name */
    private final a f88d;

    /* renamed from: e, reason: collision with root package name */
    private VelocityTracker f89e;

    /* renamed from: f, reason: collision with root package name */
    private float f90f;

    /* renamed from: g, reason: collision with root package name */
    private int f91g;

    /* renamed from: h, reason: collision with root package name */
    private int f92h;

    /* renamed from: i, reason: collision with root package name */
    private int f93i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f94j;

    /* renamed from: B.o$a */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i2);
    }

    /* renamed from: B.o$b */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i2);
    }

    public C0086o(Context context, InterfaceC0087p interfaceC0087p) {
        this(context, interfaceC0087p, new b() { // from class: B.m
            @Override // B.C0086o.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i2) {
                C0086o.c(context2, iArr, motionEvent, i2);
            }
        }, new a() { // from class: B.n
            @Override // B.C0086o.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i2) {
                return C0086o.f(velocityTracker, motionEvent, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i2) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = O.f(context, viewConfiguration, motionEvent.getDeviceId(), i2, motionEvent.getSource());
        iArr[1] = O.e(context, viewConfiguration, motionEvent.getDeviceId(), i2, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i2) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f92h == source && this.f93i == deviceId && this.f91g == i2) {
            return false;
        }
        this.f87c.a(this.f85a, this.f94j, motionEvent, i2);
        this.f92h = source;
        this.f93i = deviceId;
        this.f91g = i2;
        return true;
    }

    private float e(MotionEvent motionEvent, int i2) {
        if (this.f89e == null) {
            this.f89e = VelocityTracker.obtain();
        }
        return this.f88d.a(this.f89e, motionEvent, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i2) {
        I.a(velocityTracker, motionEvent);
        I.b(velocityTracker, 1000);
        return I.d(velocityTracker, i2);
    }

    public void g(MotionEvent motionEvent, int i2) {
        boolean zD = d(motionEvent, i2);
        if (this.f94j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f89e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f89e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i2) * this.f86b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f90f) && fSignum != 0.0f)) {
            this.f86b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f94j;
        if (fAbs < iArr[0]) {
            return;
        }
        float fMax = Math.max(-r6, Math.min(fE, iArr[1]));
        this.f90f = this.f86b.a(fMax) ? fMax : 0.0f;
    }

    C0086o(Context context, InterfaceC0087p interfaceC0087p, b bVar, a aVar) {
        this.f91g = -1;
        this.f92h = -1;
        this.f93i = -1;
        this.f94j = new int[]{Integer.MAX_VALUE, 0};
        this.f85a = context;
        this.f86b = interfaceC0087p;
        this.f87c = bVar;
        this.f88d = aVar;
    }
}
