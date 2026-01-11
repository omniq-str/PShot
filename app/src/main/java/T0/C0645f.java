package t0;

import java.io.Serializable;

/* renamed from: t0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0645f implements InterfaceC0640a, Serializable {

    /* renamed from: a, reason: collision with root package name */
    private A0.a f7437a;

    /* renamed from: b, reason: collision with root package name */
    private volatile Object f7438b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f7439c;

    public C0645f(A0.a aVar, Object obj) {
        B0.i.e(aVar, "initializer");
        this.f7437a = aVar;
        this.f7438b = C0647h.f7440a;
        this.f7439c = obj == null ? this : obj;
    }

    public boolean a() {
        return this.f7438b != C0647h.f7440a;
    }

    @Override // t0.InterfaceC0640a
    public Object getValue() {
        Object objA;
        Object obj = this.f7438b;
        C0647h c0647h = C0647h.f7440a;
        if (obj != c0647h) {
            return obj;
        }
        synchronized (this.f7439c) {
            objA = this.f7438b;
            if (objA == c0647h) {
                A0.a aVar = this.f7437a;
                B0.i.b(aVar);
                objA = aVar.a();
                this.f7438b = objA;
                this.f7437a = null;
            }
        }
        return objA;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ C0645f(A0.a aVar, Object obj, int i2, B0.e eVar) {
        this(aVar, (i2 & 2) != 0 ? null : obj);
    }
}
