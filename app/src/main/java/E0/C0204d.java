package e0;

import g0.AbstractC0223k;
import g0.AbstractC0225m;
import g0.C0215c;
import g0.C0216d;
import g0.C0219g;
import h0.C0232a;
import h0.C0233b;
import h0.C0234c;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import l0.C0261a;
import m0.C0263a;
import m0.EnumC0264b;

/* renamed from: e0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0204d {

    /* renamed from: A, reason: collision with root package name */
    static final InterfaceC0203c f4741A = EnumC0202b.f4733a;

    /* renamed from: B, reason: collision with root package name */
    static final p f4742B = o.f4787a;

    /* renamed from: C, reason: collision with root package name */
    static final p f4743C = o.f4788b;

    /* renamed from: z, reason: collision with root package name */
    static final String f4744z = null;

    /* renamed from: a, reason: collision with root package name */
    private final ThreadLocal f4745a;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f4746b;

    /* renamed from: c, reason: collision with root package name */
    private final C0215c f4747c;

    /* renamed from: d, reason: collision with root package name */
    private final h0.e f4748d;

    /* renamed from: e, reason: collision with root package name */
    final List f4749e;

    /* renamed from: f, reason: collision with root package name */
    final C0216d f4750f;

    /* renamed from: g, reason: collision with root package name */
    final InterfaceC0203c f4751g;

    /* renamed from: h, reason: collision with root package name */
    final Map f4752h;

    /* renamed from: i, reason: collision with root package name */
    final boolean f4753i;

    /* renamed from: j, reason: collision with root package name */
    final boolean f4754j;

    /* renamed from: k, reason: collision with root package name */
    final boolean f4755k;

    /* renamed from: l, reason: collision with root package name */
    final boolean f4756l;

    /* renamed from: m, reason: collision with root package name */
    final boolean f4757m;

    /* renamed from: n, reason: collision with root package name */
    final boolean f4758n;

    /* renamed from: o, reason: collision with root package name */
    final boolean f4759o;

    /* renamed from: p, reason: collision with root package name */
    final boolean f4760p;

    /* renamed from: q, reason: collision with root package name */
    final String f4761q;

    /* renamed from: r, reason: collision with root package name */
    final int f4762r;

    /* renamed from: s, reason: collision with root package name */
    final int f4763s;

    /* renamed from: t, reason: collision with root package name */
    final m f4764t;

    /* renamed from: u, reason: collision with root package name */
    final List f4765u;

    /* renamed from: v, reason: collision with root package name */
    final List f4766v;

    /* renamed from: w, reason: collision with root package name */
    final p f4767w;

    /* renamed from: x, reason: collision with root package name */
    final p f4768x;

    /* renamed from: y, reason: collision with root package name */
    final List f4769y;

    /* renamed from: e0.d$a */
    class a extends q {
        a() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Double b(C0263a c0263a) throws IOException {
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
                return;
            }
            double dDoubleValue = number.doubleValue();
            C0204d.d(dDoubleValue);
            cVar.x(dDoubleValue);
        }
    }

    /* renamed from: e0.d$b */
    class b extends q {
        b() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float b(C0263a c0263a) throws IOException {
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
            float fFloatValue = number.floatValue();
            C0204d.d(fFloatValue);
            if (!(number instanceof Float)) {
                number = Float.valueOf(fFloatValue);
            }
            cVar.A(number);
        }
    }

    /* renamed from: e0.d$c */
    class c extends q {
        c() {
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Number b(C0263a c0263a) throws IOException {
            if (c0263a.z() != EnumC0264b.NULL) {
                return Long.valueOf(c0263a.s());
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
                cVar.B(number.toString());
            }
        }
    }

    /* renamed from: e0.d$d, reason: collision with other inner class name */
    class C0047d extends q {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f4772a;

        C0047d(q qVar) {
            this.f4772a = qVar;
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLong b(C0263a c0263a) {
            return new AtomicLong(((Number) this.f4772a.b(c0263a)).longValue());
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, AtomicLong atomicLong) {
            this.f4772a.d(cVar, Long.valueOf(atomicLong.get()));
        }
    }

    /* renamed from: e0.d$e */
    class e extends q {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ q f4773a;

        e(q qVar) {
            this.f4773a = qVar;
        }

        @Override // e0.q
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public AtomicLongArray b(C0263a c0263a) throws IOException {
            ArrayList arrayList = new ArrayList();
            c0263a.a();
            while (c0263a.l()) {
                arrayList.add(Long.valueOf(((Number) this.f4773a.b(c0263a)).longValue()));
            }
            c0263a.f();
            int size = arrayList.size();
            AtomicLongArray atomicLongArray = new AtomicLongArray(size);
            for (int i2 = 0; i2 < size; i2++) {
                atomicLongArray.set(i2, ((Long) arrayList.get(i2)).longValue());
            }
            return atomicLongArray;
        }

        @Override // e0.q
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public void d(m0.c cVar, AtomicLongArray atomicLongArray) throws IOException {
            cVar.c();
            int length = atomicLongArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                this.f4773a.d(cVar, Long.valueOf(atomicLongArray.get(i2)));
            }
            cVar.f();
        }
    }

    /* renamed from: e0.d$f */
    static class f extends h0.k {

        /* renamed from: a, reason: collision with root package name */
        private q f4774a = null;

        f() {
        }

        private q f() {
            q qVar = this.f4774a;
            if (qVar != null) {
                return qVar;
            }
            throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
        }

        @Override // e0.q
        public Object b(C0263a c0263a) {
            return f().b(c0263a);
        }

        @Override // e0.q
        public void d(m0.c cVar, Object obj) {
            f().d(cVar, obj);
        }

        @Override // h0.k
        public q e() {
            return f();
        }

        public void g(q qVar) {
            if (this.f4774a != null) {
                throw new AssertionError("Delegate is already set");
            }
            this.f4774a = qVar;
        }
    }

    public C0204d() {
        this(C0216d.f4822g, f4741A, Collections.emptyMap(), false, false, false, true, false, false, false, true, m.f4779a, f4744z, 2, 2, Collections.emptyList(), Collections.emptyList(), Collections.emptyList(), f4742B, f4743C, Collections.emptyList());
    }

    private static void a(Object obj, C0263a c0263a) {
        if (obj != null) {
            try {
                if (c0263a.z() == EnumC0264b.END_DOCUMENT) {
                } else {
                    throw new l("JSON document was not fully consumed.");
                }
            } catch (m0.d e2) {
                throw new l(e2);
            } catch (IOException e3) {
                throw new g(e3);
            }
        }
    }

    private static q b(q qVar) {
        return new C0047d(qVar).a();
    }

    private static q c(q qVar) {
        return new e(qVar).a();
    }

    static void d(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    private q e(boolean z2) {
        return z2 ? h0.m.f5017v : new a();
    }

    private q f(boolean z2) {
        return z2 ? h0.m.f5016u : new b();
    }

    private static q n(m mVar) {
        return mVar == m.f4779a ? h0.m.f5015t : new c();
    }

    public Object g(Reader reader, C0261a c0261a) {
        C0263a c0263aO = o(reader);
        Object objJ = j(c0263aO, c0261a);
        a(objJ, c0263aO);
        return objJ;
    }

    public Object h(String str, Class cls) {
        return AbstractC0223k.b(cls).cast(i(str, C0261a.a(cls)));
    }

    public Object i(String str, C0261a c0261a) {
        if (str == null) {
            return null;
        }
        return g(new StringReader(str), c0261a);
    }

    public Object j(C0263a c0263a, C0261a c0261a) {
        boolean zM = c0263a.m();
        boolean z2 = true;
        c0263a.E(true);
        try {
            try {
                try {
                    c0263a.z();
                    z2 = false;
                    return l(c0261a).b(c0263a);
                } catch (EOFException e2) {
                    if (!z2) {
                        throw new l(e2);
                    }
                    c0263a.E(zM);
                    return null;
                } catch (IOException e3) {
                    throw new l(e3);
                }
            } catch (AssertionError e4) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e4.getMessage(), e4);
            } catch (IllegalStateException e5) {
                throw new l(e5);
            }
        } finally {
            c0263a.E(zM);
        }
    }

    public q k(Class cls) {
        return l(C0261a.a(cls));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r2.g(r4);
        r0.put(r7, r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public e0.q l(l0.C0261a r7) {
        /*
            r6 = this;
            java.lang.String r0 = "type must not be null"
            java.util.Objects.requireNonNull(r7, r0)
            java.util.concurrent.ConcurrentMap r0 = r6.f4746b
            java.lang.Object r0 = r0.get(r7)
            e0.q r0 = (e0.q) r0
            if (r0 == 0) goto L10
            return r0
        L10:
            java.lang.ThreadLocal r0 = r6.f4745a
            java.lang.Object r0 = r0.get()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 != 0) goto L26
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.ThreadLocal r1 = r6.f4745a
            r1.set(r0)
            r1 = 1
            goto L30
        L26:
            java.lang.Object r1 = r0.get(r7)
            e0.q r1 = (e0.q) r1
            if (r1 == 0) goto L2f
            return r1
        L2f:
            r1 = 0
        L30:
            e0.d$f r2 = new e0.d$f     // Catch: java.lang.Throwable -> L58
            r2.<init>()     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r2)     // Catch: java.lang.Throwable -> L58
            java.util.List r3 = r6.f4749e     // Catch: java.lang.Throwable -> L58
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L58
            r4 = 0
        L3f:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L58
            if (r5 == 0) goto L5a
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L58
            e0.r r4 = (e0.r) r4     // Catch: java.lang.Throwable -> L58
            e0.q r4 = r4.a(r6, r7)     // Catch: java.lang.Throwable -> L58
            if (r4 == 0) goto L3f
            r2.g(r4)     // Catch: java.lang.Throwable -> L58
            r0.put(r7, r4)     // Catch: java.lang.Throwable -> L58
            goto L5a
        L58:
            r7 = move-exception
            goto L82
        L5a:
            if (r1 == 0) goto L61
            java.lang.ThreadLocal r2 = r6.f4745a
            r2.remove()
        L61:
            if (r4 == 0) goto L6b
            if (r1 == 0) goto L6a
            java.util.concurrent.ConcurrentMap r6 = r6.f4746b
            r6.putAll(r0)
        L6a:
            return r4
        L6b:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "GSON (2.10.1) cannot handle "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            r6.<init>(r7)
            throw r6
        L82:
            if (r1 == 0) goto L89
            java.lang.ThreadLocal r6 = r6.f4745a
            r6.remove()
        L89:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C0204d.l(l0.a):e0.q");
    }

    public q m(r rVar, C0261a c0261a) {
        if (!this.f4749e.contains(rVar)) {
            rVar = this.f4748d;
        }
        boolean z2 = false;
        for (r rVar2 : this.f4749e) {
            if (z2) {
                q qVarA = rVar2.a(this, c0261a);
                if (qVarA != null) {
                    return qVarA;
                }
            } else if (rVar2 == rVar) {
                z2 = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize " + c0261a);
    }

    public C0263a o(Reader reader) {
        C0263a c0263a = new C0263a(reader);
        c0263a.E(this.f4758n);
        return c0263a;
    }

    public m0.c p(Writer writer) throws IOException {
        if (this.f4755k) {
            writer.write(")]}'\n");
        }
        m0.c cVar = new m0.c(writer);
        if (this.f4757m) {
            cVar.t("  ");
        }
        cVar.s(this.f4756l);
        cVar.u(this.f4758n);
        cVar.v(this.f4753i);
        return cVar;
    }

    public String q(AbstractC0206f abstractC0206f) {
        StringWriter stringWriter = new StringWriter();
        t(abstractC0206f, stringWriter);
        return stringWriter.toString();
    }

    public String r(Object obj) {
        return obj == null ? q(h.f4776a) : s(obj, obj.getClass());
    }

    public String s(Object obj, Type type) {
        StringWriter stringWriter = new StringWriter();
        v(obj, type, stringWriter);
        return stringWriter.toString();
    }

    public void t(AbstractC0206f abstractC0206f, Appendable appendable) {
        try {
            u(abstractC0206f, p(AbstractC0225m.b(appendable)));
        } catch (IOException e2) {
            throw new g(e2);
        }
    }

    public String toString() {
        return "{serializeNulls:" + this.f4753i + ",factories:" + this.f4749e + ",instanceCreators:" + this.f4747c + "}";
    }

    public void u(AbstractC0206f abstractC0206f, m0.c cVar) {
        boolean zJ = cVar.j();
        cVar.u(true);
        boolean zI = cVar.i();
        cVar.s(this.f4756l);
        boolean zH = cVar.h();
        cVar.v(this.f4753i);
        try {
            try {
                AbstractC0225m.a(abstractC0206f, cVar);
            } catch (IOException e2) {
                throw new g(e2);
            } catch (AssertionError e3) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e3.getMessage(), e3);
            }
        } finally {
            cVar.u(zJ);
            cVar.s(zI);
            cVar.v(zH);
        }
    }

    public void v(Object obj, Type type, Appendable appendable) {
        try {
            w(obj, type, p(AbstractC0225m.b(appendable)));
        } catch (IOException e2) {
            throw new g(e2);
        }
    }

    public void w(Object obj, Type type, m0.c cVar) {
        q qVarL = l(C0261a.b(type));
        boolean zJ = cVar.j();
        cVar.u(true);
        boolean zI = cVar.i();
        cVar.s(this.f4756l);
        boolean zH = cVar.h();
        cVar.v(this.f4753i);
        try {
            try {
                qVarL.d(cVar, obj);
            } catch (IOException e2) {
                throw new g(e2);
            } catch (AssertionError e3) {
                throw new AssertionError("AssertionError (GSON 2.10.1): " + e3.getMessage(), e3);
            }
        } finally {
            cVar.u(zJ);
            cVar.s(zI);
            cVar.v(zH);
        }
    }

    C0204d(C0216d c0216d, InterfaceC0203c interfaceC0203c, Map map, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, m mVar, String str, int i2, int i3, List list, List list2, List list3, p pVar, p pVar2, List list4) {
        this.f4745a = new ThreadLocal();
        this.f4746b = new ConcurrentHashMap();
        this.f4750f = c0216d;
        this.f4751g = interfaceC0203c;
        this.f4752h = map;
        C0215c c0215c = new C0215c(map, z9, list4);
        this.f4747c = c0215c;
        this.f4753i = z2;
        this.f4754j = z3;
        this.f4755k = z4;
        this.f4756l = z5;
        this.f4757m = z6;
        this.f4758n = z7;
        this.f4759o = z8;
        this.f4760p = z9;
        this.f4764t = mVar;
        this.f4761q = str;
        this.f4762r = i2;
        this.f4763s = i3;
        this.f4765u = list;
        this.f4766v = list2;
        this.f4767w = pVar;
        this.f4768x = pVar2;
        this.f4769y = list4;
        ArrayList arrayList = new ArrayList();
        arrayList.add(h0.m.f4994W);
        arrayList.add(h0.i.e(pVar));
        arrayList.add(c0216d);
        arrayList.addAll(list3);
        arrayList.add(h0.m.f4974C);
        arrayList.add(h0.m.f5008m);
        arrayList.add(h0.m.f5002g);
        arrayList.add(h0.m.f5004i);
        arrayList.add(h0.m.f5006k);
        q qVarN = n(mVar);
        arrayList.add(h0.m.b(Long.TYPE, Long.class, qVarN));
        arrayList.add(h0.m.b(Double.TYPE, Double.class, e(z8)));
        arrayList.add(h0.m.b(Float.TYPE, Float.class, f(z8)));
        arrayList.add(h0.h.e(pVar2));
        arrayList.add(h0.m.f5010o);
        arrayList.add(h0.m.f5012q);
        arrayList.add(h0.m.a(AtomicLong.class, b(qVarN)));
        arrayList.add(h0.m.a(AtomicLongArray.class, c(qVarN)));
        arrayList.add(h0.m.f5014s);
        arrayList.add(h0.m.f5019x);
        arrayList.add(h0.m.f4976E);
        arrayList.add(h0.m.f4978G);
        arrayList.add(h0.m.a(BigDecimal.class, h0.m.f5021z));
        arrayList.add(h0.m.a(BigInteger.class, h0.m.f4972A));
        arrayList.add(h0.m.a(C0219g.class, h0.m.f4973B));
        arrayList.add(h0.m.f4980I);
        arrayList.add(h0.m.f4982K);
        arrayList.add(h0.m.f4986O);
        arrayList.add(h0.m.f4988Q);
        arrayList.add(h0.m.f4992U);
        arrayList.add(h0.m.f4984M);
        arrayList.add(h0.m.f4999d);
        arrayList.add(C0234c.f4919b);
        arrayList.add(h0.m.f4990S);
        if (k0.d.f5122a) {
            arrayList.add(k0.d.f5126e);
            arrayList.add(k0.d.f5125d);
            arrayList.add(k0.d.f5127f);
        }
        arrayList.add(C0232a.f4913c);
        arrayList.add(h0.m.f4997b);
        arrayList.add(new C0233b(c0215c));
        arrayList.add(new h0.g(c0215c, z3));
        h0.e eVar = new h0.e(c0215c);
        this.f4748d = eVar;
        arrayList.add(eVar);
        arrayList.add(h0.m.f4995X);
        arrayList.add(new h0.j(c0215c, interfaceC0203c, c0216d, eVar, list4));
        this.f4749e = Collections.unmodifiableList(arrayList);
    }
}
