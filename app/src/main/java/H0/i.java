package h0;

import e0.C0204d;
import e0.o;
import e0.p;
import e0.q;
import e0.r;
import g0.C0220h;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* loaded from: classes.dex */
public final class i extends q {

    /* renamed from: c, reason: collision with root package name */
    private static final r f4939c = f(o.f4787a);

    /* renamed from: a, reason: collision with root package name */
    private final C0204d f4940a;

    /* renamed from: b, reason: collision with root package name */
    private final p f4941b;

    class a implements r {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ p f4942a;

        a(p pVar) {
            this.f4942a = pVar;
        }

        @Override // e0.r
        public q a(C0204d c0204d, C0261a c0261a) {
            a aVar = null;
            if (c0261a.c() == Object.class) {
                return new i(c0204d, this.f4942a, aVar);
            }
            return null;
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4943a;

        static {
            int[] iArr = new int[EnumC0264b.values().length];
            f4943a = iArr;
            try {
                iArr[EnumC0264b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4943a[EnumC0264b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4943a[EnumC0264b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4943a[EnumC0264b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4943a[EnumC0264b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4943a[EnumC0264b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* synthetic */ i(C0204d c0204d, p pVar, a aVar) {
        this(c0204d, pVar);
    }

    public static r e(p pVar) {
        return pVar == o.f4787a ? f4939c : f(pVar);
    }

    private static r f(p pVar) {
        return new a(pVar);
    }

    private Object g(C0263a c0263a, EnumC0264b enumC0264b) throws IOException {
        int i2 = b.f4943a[enumC0264b.ordinal()];
        if (i2 == 3) {
            return c0263a.x();
        }
        if (i2 == 4) {
            return this.f4941b.a(c0263a);
        }
        if (i2 == 5) {
            return Boolean.valueOf(c0263a.p());
        }
        if (i2 == 6) {
            c0263a.v();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + enumC0264b);
    }

    private Object h(C0263a c0263a, EnumC0264b enumC0264b) throws IOException {
        int i2 = b.f4943a[enumC0264b.ordinal()];
        if (i2 == 1) {
            c0263a.a();
            return new ArrayList();
        }
        if (i2 != 2) {
            return null;
        }
        c0263a.b();
        return new C0220h();
    }

    @Override // e0.q
    public Object b(C0263a c0263a) throws IOException {
        EnumC0264b enumC0264bZ = c0263a.z();
        Object objH = h(c0263a, enumC0264bZ);
        if (objH == null) {
            return g(c0263a, enumC0264bZ);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c0263a.l()) {
                String strT = objH instanceof Map ? c0263a.t() : null;
                EnumC0264b enumC0264bZ2 = c0263a.z();
                Object objH2 = h(c0263a, enumC0264bZ2);
                boolean z2 = objH2 != null;
                if (objH2 == null) {
                    objH2 = g(c0263a, enumC0264bZ2);
                }
                if (objH instanceof List) {
                    ((List) objH).add(objH2);
                } else {
                    ((Map) objH).put(strT, objH2);
                }
                if (z2) {
                    arrayDeque.addLast(objH);
                    objH = objH2;
                }
            } else {
                if (objH instanceof List) {
                    c0263a.f();
                } else {
                    c0263a.g();
                }
                if (arrayDeque.isEmpty()) {
                    return objH;
                }
                objH = arrayDeque.removeLast();
            }
        }
    }

    @Override // e0.q
    public void d(m0.c cVar, Object obj) throws IOException {
        if (obj == null) {
            cVar.n();
            return;
        }
        q qVarK = this.f4940a.k(obj.getClass());
        if (!(qVarK instanceof i)) {
            qVarK.d(cVar, obj);
        } else {
            cVar.d();
            cVar.g();
        }
    }

    private i(C0204d c0204d, p pVar) {
        this.f4940a = c0204d;
        this.f4941b = pVar;
    }
}
