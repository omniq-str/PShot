package e0;

import g0.C0219g;
import java.io.IOException;
import java.math.BigDecimal;
import m0.C0263a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public abstract class o implements p {

    /* renamed from: a, reason: collision with root package name */
    public static final o f4787a;

    /* renamed from: b, reason: collision with root package name */
    public static final o f4788b;

    /* renamed from: c, reason: collision with root package name */
    public static final o f4789c;

    /* renamed from: d, reason: collision with root package name */
    public static final o f4790d;

    /* renamed from: e, reason: collision with root package name */
    private static final /* synthetic */ o[] f4791e;

    enum a extends o {
        a(String str, int i2) {
            super(str, i2, null);
        }

        @Override // e0.p
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Double a(C0263a c0263a) {
            return Double.valueOf(c0263a.q());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f4787a = aVar;
        o oVar = new o("LAZILY_PARSED_NUMBER", 1) { // from class: e0.o.b
            {
                a aVar2 = null;
            }

            @Override // e0.p
            public Number a(C0263a c0263a) {
                return new C0219g(c0263a.x());
            }
        };
        f4788b = oVar;
        o oVar2 = new o("LONG_OR_DOUBLE", 2) { // from class: e0.o.c
            {
                a aVar2 = null;
            }

            @Override // e0.p
            public Number a(C0263a c0263a) throws IOException, NumberFormatException {
                String strX = c0263a.x();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strX));
                    } catch (NumberFormatException e2) {
                        throw new j("Cannot parse " + strX + "; at path " + c0263a.k(), e2);
                    }
                } catch (NumberFormatException unused) {
                    Double dValueOf = Double.valueOf(strX);
                    if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                        if (!c0263a.m()) {
                            throw new m0.d("JSON forbids NaN and infinities: " + dValueOf + "; at path " + c0263a.k());
                        }
                    }
                    return dValueOf;
                }
            }
        };
        f4789c = oVar2;
        o oVar3 = new o("BIG_DECIMAL", 3) { // from class: e0.o.d
            {
                a aVar2 = null;
            }

            @Override // e0.p
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public BigDecimal a(C0263a c0263a) throws IOException {
                String strX = c0263a.x();
                try {
                    return new BigDecimal(strX);
                } catch (NumberFormatException e2) {
                    throw new j("Cannot parse " + strX + "; at path " + c0263a.k(), e2);
                }
            }
        };
        f4790d = oVar3;
        f4791e = new o[]{aVar, oVar, oVar2, oVar3};
    }

    private o(String str, int i2) {
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f4791e.clone();
    }

    /* synthetic */ o(String str, int i2, a aVar) {
        this(str, i2);
    }
}
