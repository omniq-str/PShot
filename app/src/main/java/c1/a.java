package c1;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: d, reason: collision with root package name */
    public static final c f4028d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f4029e;

    /* renamed from: f, reason: collision with root package name */
    public static final h f4030f;

    /* renamed from: g, reason: collision with root package name */
    public static final f f4031g;

    /* renamed from: h, reason: collision with root package name */
    public static final g f4032h;

    /* renamed from: i, reason: collision with root package name */
    public static final c f4033i;

    /* renamed from: j, reason: collision with root package name */
    public static final c f4034j;

    /* renamed from: k, reason: collision with root package name */
    public static final h f4035k;

    /* renamed from: l, reason: collision with root package name */
    public static final f f4036l;

    /* renamed from: m, reason: collision with root package name */
    public static final g f4037m;

    /* renamed from: n, reason: collision with root package name */
    public static final e f4038n;

    /* renamed from: o, reason: collision with root package name */
    public static final d f4039o;

    /* renamed from: p, reason: collision with root package name */
    public static final f f4040p;

    /* renamed from: q, reason: collision with root package name */
    public static final List f4041q;

    /* renamed from: r, reason: collision with root package name */
    public static final List f4042r;

    /* renamed from: s, reason: collision with root package name */
    public static final List f4043s;

    /* renamed from: t, reason: collision with root package name */
    public static final List f4044t;

    /* renamed from: u, reason: collision with root package name */
    public static final List f4045u;

    /* renamed from: v, reason: collision with root package name */
    public static final List f4046v;

    /* renamed from: w, reason: collision with root package name */
    public static final List f4047w;

    /* renamed from: x, reason: collision with root package name */
    public static final List f4048x;

    /* renamed from: y, reason: collision with root package name */
    public static final List f4049y;

    /* renamed from: a, reason: collision with root package name */
    private final int f4050a;

    /* renamed from: b, reason: collision with root package name */
    private final String f4051b;

    /* renamed from: c, reason: collision with root package name */
    private final int f4052c;

    static {
        c cVar = new c(1, "Byte");
        f4028d = cVar;
        b bVar = new b(2, "ASCII");
        f4029e = bVar;
        h hVar = new h(3, "Short");
        f4030f = hVar;
        f fVar = new f(4, "Long");
        f4031g = fVar;
        g gVar = new g(5, "Rational");
        f4032h = gVar;
        c cVar2 = new c(6, "SByte");
        f4033i = cVar2;
        c cVar3 = new c(7, "Undefined");
        f4034j = cVar3;
        h hVar2 = new h(8, "SShort");
        f4035k = hVar2;
        f fVar2 = new f(9, "SLong");
        f4036l = fVar2;
        g gVar2 = new g(10, "SRational");
        f4037m = gVar2;
        e eVar = new e(11, "Float");
        f4038n = eVar;
        d dVar = new d(12, "Double");
        f4039o = dVar;
        f fVar3 = new f(13, "IFD");
        f4040p = fVar3;
        f4041q = Collections.unmodifiableList(Arrays.asList(cVar, bVar, hVar, fVar, gVar, cVar2, cVar3, hVar2, fVar2, gVar2, eVar, dVar, fVar3));
        f4042r = Collections.unmodifiableList(Arrays.asList(hVar, fVar));
        f4043s = Collections.unmodifiableList(Arrays.asList(hVar, gVar));
        f4044t = Collections.unmodifiableList(Arrays.asList(hVar, fVar, gVar));
        f4045u = Collections.unmodifiableList(Arrays.asList(hVar, fVar));
        f4046v = Collections.unmodifiableList(Arrays.asList(hVar, cVar));
        f4047w = Collections.unmodifiableList(Arrays.asList(fVar, fVar3));
        f4048x = Collections.unmodifiableList(Arrays.asList(bVar, gVar));
        f4049y = Collections.unmodifiableList(Arrays.asList(bVar, cVar));
    }

    protected a(int i2, String str, int i3) {
        this.f4050a = i2;
        this.f4051b = str;
        this.f4052c = i3;
    }

    public static a a(int i2) throws I0.e {
        for (a aVar : f4041q) {
            if (aVar.d() == i2) {
                return aVar;
            }
        }
        throw new I0.e("Field type " + i2 + " is unsupported");
    }

    public String b() {
        return this.f4051b;
    }

    public int c() {
        return this.f4052c;
    }

    public int d() {
        return this.f4050a;
    }

    public abstract Object e(a1.f fVar);
}
