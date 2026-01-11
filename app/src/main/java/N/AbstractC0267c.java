package n;

/* renamed from: n.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC0267c {
    static void a(g gVar, m.e eVar, int i2) {
        int i3;
        C0268d[] c0268dArr;
        int i4;
        if (i2 == 0) {
            i3 = gVar.f5360D0;
            c0268dArr = gVar.f5363G0;
            i4 = 0;
        } else {
            i3 = gVar.f5361E0;
            c0268dArr = gVar.f5362F0;
            i4 = 2;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            C0268d c0268d = c0268dArr[i5];
            c0268d.a();
            if (!gVar.X0(4)) {
                b(gVar, eVar, i2, i4, c0268d);
            } else if (!k.b(gVar, eVar, i2, i4, c0268d)) {
                b(gVar, eVar, i2, i4, c0268d);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f A[PHI: r8 r15
  0x002f: PHI (r8v29 boolean) = (r8v1 boolean), (r8v31 boolean) binds: [B:26:0x0044, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x002f: PHI (r15v33 boolean) = (r15v1 boolean), (r15v35 boolean) binds: [B:26:0x0044, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0031 A[PHI: r8 r15
  0x0031: PHI (r8v3 boolean) = (r8v1 boolean), (r8v31 boolean) binds: [B:26:0x0044, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0031: PHI (r15v3 boolean) = (r15v1 boolean), (r15v35 boolean) binds: [B:26:0x0044, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0138  */
    /* JADX WARN: Type inference failed for: r2v58, types: [n.f] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [n.f] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void b(n.g r34, m.e r35, int r36, int r37, n.C0268d r38) {
        /*
            Method dump skipped, instructions count: 1210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n.AbstractC0267c.b(n.g, m.e, int, int, n.d):void");
    }
}
