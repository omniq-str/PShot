package n;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import n.C0270f;

/* renamed from: n.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0265a {
    public static void a(g gVar) {
        if ((gVar.R0() & 32) != 32) {
            j(gVar);
            return;
        }
        gVar.f5371O0 = true;
        gVar.f5365I0 = false;
        gVar.f5366J0 = false;
        gVar.f5367K0 = false;
        ArrayList<C0270f> arrayList = gVar.f5429v0;
        List<h> list = gVar.f5364H0;
        C0270f.b bVarS = gVar.s();
        C0270f.b bVar = C0270f.b.WRAP_CONTENT;
        boolean z2 = bVarS == bVar;
        boolean z3 = gVar.B() == bVar;
        boolean z4 = z2 || z3;
        list.clear();
        for (C0270f c0270f : arrayList) {
            c0270f.f5338r = null;
            c0270f.f5325k0 = false;
            c0270f.S();
        }
        for (C0270f c0270f2 : arrayList) {
            if (c0270f2.f5338r == null && !b(c0270f2, list, z4)) {
                j(gVar);
                gVar.f5371O0 = false;
                return;
            }
        }
        int iMax = 0;
        int iMax2 = 0;
        for (h hVar : list) {
            iMax = Math.max(iMax, c(hVar, 0));
            iMax2 = Math.max(iMax2, c(hVar, 1));
        }
        if (z2) {
            gVar.g0(C0270f.b.FIXED);
            gVar.y0(iMax);
            gVar.f5365I0 = true;
            gVar.f5366J0 = true;
            gVar.f5368L0 = iMax;
        }
        if (z3) {
            gVar.u0(C0270f.b.FIXED);
            gVar.b0(iMax2);
            gVar.f5365I0 = true;
            gVar.f5367K0 = true;
            gVar.f5369M0 = iMax2;
        }
        i(list, 0, gVar.D());
        i(list, 1, gVar.r());
    }

    private static boolean b(C0270f c0270f, List list, boolean z2) {
        h hVar = new h(new ArrayList(), true);
        list.add(hVar);
        return k(c0270f, hVar, list, z2);
    }

    private static int c(h hVar, int i2) {
        int i3 = i2 * 2;
        List listB = hVar.b(i2);
        int size = listB.size();
        int iMax = 0;
        for (int i4 = 0; i4 < size; i4++) {
            C0270f c0270f = (C0270f) listB.get(i4);
            C0269e[] c0269eArr = c0270f.f5280C;
            C0269e c0269e = c0269eArr[i3 + 1].f5252d;
            iMax = Math.max(iMax, d(c0270f, i2, c0269e == null || !(c0269eArr[i3].f5252d == null || c0269e == null), 0));
        }
        hVar.f5383e[i2] = iMax;
        return iMax;
    }

    private static int d(C0270f c0270f, int i2, boolean z2, int i3) {
        int iR;
        int iJ;
        int i4;
        int i5;
        int i6;
        int iD;
        int i7;
        int i8;
        int i9;
        int iMax = 0;
        if (!c0270f.f5321i0) {
            return 0;
        }
        boolean z3 = c0270f.f5348y.f5252d != null && i2 == 1;
        if (z2) {
            iR = c0270f.j();
            iJ = c0270f.r() - c0270f.j();
            i5 = i2 * 2;
            i4 = i5 + 1;
        } else {
            iR = c0270f.r() - c0270f.j();
            iJ = c0270f.j();
            i4 = i2 * 2;
            i5 = i4 + 1;
        }
        C0269e[] c0269eArr = c0270f.f5280C;
        if (c0269eArr[i4].f5252d == null || c0269eArr[i5].f5252d != null) {
            i6 = 1;
        } else {
            i6 = -1;
            int i10 = i4;
            i4 = i5;
            i5 = i10;
        }
        int i11 = z3 ? i3 - iR : i3;
        int iD2 = (c0269eArr[i5].d() * i6) + e(c0270f, i2);
        int i12 = i11 + iD2;
        int iD3 = (i2 == 0 ? c0270f.D() : c0270f.r()) * i6;
        Iterator it = c0270f.f5280C[i5].f().f5417a.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, d(((m) ((o) it.next())).f5403c.f5250b, i2, z2, i12));
        }
        int iMax2 = 0;
        for (Iterator it2 = c0270f.f5280C[i4].f().f5417a.iterator(); it2.hasNext(); it2 = it2) {
            iMax2 = Math.max(iMax2, d(((m) ((o) it2.next())).f5403c.f5250b, i2, z2, iD3 + i12));
        }
        if (z3) {
            iMax -= iR;
            iD = iMax2 + iJ;
        } else {
            iD = iMax2 + ((i2 == 0 ? c0270f.D() : c0270f.r()) * i6);
        }
        int i13 = 1;
        if (i2 == 1) {
            Iterator it3 = c0270f.f5348y.f().f5417a.iterator();
            int iMax3 = 0;
            while (it3.hasNext()) {
                Iterator it4 = it3;
                m mVar = (m) ((o) it3.next());
                if (i6 == i13) {
                    iMax3 = Math.max(iMax3, d(mVar.f5403c.f5250b, i2, z2, iR + i12));
                    i9 = i4;
                } else {
                    i9 = i4;
                    iMax3 = Math.max(iMax3, d(mVar.f5403c.f5250b, i2, z2, (iJ * i6) + i12));
                }
                it3 = it4;
                i4 = i9;
                i13 = 1;
            }
            i7 = i4;
            int i14 = iMax3;
            i8 = (c0270f.f5348y.f().f5417a.size() <= 0 || z3) ? i14 : i6 == 1 ? i14 + iR : i14 - iJ;
        } else {
            i7 = i4;
            i8 = 0;
        }
        int iMax4 = iD2 + Math.max(iMax, Math.max(iD, i8));
        int i15 = iD3 + i12;
        if (i6 == -1) {
            i15 = i12;
            i12 = i15;
        }
        if (z2) {
            k.e(c0270f, i2, i12);
            c0270f.Z(i12, i15, i2);
        } else {
            c0270f.f5338r.a(c0270f, i2);
            c0270f.q0(i12, i2);
        }
        if (c0270f.o(i2) == C0270f.b.MATCH_CONSTRAINT && c0270f.f5286I != 0.0f) {
            c0270f.f5338r.a(c0270f, i2);
        }
        C0269e[] c0269eArr2 = c0270f.f5280C;
        if (c0269eArr2[i5].f5252d != null && c0269eArr2[i7].f5252d != null) {
            C0270f c0270fU = c0270f.u();
            C0269e[] c0269eArr3 = c0270f.f5280C;
            if (c0269eArr3[i5].f5252d.f5250b == c0270fU && c0269eArr3[i7].f5252d.f5250b == c0270fU) {
                c0270f.f5338r.a(c0270f, i2);
            }
        }
        return iMax4;
    }

    private static int e(C0270f c0270f, int i2) {
        C0269e c0269e;
        int i3 = i2 * 2;
        C0269e[] c0269eArr = c0270f.f5280C;
        C0269e c0269e2 = c0269eArr[i3];
        C0269e c0269e3 = c0269eArr[i3 + 1];
        C0269e c0269e4 = c0269e2.f5252d;
        if (c0269e4 == null) {
            return 0;
        }
        C0270f c0270f2 = c0269e4.f5250b;
        C0270f c0270f3 = c0270f.f5283F;
        if (c0270f2 != c0270f3 || (c0269e = c0269e3.f5252d) == null || c0269e.f5250b != c0270f3) {
            return 0;
        }
        return (int) ((((c0270f3.t(i2) - c0269e2.d()) - c0269e3.d()) - c0270f.t(i2)) * (i2 == 0 ? c0270f.f5303Z : c0270f.f5305a0));
    }

    private static void f(g gVar, C0270f c0270f, h hVar) {
        hVar.f5382d = false;
        gVar.f5371O0 = false;
        c0270f.f5321i0 = false;
    }

    private static int g(C0270f c0270f) {
        C0270f.b bVarS = c0270f.s();
        C0270f.b bVar = C0270f.b.MATCH_CONSTRAINT;
        if (bVarS == bVar) {
            int iR = (int) (c0270f.f5287J == 0 ? c0270f.r() * c0270f.f5286I : c0270f.r() / c0270f.f5286I);
            c0270f.y0(iR);
            return iR;
        }
        if (c0270f.B() != bVar) {
            return -1;
        }
        int iD = (int) (c0270f.f5287J == 1 ? c0270f.D() * c0270f.f5286I : c0270f.D() / c0270f.f5286I);
        c0270f.b0(iD);
        return iD;
    }

    private static void h(C0269e c0269e) {
        m mVarF = c0269e.f();
        C0269e c0269e2 = c0269e.f5252d;
        if (c0269e2 == null || c0269e2.f5252d == c0269e) {
            return;
        }
        c0269e2.f().a(mVarF);
    }

    public static void i(List list, int i2, int i3) {
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            for (C0270f c0270f : ((h) list.get(i4)).c(i2)) {
                if (c0270f.f5321i0) {
                    l(c0270f, i2, i3);
                }
            }
        }
    }

    private static void j(g gVar) {
        gVar.f5364H0.clear();
        gVar.f5364H0.add(0, new h(gVar.f5429v0));
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean k(n.C0270f r8, n.h r9, java.util.List r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n.AbstractC0265a.k(n.f, n.h, java.util.List, boolean):boolean");
    }

    private static void l(C0270f c0270f, int i2, int i3) {
        int i4 = i2 * 2;
        C0269e[] c0269eArr = c0270f.f5280C;
        C0269e c0269e = c0269eArr[i4];
        C0269e c0269e2 = c0269eArr[i4 + 1];
        if (c0269e.f5252d != null && c0269e2.f5252d != null) {
            k.e(c0270f, i2, e(c0270f, i2) + c0269e.d());
            return;
        }
        if (c0270f.f5286I == 0.0f || c0270f.o(i2) != C0270f.b.MATCH_CONSTRAINT) {
            int iV = i3 - c0270f.v(i2);
            int iT = iV - c0270f.t(i2);
            c0270f.Z(iT, iV, i2);
            k.e(c0270f, i2, iT);
            return;
        }
        int iG = g(c0270f);
        int i5 = (int) c0270f.f5280C[i4].f().f5408h;
        c0269e2.f().f5407g = c0269e.f();
        c0269e2.f().f5408h = iG;
        c0269e2.f().f5418b = 1;
        c0270f.Z(i5, i5 + iG, i2);
    }
}
