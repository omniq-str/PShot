package k;

import l.AbstractC0258a;

/* loaded from: classes.dex */
public abstract class k {

    /* renamed from: a, reason: collision with root package name */
    private static final Object f5115a = new Object();

    public static final Object c(j jVar, int i2) {
        Object obj;
        B0.i.e(jVar, "<this>");
        int iA = AbstractC0258a.a(jVar.f5112b, jVar.f5114d, i2);
        if (iA < 0 || (obj = jVar.f5113c[iA]) == f5115a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(j jVar) {
        int i2 = jVar.f5114d;
        int[] iArr = jVar.f5112b;
        Object[] objArr = jVar.f5113c;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (obj != f5115a) {
                if (i4 != i3) {
                    iArr[i3] = iArr[i4];
                    objArr[i3] = obj;
                    objArr[i4] = null;
                }
                i3++;
            }
        }
        jVar.f5111a = false;
        jVar.f5114d = i3;
    }
}
