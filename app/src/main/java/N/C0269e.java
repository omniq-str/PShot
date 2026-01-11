package n;

import m.i;

/* renamed from: n.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0269e {

    /* renamed from: b, reason: collision with root package name */
    final C0270f f5250b;

    /* renamed from: c, reason: collision with root package name */
    final d f5251c;

    /* renamed from: d, reason: collision with root package name */
    C0269e f5252d;

    /* renamed from: j, reason: collision with root package name */
    m.i f5258j;

    /* renamed from: a, reason: collision with root package name */
    private m f5249a = new m(this);

    /* renamed from: e, reason: collision with root package name */
    public int f5253e = 0;

    /* renamed from: f, reason: collision with root package name */
    int f5254f = -1;

    /* renamed from: g, reason: collision with root package name */
    private c f5255g = c.NONE;

    /* renamed from: h, reason: collision with root package name */
    private b f5256h = b.RELAXED;

    /* renamed from: i, reason: collision with root package name */
    private int f5257i = 0;

    /* renamed from: n.e$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5259a;

        static {
            int[] iArr = new int[d.values().length];
            f5259a = iArr;
            try {
                iArr[d.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5259a[d.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5259a[d.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5259a[d.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5259a[d.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5259a[d.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5259a[d.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5259a[d.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5259a[d.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* renamed from: n.e$b */
    public enum b {
        RELAXED,
        STRICT
    }

    /* renamed from: n.e$c */
    public enum c {
        NONE,
        STRONG,
        WEAK
    }

    /* renamed from: n.e$d */
    public enum d {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public C0269e(C0270f c0270f, d dVar) {
        this.f5250b = c0270f;
        this.f5251c = dVar;
    }

    public boolean a(C0269e c0269e, int i2, int i3, c cVar, int i4, boolean z2) {
        if (c0269e == null) {
            this.f5252d = null;
            this.f5253e = 0;
            this.f5254f = -1;
            this.f5255g = c.NONE;
            this.f5257i = 2;
            return true;
        }
        if (!z2 && !l(c0269e)) {
            return false;
        }
        this.f5252d = c0269e;
        if (i2 > 0) {
            this.f5253e = i2;
        } else {
            this.f5253e = 0;
        }
        this.f5254f = i3;
        this.f5255g = cVar;
        this.f5257i = i4;
        return true;
    }

    public boolean b(C0269e c0269e, int i2, c cVar, int i3) {
        return a(c0269e, i2, -1, cVar, i3, false);
    }

    public int c() {
        return this.f5257i;
    }

    public int d() {
        C0269e c0269e;
        if (this.f5250b.C() == 8) {
            return 0;
        }
        return (this.f5254f <= -1 || (c0269e = this.f5252d) == null || c0269e.f5250b.C() != 8) ? this.f5253e : this.f5254f;
    }

    public C0270f e() {
        return this.f5250b;
    }

    public m f() {
        return this.f5249a;
    }

    public m.i g() {
        return this.f5258j;
    }

    public c h() {
        return this.f5255g;
    }

    public C0269e i() {
        return this.f5252d;
    }

    public d j() {
        return this.f5251c;
    }

    public boolean k() {
        return this.f5252d != null;
    }

    public boolean l(C0269e c0269e) {
        if (c0269e == null) {
            return false;
        }
        d dVarJ = c0269e.j();
        d dVar = this.f5251c;
        if (dVarJ == dVar) {
            return dVar != d.BASELINE || (c0269e.e().I() && e().I());
        }
        switch (a.f5259a[dVar.ordinal()]) {
            case 1:
                return (dVarJ == d.BASELINE || dVarJ == d.CENTER_X || dVarJ == d.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z2 = dVarJ == d.LEFT || dVarJ == d.RIGHT;
                if (c0269e.e() instanceof i) {
                    return z2 || dVarJ == d.CENTER_X;
                }
                return z2;
            case 4:
            case 5:
                boolean z3 = dVarJ == d.TOP || dVarJ == d.BOTTOM;
                if (c0269e.e() instanceof i) {
                    return z3 || dVarJ == d.CENTER_Y;
                }
                return z3;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f5251c.name());
        }
    }

    public void m() {
        this.f5252d = null;
        this.f5253e = 0;
        this.f5254f = -1;
        this.f5255g = c.STRONG;
        this.f5257i = 0;
        this.f5256h = b.RELAXED;
        this.f5249a.e();
    }

    public void n(m.c cVar) {
        m.i iVar = this.f5258j;
        if (iVar == null) {
            this.f5258j = new m.i(i.a.UNRESTRICTED, null);
        } else {
            iVar.d();
        }
    }

    public String toString() {
        return this.f5250b.n() + ":" + this.f5251c.toString();
    }
}
