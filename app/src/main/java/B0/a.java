package B0;

import java.io.Serializable;

/* loaded from: classes.dex */
public abstract class a implements F0.a, Serializable {

    /* renamed from: g, reason: collision with root package name */
    public static final Object f104g = C0003a.f111a;

    /* renamed from: a, reason: collision with root package name */
    private transient F0.a f105a;

    /* renamed from: b, reason: collision with root package name */
    protected final Object f106b;

    /* renamed from: c, reason: collision with root package name */
    private final Class f107c;

    /* renamed from: d, reason: collision with root package name */
    private final String f108d;

    /* renamed from: e, reason: collision with root package name */
    private final String f109e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f110f;

    /* renamed from: B0.a$a, reason: collision with other inner class name */
    private static class C0003a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        private static final C0003a f111a = new C0003a();

        private C0003a() {
        }
    }

    protected a(Object obj, Class cls, String str, String str2, boolean z2) {
        this.f106b = obj;
        this.f107c = cls;
        this.f108d = str;
        this.f109e = str2;
        this.f110f = z2;
    }

    public F0.a d() {
        F0.a aVar = this.f105a;
        if (aVar != null) {
            return aVar;
        }
        F0.a aVarE = e();
        this.f105a = aVarE;
        return aVarE;
    }

    protected abstract F0.a e();

    public Object f() {
        return this.f106b;
    }

    public String g() {
        return this.f108d;
    }

    public F0.c h() {
        Class cls = this.f107c;
        if (cls == null) {
            return null;
        }
        return this.f110f ? m.c(cls) : m.b(cls);
    }

    public String i() {
        return this.f109e;
    }
}
