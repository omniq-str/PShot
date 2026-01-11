package androidx.activity;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import t0.C0648i;

/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f1239a;

    /* renamed from: b, reason: collision with root package name */
    private final A0.a f1240b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f1241c;

    /* renamed from: d, reason: collision with root package name */
    private int f1242d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1243e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1244f;

    /* renamed from: g, reason: collision with root package name */
    private final List f1245g;

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f1246h;

    public m(Executor executor, A0.a aVar) {
        B0.i.e(executor, "executor");
        B0.i.e(aVar, "reportFullyDrawn");
        this.f1239a = executor;
        this.f1240b = aVar;
        this.f1241c = new Object();
        this.f1245g = new ArrayList();
        this.f1246h = new Runnable() { // from class: androidx.activity.l
            @Override // java.lang.Runnable
            public final void run() {
                m.d(this.f1238a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(m mVar) {
        B0.i.e(mVar, "this$0");
        synchronized (mVar.f1241c) {
            try {
                mVar.f1243e = false;
                if (mVar.f1242d == 0 && !mVar.f1244f) {
                    mVar.f1240b.a();
                    mVar.b();
                }
                C0648i c0648i = C0648i.f7441a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f1241c) {
            try {
                this.f1244f = true;
                Iterator it = this.f1245g.iterator();
                while (it.hasNext()) {
                    ((A0.a) it.next()).a();
                }
                this.f1245g.clear();
                C0648i c0648i = C0648i.f7441a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z2;
        synchronized (this.f1241c) {
            z2 = this.f1244f;
        }
        return z2;
    }
}
