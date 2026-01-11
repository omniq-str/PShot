package k;

import l.C0259b;
import l.C0260c;
import t0.C0648i;

/* loaded from: classes.dex */
public class h {

    /* renamed from: a, reason: collision with root package name */
    private int f5099a;

    /* renamed from: b, reason: collision with root package name */
    private final C0260c f5100b;

    /* renamed from: c, reason: collision with root package name */
    private final C0259b f5101c;

    /* renamed from: d, reason: collision with root package name */
    private int f5102d;

    /* renamed from: e, reason: collision with root package name */
    private int f5103e;

    /* renamed from: f, reason: collision with root package name */
    private int f5104f;

    /* renamed from: g, reason: collision with root package name */
    private int f5105g;

    /* renamed from: h, reason: collision with root package name */
    private int f5106h;

    /* renamed from: i, reason: collision with root package name */
    private int f5107i;

    public h(int i2) {
        this.f5099a = i2;
        if (i2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f5100b = new C0260c(0, 0.75f);
        this.f5101c = new C0259b();
    }

    private final int e(Object obj, Object obj2) {
        int iF = f(obj, obj2);
        if (iF >= 0) {
            return iF;
        }
        throw new IllegalStateException(("Negative size: " + obj + '=' + obj2).toString());
    }

    protected Object a(Object obj) {
        B0.i.e(obj, "key");
        return null;
    }

    protected void b(boolean z2, Object obj, Object obj2, Object obj3) {
        B0.i.e(obj, "key");
        B0.i.e(obj2, "oldValue");
    }

    public final Object c(Object obj) {
        Object objD;
        B0.i.e(obj, "key");
        synchronized (this.f5101c) {
            Object objA = this.f5100b.a(obj);
            if (objA != null) {
                this.f5106h++;
                return objA;
            }
            this.f5107i++;
            Object objA2 = a(obj);
            if (objA2 == null) {
                return null;
            }
            synchronized (this.f5101c) {
                try {
                    this.f5104f++;
                    objD = this.f5100b.d(obj, objA2);
                    if (objD != null) {
                        this.f5100b.d(obj, objD);
                    } else {
                        this.f5102d += e(obj, objA2);
                        C0648i c0648i = C0648i.f7441a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objD != null) {
                b(false, obj, objA2, objD);
                return objD;
            }
            g(this.f5099a);
            return objA2;
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object objD;
        B0.i.e(obj, "key");
        B0.i.e(obj2, "value");
        synchronized (this.f5101c) {
            try {
                this.f5103e++;
                this.f5102d += e(obj, obj2);
                objD = this.f5100b.d(obj, obj2);
                if (objD != null) {
                    this.f5102d -= e(obj, objD);
                }
                C0648i c0648i = C0648i.f7441a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objD != null) {
            b(false, obj, objD, obj2);
        }
        g(this.f5099a);
        return objD;
    }

    protected int f(Object obj, Object obj2) {
        B0.i.e(obj, "key");
        B0.i.e(obj2, "value");
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0056, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005e, code lost:
    
        throw new java.lang.IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(int r6) {
        /*
            r5 = this;
        L0:
            l.b r0 = r5.f5101c
            monitor-enter(r0)
            int r1 = r5.f5102d     // Catch: java.lang.Throwable -> L14
            if (r1 < 0) goto L57
            l.c r1 = r5.f5100b     // Catch: java.lang.Throwable -> L14
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            int r1 = r5.f5102d     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L57
            goto L16
        L14:
            r5 = move-exception
            goto L5f
        L16:
            int r1 = r5.f5102d     // Catch: java.lang.Throwable -> L14
            if (r1 <= r6) goto L55
            l.c r1 = r5.f5100b     // Catch: java.lang.Throwable -> L14
            boolean r1 = r1.c()     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L23
            goto L55
        L23:
            l.c r1 = r5.f5100b     // Catch: java.lang.Throwable -> L14
            java.util.Set r1 = r1.b()     // Catch: java.lang.Throwable -> L14
            java.lang.Object r1 = u0.k.m(r1)     // Catch: java.lang.Throwable -> L14
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L33
            monitor-exit(r0)
            return
        L33:
            java.lang.Object r2 = r1.getKey()     // Catch: java.lang.Throwable -> L14
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L14
            l.c r3 = r5.f5100b     // Catch: java.lang.Throwable -> L14
            r3.e(r2)     // Catch: java.lang.Throwable -> L14
            int r3 = r5.f5102d     // Catch: java.lang.Throwable -> L14
            int r4 = r5.e(r2, r1)     // Catch: java.lang.Throwable -> L14
            int r3 = r3 - r4
            r5.f5102d = r3     // Catch: java.lang.Throwable -> L14
            int r3 = r5.f5105g     // Catch: java.lang.Throwable -> L14
            r4 = 1
            int r3 = r3 + r4
            r5.f5105g = r3     // Catch: java.lang.Throwable -> L14
            monitor-exit(r0)
            r0 = 0
            r5.b(r4, r2, r1, r0)
            goto L0
        L55:
            monitor-exit(r0)
            return
        L57:
            java.lang.String r5 = "LruCache.sizeOf() is reporting inconsistent results!"
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            r6.<init>(r5)     // Catch: java.lang.Throwable -> L14
            throw r6     // Catch: java.lang.Throwable -> L14
        L5f:
            monitor-exit(r0)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: k.h.g(int):void");
    }

    public String toString() {
        String str;
        synchronized (this.f5101c) {
            try {
                int i2 = this.f5106h;
                int i3 = this.f5107i + i2;
                str = "LruCache[maxSize=" + this.f5099a + ",hits=" + this.f5106h + ",misses=" + this.f5107i + ",hitRate=" + (i3 != 0 ? (i2 * 100) / i3 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
