package androidx.appcompat.view;

import B.V;
import B.W;
import B.X;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    private Interpolator f1635c;

    /* renamed from: d, reason: collision with root package name */
    W f1636d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1637e;

    /* renamed from: b, reason: collision with root package name */
    private long f1634b = -1;

    /* renamed from: f, reason: collision with root package name */
    private final X f1638f = new a();

    /* renamed from: a, reason: collision with root package name */
    final ArrayList f1633a = new ArrayList();

    class a extends X {

        /* renamed from: a, reason: collision with root package name */
        private boolean f1639a = false;

        /* renamed from: b, reason: collision with root package name */
        private int f1640b = 0;

        a() {
        }

        @Override // B.W
        public void a(View view) {
            int i2 = this.f1640b + 1;
            this.f1640b = i2;
            if (i2 == h.this.f1633a.size()) {
                W w2 = h.this.f1636d;
                if (w2 != null) {
                    w2.a(null);
                }
                d();
            }
        }

        @Override // B.X, B.W
        public void b(View view) {
            if (this.f1639a) {
                return;
            }
            this.f1639a = true;
            W w2 = h.this.f1636d;
            if (w2 != null) {
                w2.b(null);
            }
        }

        void d() {
            this.f1640b = 0;
            this.f1639a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f1637e) {
            Iterator it = this.f1633a.iterator();
            while (it.hasNext()) {
                ((V) it.next()).c();
            }
            this.f1637e = false;
        }
    }

    void b() {
        this.f1637e = false;
    }

    public h c(V v2) {
        if (!this.f1637e) {
            this.f1633a.add(v2);
        }
        return this;
    }

    public h d(V v2, V v3) {
        this.f1633a.add(v2);
        v3.j(v2.d());
        this.f1633a.add(v3);
        return this;
    }

    public h e(long j2) {
        if (!this.f1637e) {
            this.f1634b = j2;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f1637e) {
            this.f1635c = interpolator;
        }
        return this;
    }

    public h g(W w2) {
        if (!this.f1637e) {
            this.f1636d = w2;
        }
        return this;
    }

    public void h() {
        if (this.f1637e) {
            return;
        }
        Iterator it = this.f1633a.iterator();
        while (it.hasNext()) {
            V v2 = (V) it.next();
            long j2 = this.f1634b;
            if (j2 >= 0) {
                v2.f(j2);
            }
            Interpolator interpolator = this.f1635c;
            if (interpolator != null) {
                v2.g(interpolator);
            }
            if (this.f1636d != null) {
                v2.h(this.f1638f);
            }
            v2.l();
        }
        this.f1637e = true;
    }
}
