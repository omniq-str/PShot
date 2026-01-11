package n;

import java.util.ArrayList;
import n.C0270f;

/* renamed from: n.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0268d {

    /* renamed from: a, reason: collision with root package name */
    protected C0270f f5232a;

    /* renamed from: b, reason: collision with root package name */
    protected C0270f f5233b;

    /* renamed from: c, reason: collision with root package name */
    protected C0270f f5234c;

    /* renamed from: d, reason: collision with root package name */
    protected C0270f f5235d;

    /* renamed from: e, reason: collision with root package name */
    protected C0270f f5236e;

    /* renamed from: f, reason: collision with root package name */
    protected C0270f f5237f;

    /* renamed from: g, reason: collision with root package name */
    protected C0270f f5238g;

    /* renamed from: h, reason: collision with root package name */
    protected ArrayList f5239h;

    /* renamed from: i, reason: collision with root package name */
    protected int f5240i;

    /* renamed from: j, reason: collision with root package name */
    protected int f5241j;

    /* renamed from: k, reason: collision with root package name */
    protected float f5242k = 0.0f;

    /* renamed from: l, reason: collision with root package name */
    private int f5243l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f5244m;

    /* renamed from: n, reason: collision with root package name */
    protected boolean f5245n;

    /* renamed from: o, reason: collision with root package name */
    protected boolean f5246o;

    /* renamed from: p, reason: collision with root package name */
    protected boolean f5247p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f5248q;

    public C0268d(C0270f c0270f, int i2, boolean z2) {
        this.f5232a = c0270f;
        this.f5243l = i2;
        this.f5244m = z2;
    }

    private void b() {
        int i2;
        int i3 = this.f5243l * 2;
        C0270f c0270f = this.f5232a;
        boolean z2 = false;
        C0270f c0270f2 = c0270f;
        boolean z3 = false;
        while (!z3) {
            this.f5240i++;
            C0270f[] c0270fArr = c0270f.f5339r0;
            int i4 = this.f5243l;
            C0270f c0270f3 = null;
            c0270fArr[i4] = null;
            c0270f.f5337q0[i4] = null;
            if (c0270f.C() != 8) {
                if (this.f5233b == null) {
                    this.f5233b = c0270f;
                }
                this.f5235d = c0270f;
                C0270f.b[] bVarArr = c0270f.f5282E;
                int i5 = this.f5243l;
                if (bVarArr[i5] == C0270f.b.MATCH_CONSTRAINT && ((i2 = c0270f.f5316g[i5]) == 0 || i2 == 3 || i2 == 2)) {
                    this.f5241j++;
                    float f2 = c0270f.f5335p0[i5];
                    if (f2 > 0.0f) {
                        this.f5242k += f2;
                    }
                    if (c(c0270f, i5)) {
                        if (f2 < 0.0f) {
                            this.f5245n = true;
                        } else {
                            this.f5246o = true;
                        }
                        if (this.f5239h == null) {
                            this.f5239h = new ArrayList();
                        }
                        this.f5239h.add(c0270f);
                    }
                    if (this.f5237f == null) {
                        this.f5237f = c0270f;
                    }
                    C0270f c0270f4 = this.f5238g;
                    if (c0270f4 != null) {
                        c0270f4.f5337q0[this.f5243l] = c0270f;
                    }
                    this.f5238g = c0270f;
                }
            }
            if (c0270f2 != c0270f) {
                c0270f2.f5339r0[this.f5243l] = c0270f;
            }
            C0269e c0269e = c0270f.f5280C[i3 + 1].f5252d;
            if (c0269e != null) {
                C0270f c0270f5 = c0269e.f5250b;
                C0269e c0269e2 = c0270f5.f5280C[i3].f5252d;
                if (c0269e2 != null && c0269e2.f5250b == c0270f) {
                    c0270f3 = c0270f5;
                }
            }
            if (c0270f3 == null) {
                c0270f3 = c0270f;
                z3 = true;
            }
            c0270f2 = c0270f;
            c0270f = c0270f3;
        }
        this.f5234c = c0270f;
        if (this.f5243l == 0 && this.f5244m) {
            this.f5236e = c0270f;
        } else {
            this.f5236e = this.f5232a;
        }
        if (this.f5246o && this.f5245n) {
            z2 = true;
        }
        this.f5247p = z2;
    }

    private static boolean c(C0270f c0270f, int i2) {
        int i3;
        return c0270f.C() != 8 && c0270f.f5282E[i2] == C0270f.b.MATCH_CONSTRAINT && ((i3 = c0270f.f5316g[i2]) == 0 || i3 == 3);
    }

    public void a() {
        if (!this.f5248q) {
            b();
        }
        this.f5248q = true;
    }
}
