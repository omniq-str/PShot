package androidx.lifecycle;

import androidx.lifecycle.f;
import i.C0246c;
import j.C0251b;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class LiveData {

    /* renamed from: k, reason: collision with root package name */
    static final Object f3211k = new Object();

    /* renamed from: a, reason: collision with root package name */
    final Object f3212a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private C0251b f3213b = new C0251b();

    /* renamed from: c, reason: collision with root package name */
    int f3214c = 0;

    /* renamed from: d, reason: collision with root package name */
    private boolean f3215d;

    /* renamed from: e, reason: collision with root package name */
    private volatile Object f3216e;

    /* renamed from: f, reason: collision with root package name */
    volatile Object f3217f;

    /* renamed from: g, reason: collision with root package name */
    private int f3218g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3219h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3220i;

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f3221j;

    class LifecycleBoundObserver extends androidx.lifecycle.LiveData.c implements i {

        /* renamed from: e, reason: collision with root package name */
        final k f3222e;

        /* renamed from: f, reason: collision with root package name */
        final /* synthetic */ LiveData f3223f;

        @Override // androidx.lifecycle.i
        public void d(k kVar, f.a aVar) {
            f.b bVarB = this.f3222e.S0().b();
            if (bVarB == f.b.DESTROYED) {
                this.f3223f.h(this.f3226a);
                return;
            }
            f.b bVar = null;
            while (bVar != bVarB) {
                h(j());
                bVar = bVarB;
                bVarB = this.f3222e.S0().b();
            }
        }

        void i() {
            this.f3222e.S0().c(this);
        }

        boolean j() {
            return this.f3222e.S0().b().d(f.b.STARTED);
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.f3212a) {
                obj = LiveData.this.f3217f;
                LiveData.this.f3217f = LiveData.f3211k;
            }
            LiveData.this.i(obj);
        }
    }

    private class b extends c {
        b(p pVar) {
            super(pVar);
        }

        @Override // androidx.lifecycle.LiveData.c
        boolean j() {
            return true;
        }
    }

    private abstract class c {

        /* renamed from: a, reason: collision with root package name */
        final p f3226a;

        /* renamed from: b, reason: collision with root package name */
        boolean f3227b;

        /* renamed from: c, reason: collision with root package name */
        int f3228c = -1;

        c(p pVar) {
            this.f3226a = pVar;
        }

        void h(boolean z2) {
            if (z2 == this.f3227b) {
                return;
            }
            this.f3227b = z2;
            LiveData.this.b(z2 ? 1 : -1);
            if (this.f3227b) {
                LiveData.this.d(this);
            }
        }

        void i() {
        }

        abstract boolean j();
    }

    public LiveData() {
        Object obj = f3211k;
        this.f3217f = obj;
        this.f3221j = new a();
        this.f3216e = obj;
        this.f3218g = -1;
    }

    static void a(String str) {
        if (C0246c.f().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void c(c cVar) {
        if (cVar.f3227b) {
            if (!cVar.j()) {
                cVar.h(false);
                return;
            }
            int i2 = cVar.f3228c;
            int i3 = this.f3218g;
            if (i2 >= i3) {
                return;
            }
            cVar.f3228c = i3;
            cVar.f3226a.a(this.f3216e);
        }
    }

    void b(int i2) {
        int i3 = this.f3214c;
        this.f3214c = i2 + i3;
        if (this.f3215d) {
            return;
        }
        this.f3215d = true;
        while (true) {
            try {
                int i4 = this.f3214c;
                if (i3 == i4) {
                    this.f3215d = false;
                    return;
                }
                boolean z2 = i3 == 0 && i4 > 0;
                boolean z3 = i3 > 0 && i4 == 0;
                if (z2) {
                    f();
                } else if (z3) {
                    g();
                }
                i3 = i4;
            } catch (Throwable th) {
                this.f3215d = false;
                throw th;
            }
        }
    }

    void d(c cVar) {
        if (this.f3219h) {
            this.f3220i = true;
            return;
        }
        this.f3219h = true;
        do {
            this.f3220i = false;
            if (cVar != null) {
                c(cVar);
                cVar = null;
            } else {
                C0251b.d dVarD = this.f3213b.d();
                while (dVarD.hasNext()) {
                    c((c) ((Map.Entry) dVarD.next()).getValue());
                    if (this.f3220i) {
                        break;
                    }
                }
            }
        } while (this.f3220i);
        this.f3219h = false;
    }

    public void e(p pVar) {
        a("observeForever");
        b bVar = new b(pVar);
        c cVar = (c) this.f3213b.g(pVar, bVar);
        if (cVar instanceof LifecycleBoundObserver) {
            throw new IllegalArgumentException("Cannot add the same observer with different lifecycles");
        }
        if (cVar != null) {
            return;
        }
        bVar.h(true);
    }

    protected void f() {
    }

    protected void g() {
    }

    public void h(p pVar) {
        a("removeObserver");
        c cVar = (c) this.f3213b.h(pVar);
        if (cVar == null) {
            return;
        }
        cVar.i();
        cVar.h(false);
    }

    protected void i(Object obj) {
        a("setValue");
        this.f3218g++;
        this.f3216e = obj;
        d(null);
    }
}
