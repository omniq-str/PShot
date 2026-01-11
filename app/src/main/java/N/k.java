package n;

import n.C0270f;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    static boolean[] f5402a = new boolean[3];

    static void a(int i2, C0270f c0270f) {
        c0270f.H0();
        m mVarF = c0270f.f5344u.f();
        m mVarF2 = c0270f.f5345v.f();
        m mVarF3 = c0270f.f5346w.f();
        m mVarF4 = c0270f.f5347x.f();
        boolean z2 = (i2 & 8) == 8;
        C0270f.b bVar = c0270f.f5282E[0];
        C0270f.b bVar2 = C0270f.b.MATCH_CONSTRAINT;
        boolean z3 = bVar == bVar2 && d(c0270f, 0);
        if (mVarF.f5409i != 4 && mVarF3.f5409i != 4) {
            if (c0270f.f5282E[0] == C0270f.b.FIXED || (z3 && c0270f.C() == 8)) {
                C0269e c0269e = c0270f.f5344u.f5252d;
                if (c0269e == null && c0270f.f5346w.f5252d == null) {
                    mVarF.p(1);
                    mVarF3.p(1);
                    if (z2) {
                        mVarF3.j(mVarF, 1, c0270f.x());
                    } else {
                        mVarF3.i(mVarF, c0270f.D());
                    }
                } else if (c0269e != null && c0270f.f5346w.f5252d == null) {
                    mVarF.p(1);
                    mVarF3.p(1);
                    if (z2) {
                        mVarF3.j(mVarF, 1, c0270f.x());
                    } else {
                        mVarF3.i(mVarF, c0270f.D());
                    }
                } else if (c0269e == null && c0270f.f5346w.f5252d != null) {
                    mVarF.p(1);
                    mVarF3.p(1);
                    mVarF.i(mVarF3, -c0270f.D());
                    if (z2) {
                        mVarF.j(mVarF3, -1, c0270f.x());
                    } else {
                        mVarF.i(mVarF3, -c0270f.D());
                    }
                } else if (c0269e != null && c0270f.f5346w.f5252d != null) {
                    mVarF.p(2);
                    mVarF3.p(2);
                    if (z2) {
                        c0270f.x().a(mVarF);
                        c0270f.x().a(mVarF3);
                        mVarF.o(mVarF3, -1, c0270f.x());
                        mVarF3.o(mVarF, 1, c0270f.x());
                    } else {
                        mVarF.n(mVarF3, -c0270f.D());
                        mVarF3.n(mVarF, c0270f.D());
                    }
                }
            } else if (z3) {
                int iD = c0270f.D();
                mVarF.p(1);
                mVarF3.p(1);
                C0269e c0269e2 = c0270f.f5344u.f5252d;
                if (c0269e2 == null && c0270f.f5346w.f5252d == null) {
                    if (z2) {
                        mVarF3.j(mVarF, 1, c0270f.x());
                    } else {
                        mVarF3.i(mVarF, iD);
                    }
                } else if (c0269e2 == null || c0270f.f5346w.f5252d != null) {
                    if (c0269e2 != null || c0270f.f5346w.f5252d == null) {
                        if (c0269e2 != null && c0270f.f5346w.f5252d != null) {
                            if (z2) {
                                c0270f.x().a(mVarF);
                                c0270f.x().a(mVarF3);
                            }
                            if (c0270f.f5286I == 0.0f) {
                                mVarF.p(3);
                                mVarF3.p(3);
                                mVarF.n(mVarF3, 0.0f);
                                mVarF3.n(mVarF, 0.0f);
                            } else {
                                mVarF.p(2);
                                mVarF3.p(2);
                                mVarF.n(mVarF3, -iD);
                                mVarF3.n(mVarF, iD);
                                c0270f.y0(iD);
                            }
                        }
                    } else if (z2) {
                        mVarF.j(mVarF3, -1, c0270f.x());
                    } else {
                        mVarF.i(mVarF3, -iD);
                    }
                } else if (z2) {
                    mVarF3.j(mVarF, 1, c0270f.x());
                } else {
                    mVarF3.i(mVarF, iD);
                }
            }
        }
        boolean z4 = c0270f.f5282E[1] == bVar2 && d(c0270f, 1);
        if (mVarF2.f5409i == 4 || mVarF4.f5409i == 4) {
            return;
        }
        if (c0270f.f5282E[1] != C0270f.b.FIXED && (!z4 || c0270f.C() != 8)) {
            if (z4) {
                int iR = c0270f.r();
                mVarF2.p(1);
                mVarF4.p(1);
                C0269e c0269e3 = c0270f.f5345v.f5252d;
                if (c0269e3 == null && c0270f.f5347x.f5252d == null) {
                    if (z2) {
                        mVarF4.j(mVarF2, 1, c0270f.w());
                        return;
                    } else {
                        mVarF4.i(mVarF2, iR);
                        return;
                    }
                }
                if (c0269e3 != null && c0270f.f5347x.f5252d == null) {
                    if (z2) {
                        mVarF4.j(mVarF2, 1, c0270f.w());
                        return;
                    } else {
                        mVarF4.i(mVarF2, iR);
                        return;
                    }
                }
                if (c0269e3 == null && c0270f.f5347x.f5252d != null) {
                    if (z2) {
                        mVarF2.j(mVarF4, -1, c0270f.w());
                        return;
                    } else {
                        mVarF2.i(mVarF4, -iR);
                        return;
                    }
                }
                if (c0269e3 == null || c0270f.f5347x.f5252d == null) {
                    return;
                }
                if (z2) {
                    c0270f.w().a(mVarF2);
                    c0270f.x().a(mVarF4);
                }
                if (c0270f.f5286I == 0.0f) {
                    mVarF2.p(3);
                    mVarF4.p(3);
                    mVarF2.n(mVarF4, 0.0f);
                    mVarF4.n(mVarF2, 0.0f);
                    return;
                }
                mVarF2.p(2);
                mVarF4.p(2);
                mVarF2.n(mVarF4, -iR);
                mVarF4.n(mVarF2, iR);
                c0270f.b0(iR);
                if (c0270f.f5298U > 0) {
                    c0270f.f5348y.f().h(1, mVarF2, c0270f.f5298U);
                    return;
                }
                return;
            }
            return;
        }
        C0269e c0269e4 = c0270f.f5345v.f5252d;
        if (c0269e4 == null && c0270f.f5347x.f5252d == null) {
            mVarF2.p(1);
            mVarF4.p(1);
            if (z2) {
                mVarF4.j(mVarF2, 1, c0270f.w());
            } else {
                mVarF4.i(mVarF2, c0270f.r());
            }
            C0269e c0269e5 = c0270f.f5348y;
            if (c0269e5.f5252d != null) {
                c0269e5.f().p(1);
                mVarF2.h(1, c0270f.f5348y.f(), -c0270f.f5298U);
                return;
            }
            return;
        }
        if (c0269e4 != null && c0270f.f5347x.f5252d == null) {
            mVarF2.p(1);
            mVarF4.p(1);
            if (z2) {
                mVarF4.j(mVarF2, 1, c0270f.w());
            } else {
                mVarF4.i(mVarF2, c0270f.r());
            }
            if (c0270f.f5298U > 0) {
                c0270f.f5348y.f().h(1, mVarF2, c0270f.f5298U);
                return;
            }
            return;
        }
        if (c0269e4 == null && c0270f.f5347x.f5252d != null) {
            mVarF2.p(1);
            mVarF4.p(1);
            if (z2) {
                mVarF2.j(mVarF4, -1, c0270f.w());
            } else {
                mVarF2.i(mVarF4, -c0270f.r());
            }
            if (c0270f.f5298U > 0) {
                c0270f.f5348y.f().h(1, mVarF2, c0270f.f5298U);
                return;
            }
            return;
        }
        if (c0269e4 == null || c0270f.f5347x.f5252d == null) {
            return;
        }
        mVarF2.p(2);
        mVarF4.p(2);
        if (z2) {
            mVarF2.o(mVarF4, -1, c0270f.w());
            mVarF4.o(mVarF2, 1, c0270f.w());
            c0270f.w().a(mVarF2);
            c0270f.x().a(mVarF4);
        } else {
            mVarF2.n(mVarF4, -c0270f.r());
            mVarF4.n(mVarF2, c0270f.r());
        }
        if (c0270f.f5298U > 0) {
            c0270f.f5348y.f().h(1, mVarF2, c0270f.f5298U);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c A[PHI: r11 r12
  0x002c: PHI (r11v8 boolean) = (r11v1 boolean), (r11v10 boolean) binds: [B:21:0x003c, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x002c: PHI (r12v7 boolean) = (r12v1 boolean), (r12v9 boolean) binds: [B:21:0x003c, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002e A[PHI: r11 r12
  0x002e: PHI (r11v3 boolean) = (r11v1 boolean), (r11v10 boolean) binds: [B:21:0x003c, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x002e: PHI (r12v3 boolean) = (r12v1 boolean), (r12v9 boolean) binds: [B:21:0x003c, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean b(n.g r21, m.e r22, int r23, int r24, n.C0268d r25) {
        /*
            Method dump skipped, instructions count: 814
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n.k.b(n.g, m.e, int, int, n.d):boolean");
    }

    static void c(g gVar, m.e eVar, C0270f c0270f) {
        C0270f.b bVar = gVar.f5282E[0];
        C0270f.b bVar2 = C0270f.b.WRAP_CONTENT;
        if (bVar != bVar2 && c0270f.f5282E[0] == C0270f.b.MATCH_PARENT) {
            int i2 = c0270f.f5344u.f5253e;
            int iD = gVar.D() - c0270f.f5346w.f5253e;
            C0269e c0269e = c0270f.f5344u;
            c0269e.f5258j = eVar.r(c0269e);
            C0269e c0269e2 = c0270f.f5346w;
            c0269e2.f5258j = eVar.r(c0269e2);
            eVar.f(c0270f.f5344u.f5258j, i2);
            eVar.f(c0270f.f5346w.f5258j, iD);
            c0270f.f5304a = 2;
            c0270f.f0(i2, iD);
        }
        if (gVar.f5282E[1] == bVar2 || c0270f.f5282E[1] != C0270f.b.MATCH_PARENT) {
            return;
        }
        int i3 = c0270f.f5345v.f5253e;
        int iR = gVar.r() - c0270f.f5347x.f5253e;
        C0269e c0269e3 = c0270f.f5345v;
        c0269e3.f5258j = eVar.r(c0269e3);
        C0269e c0269e4 = c0270f.f5347x;
        c0269e4.f5258j = eVar.r(c0269e4);
        eVar.f(c0270f.f5345v.f5258j, i3);
        eVar.f(c0270f.f5347x.f5258j, iR);
        if (c0270f.f5298U > 0 || c0270f.C() == 8) {
            C0269e c0269e5 = c0270f.f5348y;
            c0269e5.f5258j = eVar.r(c0269e5);
            eVar.f(c0270f.f5348y.f5258j, c0270f.f5298U + i3);
        }
        c0270f.f5306b = 2;
        c0270f.t0(i3, iR);
    }

    private static boolean d(C0270f c0270f, int i2) {
        C0270f.b[] bVarArr = c0270f.f5282E;
        if (bVarArr[i2] != C0270f.b.MATCH_CONSTRAINT) {
            return false;
        }
        if (c0270f.f5286I != 0.0f) {
            C0270f.b bVar = bVarArr[i2 != 0 ? (char) 0 : (char) 1];
            return false;
        }
        if (i2 == 0) {
            if (c0270f.f5312e != 0 || c0270f.f5318h != 0 || c0270f.f5320i != 0) {
                return false;
            }
        } else if (c0270f.f5314f != 0 || c0270f.f5324k != 0 || c0270f.f5326l != 0) {
            return false;
        }
        return true;
    }

    static void e(C0270f c0270f, int i2, int i3) {
        int i4 = i2 * 2;
        int i5 = i4 + 1;
        c0270f.f5280C[i4].f().f5407g = c0270f.u().f5344u.f();
        c0270f.f5280C[i4].f().f5408h = i3;
        c0270f.f5280C[i4].f().f5418b = 1;
        c0270f.f5280C[i5].f().f5407g = c0270f.f5280C[i4].f();
        c0270f.f5280C[i5].f().f5408h = c0270f.t(i2);
        c0270f.f5280C[i5].f().f5418b = 1;
    }
}
