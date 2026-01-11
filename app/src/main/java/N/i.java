package n;

import java.util.ArrayList;
import n.C0269e;
import n.C0270f;

/* loaded from: classes.dex */
public class i extends C0270f {

    /* renamed from: v0, reason: collision with root package name */
    protected float f5394v0 = -1.0f;

    /* renamed from: w0, reason: collision with root package name */
    protected int f5395w0 = -1;

    /* renamed from: x0, reason: collision with root package name */
    protected int f5396x0 = -1;

    /* renamed from: y0, reason: collision with root package name */
    private C0269e f5397y0 = this.f5345v;

    /* renamed from: z0, reason: collision with root package name */
    private int f5398z0 = 0;

    /* renamed from: A0, reason: collision with root package name */
    private boolean f5390A0 = false;

    /* renamed from: B0, reason: collision with root package name */
    private int f5391B0 = 0;

    /* renamed from: C0, reason: collision with root package name */
    private l f5392C0 = new l();

    /* renamed from: D0, reason: collision with root package name */
    private int f5393D0 = 8;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5399a;

        static {
            int[] iArr = new int[C0269e.d.values().length];
            f5399a = iArr;
            try {
                iArr[C0269e.d.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5399a[C0269e.d.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5399a[C0269e.d.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5399a[C0269e.d.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5399a[C0269e.d.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5399a[C0269e.d.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5399a[C0269e.d.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5399a[C0269e.d.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5399a[C0269e.d.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public i() {
        this.f5281D.clear();
        this.f5281D.add(this.f5397y0);
        int length = this.f5280C.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f5280C[i2] = this.f5397y0;
        }
    }

    @Override // n.C0270f
    public void G0(m.e eVar) {
        if (u() == null) {
            return;
        }
        int iY = eVar.y(this.f5397y0);
        if (this.f5398z0 == 1) {
            C0(iY);
            D0(0);
            b0(u().r());
            y0(0);
            return;
        }
        C0(0);
        D0(iY);
        y0(u().D());
        b0(0);
    }

    public int I0() {
        return this.f5398z0;
    }

    public void J0(int i2) {
        if (i2 > -1) {
            this.f5394v0 = -1.0f;
            this.f5395w0 = i2;
            this.f5396x0 = -1;
        }
    }

    public void K0(int i2) {
        if (i2 > -1) {
            this.f5394v0 = -1.0f;
            this.f5395w0 = -1;
            this.f5396x0 = i2;
        }
    }

    public void L0(float f2) {
        if (f2 > -1.0f) {
            this.f5394v0 = f2;
            this.f5395w0 = -1;
            this.f5396x0 = -1;
        }
    }

    public void M0(int i2) {
        if (this.f5398z0 == i2) {
            return;
        }
        this.f5398z0 = i2;
        this.f5281D.clear();
        if (this.f5398z0 == 1) {
            this.f5397y0 = this.f5344u;
        } else {
            this.f5397y0 = this.f5345v;
        }
        this.f5281D.add(this.f5397y0);
        int length = this.f5280C.length;
        for (int i3 = 0; i3 < length; i3++) {
            this.f5280C[i3] = this.f5397y0;
        }
    }

    @Override // n.C0270f
    public void b(m.e eVar) {
        g gVar = (g) u();
        if (gVar == null) {
            return;
        }
        C0269e c0269eH = gVar.h(C0269e.d.LEFT);
        C0269e c0269eH2 = gVar.h(C0269e.d.RIGHT);
        C0270f c0270f = this.f5283F;
        boolean z2 = c0270f != null && c0270f.f5282E[0] == C0270f.b.WRAP_CONTENT;
        if (this.f5398z0 == 0) {
            c0269eH = gVar.h(C0269e.d.TOP);
            c0269eH2 = gVar.h(C0269e.d.BOTTOM);
            C0270f c0270f2 = this.f5283F;
            z2 = c0270f2 != null && c0270f2.f5282E[1] == C0270f.b.WRAP_CONTENT;
        }
        if (this.f5395w0 != -1) {
            m.i iVarR = eVar.r(this.f5397y0);
            eVar.e(iVarR, eVar.r(c0269eH), this.f5395w0, 6);
            if (z2) {
                eVar.i(eVar.r(c0269eH2), iVarR, 0, 5);
                return;
            }
            return;
        }
        if (this.f5396x0 == -1) {
            if (this.f5394v0 != -1.0f) {
                eVar.d(m.e.t(eVar, eVar.r(this.f5397y0), eVar.r(c0269eH), eVar.r(c0269eH2), this.f5394v0, this.f5390A0));
                return;
            }
            return;
        }
        m.i iVarR2 = eVar.r(this.f5397y0);
        m.i iVarR3 = eVar.r(c0269eH2);
        eVar.e(iVarR2, iVarR3, -this.f5396x0, 6);
        if (z2) {
            eVar.i(iVarR2, eVar.r(c0269eH), 0, 5);
            eVar.i(iVarR3, iVarR2, 0, 5);
        }
    }

    @Override // n.C0270f
    public boolean c() {
        return true;
    }

    @Override // n.C0270f
    public void d(int i2) {
        C0270f c0270fU = u();
        if (c0270fU == null) {
            return;
        }
        if (I0() == 1) {
            this.f5345v.f().h(1, c0270fU.f5345v.f(), 0);
            this.f5347x.f().h(1, c0270fU.f5345v.f(), 0);
            if (this.f5395w0 != -1) {
                this.f5344u.f().h(1, c0270fU.f5344u.f(), this.f5395w0);
                this.f5346w.f().h(1, c0270fU.f5344u.f(), this.f5395w0);
                return;
            } else if (this.f5396x0 != -1) {
                this.f5344u.f().h(1, c0270fU.f5346w.f(), -this.f5396x0);
                this.f5346w.f().h(1, c0270fU.f5346w.f(), -this.f5396x0);
                return;
            } else {
                if (this.f5394v0 == -1.0f || c0270fU.s() != C0270f.b.FIXED) {
                    return;
                }
                int i3 = (int) (c0270fU.f5284G * this.f5394v0);
                this.f5344u.f().h(1, c0270fU.f5344u.f(), i3);
                this.f5346w.f().h(1, c0270fU.f5344u.f(), i3);
                return;
            }
        }
        this.f5344u.f().h(1, c0270fU.f5344u.f(), 0);
        this.f5346w.f().h(1, c0270fU.f5344u.f(), 0);
        if (this.f5395w0 != -1) {
            this.f5345v.f().h(1, c0270fU.f5345v.f(), this.f5395w0);
            this.f5347x.f().h(1, c0270fU.f5345v.f(), this.f5395w0);
        } else if (this.f5396x0 != -1) {
            this.f5345v.f().h(1, c0270fU.f5347x.f(), -this.f5396x0);
            this.f5347x.f().h(1, c0270fU.f5347x.f(), -this.f5396x0);
        } else {
            if (this.f5394v0 == -1.0f || c0270fU.B() != C0270f.b.FIXED) {
                return;
            }
            int i4 = (int) (c0270fU.f5285H * this.f5394v0);
            this.f5345v.f().h(1, c0270fU.f5345v.f(), i4);
            this.f5347x.f().h(1, c0270fU.f5345v.f(), i4);
        }
    }

    @Override // n.C0270f
    public C0269e h(C0269e.d dVar) {
        switch (a.f5399a[dVar.ordinal()]) {
            case 1:
            case 2:
                if (this.f5398z0 == 1) {
                    return this.f5397y0;
                }
                break;
            case 3:
            case 4:
                if (this.f5398z0 == 0) {
                    return this.f5397y0;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
        }
        throw new AssertionError(dVar.name());
    }

    @Override // n.C0270f
    public ArrayList i() {
        return this.f5281D;
    }
}
