package u0;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: u0.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0660h extends AbstractC0659g {
    public static final List c(Object[] objArr) {
        B0.i.e(objArr, "<this>");
        List listA = AbstractC0662j.a(objArr);
        B0.i.d(listA, "asList(...)");
        return listA;
    }

    public static int[] d(int[] iArr, int[] iArr2, int i2, int i3, int i4) {
        B0.i.e(iArr, "<this>");
        B0.i.e(iArr2, "destination");
        System.arraycopy(iArr, i3, iArr2, i2, i4 - i3);
        return iArr2;
    }

    public static long[] e(long[] jArr, long[] jArr2, int i2, int i3, int i4) {
        B0.i.e(jArr, "<this>");
        B0.i.e(jArr2, "destination");
        System.arraycopy(jArr, i3, jArr2, i2, i4 - i3);
        return jArr2;
    }

    public static Object[] f(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        B0.i.e(objArr, "<this>");
        B0.i.e(objArr2, "destination");
        System.arraycopy(objArr, i3, objArr2, i2, i4 - i3);
        return objArr2;
    }

    public static /* synthetic */ int[] g(int[] iArr, int[] iArr2, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = iArr.length;
        }
        return AbstractC0657e.d(iArr, iArr2, i2, i3, i4);
    }

    public static /* synthetic */ Object[] h(Object[] objArr, Object[] objArr2, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = objArr.length;
        }
        return AbstractC0657e.f(objArr, objArr2, i2, i3, i4);
    }

    public static Object[] i(Object[] objArr, int i2, int i3) {
        B0.i.e(objArr, "<this>");
        AbstractC0658f.b(i3, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i2, i3);
        B0.i.d(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static final void j(Object[] objArr, Object obj, int i2, int i3) {
        B0.i.e(objArr, "<this>");
        Arrays.fill(objArr, i2, i3, obj);
    }
}
