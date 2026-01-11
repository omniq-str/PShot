package h0;

import e0.AbstractC0206f;
import e0.C0204d;
import e0.C0205e;
import f0.InterfaceC0210c;
import g0.C0219g;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* loaded from: classes.dex */
public abstract class m {

    /* renamed from: A, reason: collision with root package name */
    public static final e0.q f4972A;

    /* renamed from: B, reason: collision with root package name */
    public static final e0.q f4973B;

    /* renamed from: C, reason: collision with root package name */
    public static final e0.r f4974C;

    /* renamed from: D, reason: collision with root package name */
    public static final e0.q f4975D;

    /* renamed from: E, reason: collision with root package name */
    public static final e0.r f4976E;

    /* renamed from: F, reason: collision with root package name */
    public static final e0.q f4977F;

    /* renamed from: G, reason: collision with root package name */
    public static final e0.r f4978G;

    /* renamed from: H, reason: collision with root package name */
    public static final e0.q f4979H;

    /* renamed from: I, reason: collision with root package name */
    public static final e0.r f4980I;

    /* renamed from: J, reason: collision with root package name */
    public static final e0.q f4981J;

    /* renamed from: K, reason: collision with root package name */
    public static final e0.r f4982K;

    /* renamed from: L, reason: collision with root package name */
    public static final e0.q f4983L;

    /* renamed from: M, reason: collision with root package name */
    public static final e0.r f4984M;

    /* renamed from: N, reason: collision with root package name */
    public static final e0.q f4985N;

    /* renamed from: O, reason: collision with root package name */
    public static final e0.r f4986O;

    /* renamed from: P, reason: collision with root package name */
    public static final e0.q f4987P;

    /* renamed from: Q, reason: collision with root package name */
    public static final e0.r f4988Q;

    /* renamed from: R, reason: collision with root package name */
    public static final e0.q f4989R;

    /* renamed from: S, reason: collision with root package name */
    public static final e0.r f4990S;

    /* renamed from: T, reason: collision with root package name */
    public static final e0.q f4991T;

    /* renamed from: U, reason: collision with root package name */
    public static final e0.r f4992U;

    /* renamed from: V, reason: collision with root package name */
    public static final e0.q f4993V;

    /* renamed from: W, reason: collision with root package name */
    public static final e0.r f4994W;

    /* renamed from: X, reason: collision with root package name */
    public static final e0.r f4995X;

    /* renamed from: a, reason: collision with root package name */
    public static final e0.q f4996a;

    /* renamed from: b, reason: collision with root package name */
    public static final e0.r f4997b;

    /* renamed from: c, reason: collision with root package name */
    public static final e0.q f4998c;

    /* renamed from: d, reason: collision with root package name */
    public static final e0.r f4999d;

    /* renamed from: e, reason: collision with root package name */
    public static final e0.q f5000e;

    /* renamed from: f, reason: collision with root package name */
    public static final e0.q f5001f;

    /* renamed from: g, reason: collision with root package name */
    public static final e0.r f5002g;

    /* renamed from: h, reason: collision with root package name */
    public static final e0.q f5003h;

    /* renamed from: i, reason: collision with root package name */
    public static final e0.r f5004i;

    /* renamed from: j, reason: collision with root package name */
    public static final e0.q f5005j;

    /* renamed from: k, reason: collision with root package name */
    public static final e0.r f5006k;

    /* renamed from: l, reason: collision with root package name */
    public static final e0.q f5007l;

    /* renamed from: m, reason: collision with root package name */
    public static final e0.r f5008m;

    /* renamed from: n, reason: collision with root package name */
    public static final e0.q f5009n;

    /* renamed from: o, reason: collision with root package name */
    public static final e0.r f5010o;

    /* renamed from: p, reason: collision with root package name */
    public static final e0.q f5011p;

    /* renamed from: q, reason: collision with root package name */
    public static final e0.r f5012q;

    /* renamed from: r, reason: collision with root package name */
    public static final e0.q f5013r;

    /* renamed from: s, reason: collision with root package name */
    public static final e0.r f5014s;

    /* renamed from: t, reason: collision with root package name */
    public static final e0.q f5015t;

