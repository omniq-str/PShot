package androidx.lifecycle;

import N.a;

/* loaded from: classes.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    private final A f3295a;

    /* renamed from: b, reason: collision with root package name */
    private final b f3296b;

    /* renamed from: c, reason: collision with root package name */
    private final N.a f3297c;

    public static class a extends c {

        /* renamed from: d, reason: collision with root package name */
        public static final C0039a f3298d = new C0039a(null);

        /* renamed from: e, reason: collision with root package name */
        public static final a.b f3299e = C0039a.C0040a.f3300a;

        /* renamed from: androidx.lifecycle.y$a$a, reason: collision with other inner class name */
        public static final class C0039a {

            /* renamed from: androidx.lifecycle.y$a$a$a, reason: collision with other inner class name */
            private static final class C0040a implements a.b {

                /* renamed from: a, reason: collision with root package name */
                public static final C0040a f3300a = new C0040a();

                private C0040a() {
                }
            }

            public /* synthetic */ C0039a(B0.e eVar) {
                this();
            }

            private C0039a() {
            }
        }
    }

    public interface b {

        /* renamed from: a, reason: collision with root package name */
        public static final a f3301a = a.f3302a;

        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f3302a = new a();

            private a() {
            }
        }

        default x a(Class cls) {
            B0.i.e(cls, "modelClass");
            throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
        }

        default x b(Class cls, N.a aVar) {
            B0.i.e(cls, "modelClass");
            B0.i.e(aVar, "extras");
            return a(cls);
        }
    }

    public static class c implements b {

        /* renamed from: b, reason: collision with root package name */
        public static final a f3303b = new a(null);

        /* renamed from: c, reason: collision with root package name */
        public static final a.b f3304c = a.C0041a.f3305a;

        public static final class a {

            /* renamed from: androidx.lifecycle.y$c$a$a, reason: collision with other inner class name */
            private static final class C0041a implements a.b {

                /* renamed from: a, reason: collision with root package name */
                public static final C0041a f3305a = new C0041a();

                private C0041a() {
                }
            }

            public /* synthetic */ a(B0.e eVar) {
                this();
            }

            private a() {
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(A a2, b bVar) {
        this(a2, bVar, null, 4, null);
        B0.i.e(a2, "store");
        B0.i.e(bVar, "factory");
    }

    public x a(Class cls) {
        B0.i.e(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return b("androidx.lifecycle.ViewModelProvider.DefaultKey:" + canonicalName, cls);
    }

    public x b(String str, Class cls) {
        x xVarA;
        B0.i.e(str, "key");
        B0.i.e(cls, "modelClass");
        x xVarB = this.f3295a.b(str);
        if (cls.isInstance(xVarB)) {
            B0.i.c(xVarB, "null cannot be cast to non-null type T of androidx.lifecycle.ViewModelProvider.get");
            return xVarB;
        }
        N.d dVar = new N.d(this.f3297c);
        dVar.b(c.f3304c, str);
        try {
            xVarA = this.f3296b.b(cls, dVar);
        } catch (AbstractMethodError unused) {
            xVarA = this.f3296b.a(cls);
        }
        this.f3295a.d(str, xVarA);
        return xVarA;
    }

    public y(A a2, b bVar, N.a aVar) {
        B0.i.e(a2, "store");
        B0.i.e(bVar, "factory");
        B0.i.e(aVar, "defaultCreationExtras");
        this.f3295a = a2;
        this.f3296b = bVar;
        this.f3297c = aVar;
    }

    public /* synthetic */ y(A a2, b bVar, N.a aVar, int i2, B0.e eVar) {
        this(a2, bVar, (i2 & 4) != 0 ? a.C0012a.f484b : aVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(B b2, b bVar) {
        this(b2.C0(), bVar, z.a(b2));
        B0.i.e(b2, "owner");
        B0.i.e(bVar, "factory");
    }
}
