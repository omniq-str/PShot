package t0;

import java.io.Serializable;

/* renamed from: t0.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0644e implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final Object f7435a;

    /* renamed from: b, reason: collision with root package name */
    private final Object f7436b;

    public C0644e(Object obj, Object obj2) {
        this.f7435a = obj;
        this.f7436b = obj2;
    }

    public final Object a() {
        return this.f7435a;
    }

    public final Object d() {
        return this.f7436b;
    }

    public final Object e() {
        return this.f7435a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0644e)) {
            return false;
        }
        C0644e c0644e = (C0644e) obj;
        return B0.i.a(this.f7435a, c0644e.f7435a) && B0.i.a(this.f7436b, c0644e.f7436b);
    }

    public final Object f() {
        return this.f7436b;
    }

    public int hashCode() {
        Object obj = this.f7435a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f7436b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return '(' + this.f7435a + ", " + this.f7436b + ')';
    }
}