    /* renamed from: u, reason: collision with root package name */
    public static final e0.q f5016u;

    /* renamed from: v, reason: collision with root package name */
    public static final e0.q f5017v;

    /* renamed from: w, reason: collision with root package name */
    public static final e0.q f5018w;

    /* renamed from: x, reason: collision with root package name */
    public static final e0.r f5019x;

    /* renamed from: y, reason: collision with root package name */
    public static final e0.q f5020y;

    /* renamed from: z, reason: collision with root package name */
    public static final e0.q f5021z;

    static /* synthetic */ class A {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5022a;

        static {
            int[] iArr = new int[EnumC0264b.values().length];
            f5022a = iArr;
            try {
                iArr[EnumC0264b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5022a[EnumC0264b.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5022a[EnumC0264b.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5022a[EnumC0264b.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5022a[EnumC0264b.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5022a[EnumC0264b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    class B extends e0.q {
        B() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(C0263a c0263a) throws IOException {
            EnumC0264b enumC0264bZ = c0263a.z();
            if (enumC0264bZ != EnumC0264b.NULL) {
                return enumC0264bZ == EnumC0264b.STRING ? Boolean.valueOf(Boolean.parseBoolean(c0263a.x())) : Boolean.valueOf(c0263a.p());
            }
            c0263a.v();
            return null;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Boolean bool) throws IOException {
            cVar.z(bool);
        }
    }

    class C extends e0.q {
        C() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Boolean b(C0263a c0263a) throws IOException {
            if (c0263a.z() != EnumC0264b.NULL) {
                return Boolean.valueOf(c0263a.x());
            }
            c0263a.v();
            return null;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Boolean bool) throws IOException {
            cVar.B(bool == null ? "null" : bool.toString());
        }
    }

    class D extends e0.q {
        D() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            try {
                int iR = c0263a.r();
                if (iR <= 255 && iR >= -128) {
                    return Byte.valueOf((byte) iR);
                }
                throw new e0.l("Lossy conversion from " + iR + " to byte; at path " + c0263a.k());
            } catch (NumberFormatException e2) {
                throw new e0.l(e2);
            }
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.n();
            } else {
                cVar.y(number.byteValue());
            }
        }
    }

    class E extends e0.q {
        E() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            try {
                int iR = c0263a.r();
                if (iR <= 65535 && iR >= -32768) {
                    return Short.valueOf((short) iR);
                }
                throw new e0.l("Lossy conversion from " + iR + " to short; at path " + c0263a.k());
            } catch (NumberFormatException e2) {
                throw new e0.l(e2);
            }
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.n();
            } else {
                cVar.y(number.shortValue());
            }
        }
    }

    class F extends e0.q {
        F() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            try {
                return Integer.valueOf(c0263a.r());
            } catch (NumberFormatException e2) {
                throw new e0.l(e2);
            }
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.n();
            } else {
                cVar.y(number.intValue());
            }
        }
    }

    class G extends e0.q {
        G() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicInteger b(C0263a c0263a) {
            try {
                return new AtomicInteger(c0263a.r());
            } catch (NumberFormatException e2) {
                throw new e0.l(e2);
            }
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, AtomicInteger atomicInteger) throws IOException {
            cVar.y(atomicInteger.get());
        }
    }

    class H extends e0.q {
        H() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean b(C0263a c0263a) {
            return new AtomicBoolean(c0263a.p());
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, AtomicBoolean atomicBoolean) throws IOException {
            cVar.C(atomicBoolean.get());
        }
    }

    private static final class I extends e0.q {

        /* renamed from: a, reason: collision with root package name */
        private final Map f5023a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        private final Map f5024b = new HashMap();

        /* renamed from: c, reason: collision with root package name */
        private final Map f5025c = new HashMap();

        class a implements PrivilegedAction {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f5026a;

            a(Class cls) {
                this.f5026a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Field[] run() throws SecurityException {
                Field[] declaredFields = this.f5026a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public I(Class cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r4 = (Enum) field.get(null);
                    String strName = r4.name();
                    String string = r4.toString();
                    InterfaceC0210c interfaceC0210c = (InterfaceC0210c) field.getAnnotation(InterfaceC0210c.class);
                    if (interfaceC0210c != null) {
                        strName = interfaceC0210c.value();
                        for (String str : interfaceC0210c.alternate()) {
                            this.f5023a.put(str, r4);
                        }
                    }
                    this.f5023a.put(strName, r4);
                    this.f5024b.put(string, r4);
                    this.f5025c.put(r4, strName);
                }
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Enum b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            String strX = c0263a.x();
            Enum r02 = (Enum) this.f5023a.get(strX);
            return r02 == null ? (Enum) this.f5024b.get(strX) : r02;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Enum r2) throws IOException {
            cVar.B(r2 == null ? null : (String) this.f5025c.get(r2));
        }
    }

    /* renamed from: h0.m$a, reason: case insensitive filesystem */
    class C0235a extends e0.q {
        C0235a() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray b(C0263a c0263a) throws IOException {
            ArrayList arrayList = new ArrayList();
            c0263a.a();
            while (c0263a.l()) {
                try {
                    arrayList.add(Integer.valueOf(c0263a.r()));
                } catch (NumberFormatException e2) {
                    throw new e0.l(e2);
                }
            }
            c0263a.f();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i2 = 0; i2 < size; i2++) {
                atomicIntegerArray.set(i2, ((Integer) arrayList.get(i2)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, AtomicIntegerArray atomicIntegerArray) throws IOException {
            cVar.c();
            int length = atomicIntegerArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                cVar.y(atomicIntegerArray.get(i2));
            }
            cVar.f();
        }
    }

    /* renamed from: h0.m$b, reason: case insensitive filesystem */
    class C0236b extends e0.q {
        C0236b() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            try {
                return Long.valueOf(c0263a.s());
            } catch (NumberFormatException e2) {
                throw new e0.l(e2);
            }
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.n();
            } else {
                cVar.y(number.longValue());
            }
        }
    }

    /* renamed from: h0.m$c, reason: case insensitive filesystem */
    class C0237c extends e0.q {
        C0237c() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(C0263a c0263a) throws IOException {
            if (c0263a.z() != EnumC0264b.NULL) {
                return Float.valueOf((float) c0263a.q());
            }
            c0263a.v();
            return null;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.n();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            cVar.A(number);
        }
    }

    /* renamed from: h0.m$d, reason: case insensitive filesystem */
    class C0238d extends e0.q {
        C0238d() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(C0263a c0263a) throws IOException {
            if (c0263a.z() != EnumC0264b.NULL) {
                return Double.valueOf(c0263a.q());
            }
            c0263a.v();
            return null;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Number number) throws IOException {
            if (number == null) {
                cVar.n();
            } else {
                cVar.x(number.doubleValue());
            }
        }
    }

    /* renamed from: h0.m$e, reason: case insensitive filesystem */
    class C0239e extends e0.q {
        C0239e() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Character b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            String strX = c0263a.x();
            if (strX.length() == 1) {
                return Character.valueOf(strX.charAt(0));
            }
            throw new e0.l("Expecting character, got: " + strX + "; at " + c0263a.k());
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Character ch) throws IOException {
            cVar.B(ch == null ? null : String.valueOf(ch));
        }
    }

    /* renamed from: h0.m$f, reason: case insensitive filesystem */
    class C0240f extends e0.q {
        C0240f() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public String b(C0263a c0263a) throws IOException {
            EnumC0264b enumC0264bZ = c0263a.z();
            if (enumC0264bZ != EnumC0264b.NULL) {
                return enumC0264bZ == EnumC0264b.BOOLEAN ? Boolean.toString(c0263a.p()) : c0263a.x();
            }
            c0263a.v();
            return null;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, String str) throws IOException {
            cVar.B(str);
        }
    }

    /* renamed from: h0.m$g, reason: case insensitive filesystem */
    class C0241g extends e0.q {
        C0241g() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigDecimal b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            String strX = c0263a.x();
            try {
                return new BigDecimal(strX);
            } catch (NumberFormatException e2) {
                throw new e0.l("Failed parsing '" + strX + "' as BigDecimal; at path " + c0263a.k(), e2);
            }
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, BigDecimal bigDecimal) throws IOException {
            cVar.A(bigDecimal);
        }
    }

    /* renamed from: h0.m$h, reason: case insensitive filesystem */
    class C0242h extends e0.q {
        C0242h() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BigInteger b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            String strX = c0263a.x();
            try {
                return new BigInteger(strX);
            } catch (NumberFormatException e2) {
                throw new e0.l("Failed parsing '" + strX + "' as BigInteger; at path " + c0263a.k(), e2);
            }
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, BigInteger bigInteger) throws IOException {
            cVar.A(bigInteger);
        }
    }

    /* renamed from: h0.m$i, reason: case insensitive filesystem */
    class C0243i extends e0.q {
        C0243i() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public C0219g b(C0263a c0263a) throws IOException {
            if (c0263a.z() != EnumC0264b.NULL) {
                return new C0219g(c0263a.x());
            }
            c0263a.v();
            return null;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, C0219g c0219g) throws IOException {
            cVar.A(c0219g);
        }
    }

    class j extends e0.q {
        j() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuilder b(C0263a c0263a) throws IOException {
            if (c0263a.z() != EnumC0264b.NULL) {
                return new StringBuilder(c0263a.x());
            }
            c0263a.v();
            return null;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, StringBuilder sb) throws IOException {
            cVar.B(sb == null ? null : sb.toString());
        }
    }

    class k extends e0.q {
        k() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Class b(C0263a c0263a) {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Class cls) {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    class l extends e0.q {
        l() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public StringBuffer b(C0263a c0263a) throws IOException {
            if (c0263a.z() != EnumC0264b.NULL) {
                return new StringBuffer(c0263a.x());
            }
            c0263a.v();
            return null;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, StringBuffer stringBuffer) throws IOException {
            cVar.B(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* renamed from: h0.m$m, reason: collision with other inner class name */
    class C0053m extends e0.q {
        C0053m() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public URL b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            String strX = c0263a.x();
            if ("null".equals(strX)) {
                return null;
            }
            return new URL(strX);
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, URL url) throws IOException {
            cVar.B(url == null ? null : url.toExternalForm());
        }
    }

    class n extends e0.q {
        n() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public URI b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            try {
                String strX = c0263a.x();
                if ("null".equals(strX)) {
                    return null;
                }
                return new URI(strX);
            } catch (URISyntaxException e2) {
                throw new e0.g(e2);
            }
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, URI uri) throws IOException {
            cVar.B(uri == null ? null : uri.toASCIIString());
        }
    }

    class o extends e0.q {
        o() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public InetAddress b(C0263a c0263a) throws IOException {
            if (c0263a.z() != EnumC0264b.NULL) {
                return InetAddress.getByName(c0263a.x());
            }
            c0263a.v();
            return null;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, InetAddress inetAddress) throws IOException {
            cVar.B(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    class p extends e0.q {
        p() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public UUID b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            String strX = c0263a.x();
            try {
                return UUID.fromString(strX);
            } catch (IllegalArgumentException e2) {
                throw new e0.l("Failed parsing '" + strX + "' as UUID; at path " + c0263a.k(), e2);
            }
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, UUID uuid) throws IOException {
            cVar.B(uuid == null ? null : uuid.toString());
        }
    }

    class q extends e0.q {
        q() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Currency b(C0263a c0263a) throws IOException {
            String strX = c0263a.x();
            try {
                return Currency.getInstance(strX);
            } catch (IllegalArgumentException e2) {
                throw new e0.l("Failed parsing '" + strX + "' as Currency; at path " + c0263a.k(), e2);
            }
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Currency currency) throws IOException {
            cVar.B(currency.getCurrencyCode());
        }
    }

    class r extends e0.q {
        r() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Calendar b(C0263a c0263a) throws IOException, NumberFormatException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            c0263a.b();
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            while (c0263a.z() != EnumC0264b.END_OBJECT) {
                String strT = c0263a.t();
                int iR = c0263a.r();
                if ("year".equals(strT)) {
                    i2 = iR;
                } else if ("month".equals(strT)) {
                    i3 = iR;
                } else if ("dayOfMonth".equals(strT)) {
                    i4 = iR;
                } else if ("hourOfDay".equals(strT)) {
                    i5 = iR;
                } else if ("minute".equals(strT)) {
                    i6 = iR;
                } else if ("second".equals(strT)) {
                    i7 = iR;
                }
            }
            c0263a.g();
            return new GregorianCalendar(i2, i3, i4, i5, i6, i7);
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Calendar calendar) throws IOException {
            if (calendar == null) {
                cVar.n();
                return;
            }
            cVar.d();
            cVar.l("year");
            cVar.y(calendar.get(1));
            cVar.l("month");
            cVar.y(calendar.get(2));
            cVar.l("dayOfMonth");
            cVar.y(calendar.get(5));
            cVar.l("hourOfDay");
            cVar.y(calendar.get(11));
            cVar.l("minute");
            cVar.y(calendar.get(12));
            cVar.l("second");
            cVar.y(calendar.get(13));
            cVar.g();
        }
    }

    class s extends e0.q {
        s() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Locale b(C0263a c0263a) throws IOException {
            if (c0263a.z() == EnumC0264b.NULL) {
                c0263a.v();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(c0263a.x(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, Locale locale) throws IOException {
            cVar.B(locale == null ? null : locale.toString());
        }
    }

    class t extends e0.q {
        t() {
        }

        private AbstractC0206f f(C0263a c0263a, EnumC0264b enumC0264b) throws IOException {
            int i2 = A.f5022a[enumC0264b.ordinal()];
            if (i2 == 1) {
                return new e0.k(new C0219g(c0263a.x()));
            }
            if (i2 == 2) {
                return new e0.k(c0263a.x());
            }
            if (i2 == 3) {
                return new e0.k(Boolean.valueOf(c0263a.p()));
            }
            if (i2 == 6) {
                c0263a.v();
                return e0.h.f4776a;
            }
            throw new IllegalStateException("Unexpected token: " + enumC0264b);
        }

        private AbstractC0206f g(C0263a c0263a, EnumC0264b enumC0264b) throws IOException {
            int i2 = A.f5022a[enumC0264b.ordinal()];
            if (i2 == 4) {
                c0263a.a();
                return new C0205e();
            }
            if (i2 != 5) {
                return null;
            }
            c0263a.b();
            return new e0.i();
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AbstractC0206f b(C0263a c0263a) throws IOException {
            EnumC0264b enumC0264bZ = c0263a.z();
            AbstractC0206f abstractC0206fG = g(c0263a, enumC0264bZ);
            if (abstractC0206fG == null) {
                return f(c0263a, enumC0264bZ);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (c0263a.l()) {
                    String strT = abstractC0206fG instanceof e0.i ? c0263a.t() : null;
                    EnumC0264b enumC0264bZ2 = c0263a.z();
                    AbstractC0206f abstractC0206fG2 = g(c0263a, enumC0264bZ2);
                    boolean z2 = abstractC0206fG2 != null;
                    if (abstractC0206fG2 == null) {
                        abstractC0206fG2 = f(c0263a, enumC0264bZ2);
                    }
                    if (abstractC0206fG instanceof C0205e) {
                        ((C0205e) abstractC0206fG).h(abstractC0206fG2);
                    } else {
                        ((e0.i) abstractC0206fG).h(strT, abstractC0206fG2);
                    }
                    if (z2) {
                        arrayDeque.addLast(abstractC0206fG);
                        abstractC0206fG = abstractC0206fG2;
                    }
                } else {
                    if (abstractC0206fG instanceof C0205e) {
                        c0263a.f();
                    } else {
                        c0263a.g();
                    }
                    if (arrayDeque.isEmpty()) {
                        return abstractC0206fG;
                    }
                    abstractC0206fG = (AbstractC0206f) arrayDeque.removeLast();
                }
            }
        }

        @Override // e0.q
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, AbstractC0206f abstractC0206f) throws IOException {
            if (abstractC0206f == null || abstractC0206f.e()) {
                cVar.n();
                return;
            }
            if (abstractC0206f.g()) {
                e0.k kVarC = abstractC0206f.c();
                if (kVarC.m()) {
                    cVar.A(kVarC.i());
                    return;
                } else if (kVarC.k()) {
                    cVar.C(kVarC.h());
                    return;
                } else {
                    cVar.B(kVarC.j());
                    return;
                }
            }
            if (abstractC0206f.d()) {
                cVar.c();
                Iterator it = abstractC0206f.a().iterator();
                while (it.hasNext()) {
                    d(cVar, (AbstractC0206f) it.next());
                }
                cVar.f();
                return;
            }
            if (!abstractC0206f.f()) {
                throw new IllegalArgumentException("Couldn't write " + abstractC0206f.getClass());
            }
            cVar.d();
            for (Map.Entry entry : abstractC0206f.b().i()) {
                cVar.l((String) entry.getKey());
                d(cVar, (AbstractC0206f) entry.getValue());
            }
            cVar.g();
        }
    }

    class u implements e0.r {
        u() {
        }

        @Override // e0.r
        public e0.q a(C0204d c0204d, C0261a c0261a) {
            Class clsC = c0261a.c();
            if (!Enum.class.isAssignableFrom(clsC) || clsC == Enum.class) {
                return null;
            }
            if (!clsC.isEnum()) {
                clsC = clsC.getSuperclass();
            }
            return new I(clsC);
        }
    }

    class v extends e0.q {
        v() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public BitSet b(C0263a c0263a) throws IOException, NumberFormatException {
            BitSet bitSet = new BitSet();
            c0263a.a();
            EnumC0264b enumC0264bZ = c0263a.z();
            int i2 = 0;
            while (enumC0264bZ != EnumC0264b.END_ARRAY) {
                int i3 = A.f5022a[enumC0264bZ.ordinal()];
                boolean zP = true;
                if (i3 == 1 || i3 == 2) {
                    int iR = c0263a.r();
                    if (iR == 0) {
                        zP = false;
                    } else if (iR != 1) {
                        throw new e0.l("Invalid bitset value " + iR + ", expected 0 or 1; at path " + c0263a.k());
                    }
                } else {
                    if (i3 != 3) {
                        throw new e0.l("Invalid bitset value type: " + enumC0264bZ + "; at path " + c0263a.i());
                    }
                    zP = c0263a.p();
                }
                if (zP) {
                    bitSet.set(i2);
                }
                i2++;
                enumC0264bZ = c0263a.z();
            }
            c0263a.f();
            return bitSet;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, BitSet bitSet) throws IOException {
            cVar.c();
            int length = bitSet.length();
            for (int i2 = 0; i2 < length; i2++) {
                cVar.y(bitSet.get(i2) ? 1L : 0L);
            }
            cVar.f();
        }
    }

    class w implements e0.r {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f5028a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0.q f5029b;

        w(Class cls, e0.q qVar) {
            this.f5028a = cls;
            this.f5029b = qVar;
        }

        @Override // e0.r
        public e0.q a(C0204d c0204d, C0261a c0261a) {
            if (c0261a.c() == this.f5028a) {
                return this.f5029b;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f5028a.getName() + ",adapter=" + this.f5029b + "]";
        }
    }

    class x implements e0.r {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f5030a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f5031b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ e0.q f5032c;

        x(Class cls, Class cls2, e0.q qVar) {
            this.f5030a = cls;
            this.f5031b = cls2;
            this.f5032c = qVar;
        }

        @Override // e0.r
        public e0.q a(C0204d c0204d, C0261a c0261a) {
            Class clsC = c0261a.c();
            if (clsC == this.f5030a || clsC == this.f5031b) {
                return this.f5032c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f5031b.getName() + "+" + this.f5030a.getName() + ",adapter=" + this.f5032c + "]";
        }
    }

    class y implements e0.r {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f5033a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Class f5034b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ e0.q f5035c;

        y(Class cls, Class cls2, e0.q qVar) {
            this.f5033a = cls;
            this.f5034b = cls2;
            this.f5035c = qVar;
        }

        @Override // e0.r
        public e0.q a(C0204d c0204d, C0261a c0261a) {
            Class clsC = c0261a.c();
            if (clsC == this.f5033a || clsC == this.f5034b) {
                return this.f5035c;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f5033a.getName() + "+" + this.f5034b.getName() + ",adapter=" + this.f5035c + "]";
        }
    }

    class z implements e0.r {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Class f5036a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ e0.q f5037b;

        class a extends e0.q {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Class f5038a;

            a(Class cls) {
                this.f5038a = cls;
            }

            @Override // e0.q
            public Object b(C0263a c0263a) {
                Object objB = z.this.f5037b.b(c0263a);
                if (objB == null || this.f5038a.isInstance(objB)) {
                    return objB;
                }
                throw new e0.l("Expected a " + this.f5038a.getName() + " but was " + objB.getClass().getName() + "; at path " + c0263a.k());
            }

            @Override // e0.q
            public void d(m0.c cVar, Object obj) {
                z.this.f5037b.d(cVar, obj);
            }
        }

        z(Class cls, e0.q qVar) {
            this.f5036a = cls;
            this.f5037b = qVar;
        }

        @Override // e0.r
        public e0.q a(C0204d c0204d, C0261a c0261a) {
            Class<?> clsC = c0261a.c();
            if (this.f5036a.isAssignableFrom(clsC)) {
                return new a(clsC);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f5036a.getName() + ",adapter=" + this.f5037b + "]";
        }
    }

    static {
        e0.q qVarA = new k().a();
        f4996a = qVarA;
        f4997b = a(Class.class, qVarA);
        e0.q qVarA2 = new v().a();
        f4998c = qVarA2;
        f4999d = a(BitSet.class, qVarA2);
        B b2 = new B();
        f5000e = b2;
        f5001f = new C();
        f5002g = b(Boolean.TYPE, Boolean.class, b2);
        D d2 = new D();
        f5003h = d2;
        f5004i = b(Byte.TYPE, Byte.class, d2);
        E e2 = new E();
        f5005j = e2;
        f5006k = b(Short.TYPE, Short.class, e2);
        F f2 = new F();
        f5007l = f2;
        f5008m = b(Integer.TYPE, Integer.class, f2);
        e0.q qVarA3 = new G().a();
        f5009n = qVarA3;
        f5010o = a(AtomicInteger.class, qVarA3);
        e0.q qVarA4 = new H().a();
        f5011p = qVarA4;
        f5012q = a(AtomicBoolean.class, qVarA4);
        e0.q qVarA5 = new C0235a().a();
        f5013r = qVarA5;
        f5014s = a(AtomicIntegerArray.class, qVarA5);
        f5015t = new C0236b();
        f5016u = new C0237c();
        f5017v = new C0238d();
        C0239e c0239e = new C0239e();
        f5018w = c0239e;
        f5019x = b(Character.TYPE, Character.class, c0239e);
        C0240f c0240f = new C0240f();
        f5020y = c0240f;
        f5021z = new C0241g();
        f4972A = new C0242h();
        f4973B = new C0243i();
        f4974C = a(String.class, c0240f);
        j jVar = new j();
        f4975D = jVar;
        f4976E = a(StringBuilder.class, jVar);
        l lVar = new l();
        f4977F = lVar;
        f4978G = a(StringBuffer.class, lVar);
        C0053m c0053m = new C0053m();
        f4979H = c0053m;
        f4980I = a(URL.class, c0053m);
        n nVar = new n();
        f4981J = nVar;
        f4982K = a(URI.class, nVar);
        o oVar = new o();
        f4983L = oVar;
        f4984M = d(InetAddress.class, oVar);
        p pVar = new p();
        f4985N = pVar;
        f4986O = a(UUID.class, pVar);
        e0.q qVarA6 = new q().a();
        f4987P = qVarA6;
        f4988Q = a(Currency.class, qVarA6);
        r rVar = new r();
        f4989R = rVar;
        f4990S = c(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        f4991T = sVar;
        f4992U = a(Locale.class, sVar);
        t tVar = new t();
        f4993V = tVar;
        f4994W = d(AbstractC0206f.class, tVar);
        f4995X = new u();
    }

    public static e0.r a(Class cls, e0.q qVar) {
        return new w(cls, qVar);
    }

    public static e0.r b(Class cls, Class cls2, e0.q qVar) {
        return new x(cls, cls2, qVar);
    }

    public static e0.r c(Class cls, Class cls2, e0.q qVar) {
        return new y(cls, cls2, qVar);
    }

    public static e0.r d(Class cls, e0.q qVar) {
        return new z(cls, qVar);
    }
}
