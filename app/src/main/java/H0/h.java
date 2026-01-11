package h0;

import e0.C0204d;
import e0.o;
import e0.p;
import e0.q;
import e0.r;
import java.io.IOException;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* loaded from: classes.dex */
public final class h extends q {

    /* renamed from: b, reason: collision with root package name */
    private static final r f4935b = f(o.f4788b);

    /* renamed from: a, reason: collision with root package name */
    private final p f4936a;

    class a implements r {
        a() {
        }

        @Override // e0.r
        public q a(C0204d c0204d, C0261a c0261a) {
            if (c0261a.c() == Number.class) {
                return h.this;
            }
            return null;
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4938a;

        static {
            int[] iArr = new int[EnumC0264b.values().length];
            f4938a = iArr;
            try {
                iArr[EnumC0264b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4938a[EnumC0264b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4938a[EnumC0264b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private h(p pVar) {
        this.f4936a = pVar;
    }

    public static r e(p pVar) {
        return pVar == o.f4788b ? f4935b : f(pVar);
    }

    private static r f(p pVar) {
        return new h(pVar).new a();
    }

    @Override // e0.q
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number b(C0263a c0263a) throws IOException {
        EnumC0264b enumC0264bZ = c0263a.z();
        int i2 = b.f4938a[enumC0264bZ.ordinal()];
        if (i2 == 1) {
            c0263a.v();
            return null;
        }
        if (i2 == 2 || i2 == 3) {
            return this.f4936a.a(c0263a);
        }
        throw new e0.l("Expecting number, got: " + enumC0264bZ + "; at path " + c0263a.i());
    }

    @Override // e0.q
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(m0.c cVar, Number number) throws IOException {
        cVar.A(number);
    }
}
